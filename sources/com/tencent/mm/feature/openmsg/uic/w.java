package com.tencent.mm.feature.openmsg.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import ra1.w0;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f63434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63435e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63436f;

    public w(z zVar, String str, String str2) {
        this.f63434d = zVar;
        this.f63435e = str;
        this.f63436f = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/uic/OpenMsgByOtherAppUIC$onCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f63434d;
        w0 w0Var = zVar.f63440e;
        if (w0Var != null) {
            ((va1.f) w0Var).h(3L, null, null, 0L);
        }
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        AppCompatActivity activity = zVar.getActivity();
        ((as.a) vVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.n(activity, this.f63435e, this.f63436f, 17, -1);
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/uic/OpenMsgByOtherAppUIC$onCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
