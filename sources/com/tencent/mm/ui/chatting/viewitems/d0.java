package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f190778d;

    public d0(a0 a0Var, g0 g0Var) {
        this.f190778d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f190778d;
        Object tag = g0Var.uploadingPB.getTag(R.id.bpk);
        if (tag != null && !((Boolean) tag).booleanValue()) {
            g0Var.uploadingPB.setVisibility(8);
        } else {
            g0Var.uploadingPB.setVisibility(0);
            g0Var.uploadingPB.setTag(R.id.bpk, Boolean.TRUE);
        }
    }
}
