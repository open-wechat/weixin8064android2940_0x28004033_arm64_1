package com.tencent.mm.view.manager;

import android.text.TextUtils;
import ht4.o0;
import ht4.u0;

/* loaded from: classes10.dex */
public class l implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f200316d;

    public l(d dVar) {
        this.f200316d = dVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (TextUtils.isEmpty(str) || !str.equals("event_update_group")) {
            return;
        }
        this.f200316d.f200292r.b();
    }
}
