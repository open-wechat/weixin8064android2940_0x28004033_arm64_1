package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class q2 implements jm3.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a3 f149132a;

    public q2(a3 a3Var) {
        this.f149132a = a3Var;
    }

    @Override // jm3.v
    public void onPageSelected(int i16) {
        a3 a3Var = this.f149132a;
        int i17 = a3Var.f149020s;
        if (i17 != i16) {
            WxRecyclerAdapter wxRecyclerAdapter = a3Var.f149014m;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemChanged(i17, Boolean.FALSE);
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = a3Var.f149014m;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyItemChanged(i16, Boolean.TRUE);
            }
        }
        a3Var.f149020s = i16;
    }
}
