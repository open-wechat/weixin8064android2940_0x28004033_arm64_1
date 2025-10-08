package com.tencent.mm.plugin.performance.diagnostic;

import android.app.Application;
import android.view.View;
import com.tencent.matrix.openglleak.hook.OpenGLHook;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DiagnosticSettingsUI f144142d;

    public n(DiagnosticSettingsUI diagnosticSettingsUI) {
        this.f144142d = diagnosticSettingsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/performance/diagnostic/DiagnosticSettingsUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (pg.d.d().b("OpenglLeak") != null) {
            ie0.a.h(this, "com/tencent/mm/plugin/performance/diagnostic/DiagnosticSettingsUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        sh.d dVar = new sh.d(a3.f181960a);
        OpenGLHook.getInstance().setJavaStackDump(true);
        OpenGLHook.getInstance().setNativeStackDump(true);
        dVar.c((Application) a3.f181960a, new l(this));
        dVar.e();
        pg.d.d().f326957a.add(dVar);
        uh.i iVar = new uh.i(900000L);
        iVar.f372951g = new m(this);
        iVar.a((Application) this.f144142d.getApplicationContext());
        ie0.a.h(this, "com/tencent/mm/plugin/performance/diagnostic/DiagnosticSettingsUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
