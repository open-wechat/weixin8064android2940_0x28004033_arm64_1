package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes6.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f177857d;

    /* renamed from: e */
    public final /* synthetic */ int f177858e;

    /* renamed from: f */
    public final /* synthetic */ String f177859f;

    /* renamed from: g */
    public final /* synthetic */ WebWXUnlockUI f177860g;

    public n0(WebWXUnlockUI webWXUnlockUI, TextView textView, int i16, String str) {
        this.f177860g = webWXUnlockUI;
        this.f177857d = textView;
        this.f177858e = i16;
        this.f177859f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/WebWXUnlockUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f177857d.setText(R.string.obc);
        View viewFindViewById = this.f177860g.findViewById(R.id.u3c);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/webwx/ui/WebWXUnlockUI$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webwx/ui/WebWXUnlockUI$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wk4.k0 k0Var = new wk4.k0(2, this.f177858e, this.f177859f, 2);
        m2.j("MicroMsg.WebWxPopUnlockUI", "doScene netSceneExtDeviceControl : UNLOCK", null);
        k0Var.doScene(j1.d().f66669d, new m0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/WebWXUnlockUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
