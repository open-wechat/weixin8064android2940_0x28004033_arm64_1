package com.tencent.mm.plugin.webview.luggage.menu;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.FavUrlTask;
import com.tencent.mm.plugin.webview.luggage.e0;
import tw4.d1;

/* loaded from: classes6.dex */
public class j implements d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172534a;

    public j(k kVar, e0 e0Var) {
        this.f172534a = e0Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != -1) {
            return;
        }
        Bundle bundle = new Bundle();
        e0 e0Var = this.f172534a;
        bundle.putLong("fav_local_id", e0Var.f443453n.getLong("fav_local_id", -1L));
        FavUrlTask favUrlTask = new FavUrlTask();
        favUrlTask.f172080f = 4;
        favUrlTask.f172081g = bundle;
        favUrlTask.e();
        if (favUrlTask.f172083i) {
            e0Var.p(true);
        }
    }
}
