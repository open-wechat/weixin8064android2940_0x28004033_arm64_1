package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q53.k f177877d;

    /* renamed from: e */
    public final /* synthetic */ boolean f177878e;

    /* renamed from: f */
    public final /* synthetic */ k0 f177879f;

    /* renamed from: g */
    public final /* synthetic */ int f177880g;

    public w(q53.k kVar, boolean z16, k0 k0Var, int i16) {
        this.f177877d = kVar;
        this.f177878e = z16;
        this.f177879f = k0Var;
        this.f177880g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f177877d.f400920n);
        sb6.append(", show/hide card, isShow:");
        boolean z16 = this.f177878e;
        sb6.append(z16);
        m2.j("MicroMsg.LoginDeviceAdapter", sb6.toString(), null);
        r rVar = this.f177879f.f177830e;
        if (rVar != null) {
            int i16 = z16 ? -1 : this.f177880g;
            c2 adapter = ((LoginDeviceListUI) rVar).K6().getAdapter();
            m mVar = adapter instanceof m ? (m) adapter : null;
            if (mVar != null) {
                m2.j("MicroMsg.LoginDeviceAdapter", "setSelection:" + i16 + ", oriSelection:" + mVar.f177853e, null);
                if (mVar.f177853e != i16) {
                    mVar.f177853e = i16;
                    mVar.notifyDataSetChanged();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
