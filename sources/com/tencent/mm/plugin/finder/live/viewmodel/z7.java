package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.List;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class z7 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f111103e;

    public z7(di5.p switchChangedCallback) {
        kotlin.jvm.internal.o.g(switchChangedCallback, "switchChangedCallback");
        this.f111103e = switchChangedCallback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.ar9;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a8 item = (a8) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.nu_);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) holder.n(R.id.ntc);
        Object[] objArr = new Object[1];
        zx2 zx2Var = item.f110493d;
        String string = zx2Var.getString(1);
        if (string == null) {
            string = "";
        }
        objArr[0] = string;
        textView.setText(holder.f20431e.getString(R.string.dgv, objArr));
        mMSwitchBtn.setCheck(zx2Var.getInteger(2) == 1);
        mMSwitchBtn.setEnabled(true);
        StringBuilder sb6 = new StringBuilder("item ");
        sb6.append(zx2Var.getString(1));
        sb6.append(": ");
        sb6.append(zx2Var.getInteger(2) == 1);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
        mMSwitchBtn.setSwitchListener(new y7(item, holder, this, mMSwitchBtn));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
