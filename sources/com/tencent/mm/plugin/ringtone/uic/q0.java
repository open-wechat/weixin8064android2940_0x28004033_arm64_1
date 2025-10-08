package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes9.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f149129d;

    public q0(v0 v0Var) {
        this.f149129d = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<vl3.a> data;
        v0 v0Var = this.f149129d;
        WxRecyclerAdapter wxRecyclerAdapter = v0Var.f149185m;
        if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
            return;
        }
        for (vl3.a aVar : data) {
            aVar.f384298e = false;
            WxRecyclerAdapter wxRecyclerAdapter2 = v0Var.f149185m;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.a0(aVar.getItemId(), Boolean.FALSE);
            }
        }
    }
}
