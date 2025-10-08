package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.FavImageServiceEvent;
import dl.u9;
import dl.v9;

/* loaded from: classes7.dex */
public class c implements e0 {
    public c(Context context) {
        FavImageServiceEvent favImageServiceEvent = new FavImageServiceEvent();
        u9 u9Var = favImageServiceEvent.f51584g;
        u9Var.f214218a = 3;
        u9Var.f214226i = context;
        favImageServiceEvent.e();
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public Bitmap a(d0 d0Var) {
        FavImageServiceEvent favImageServiceEvent = new FavImageServiceEvent();
        u9 u9Var = favImageServiceEvent.f51584g;
        u9Var.f214218a = 0;
        u9Var.f214219b = d0Var.f146151a;
        u9Var.f214220c = d0Var.f146152b;
        favImageServiceEvent.e();
        return favImageServiceEvent.f51585h.f214342a;
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public Bitmap b(c0 c0Var) {
        FavImageServiceEvent favImageServiceEvent = new FavImageServiceEvent();
        u9 u9Var = favImageServiceEvent.f51584g;
        u9Var.f214218a = 2;
        u9Var.f214228k = false;
        boolean z16 = c0Var.f146142e;
        if (z16) {
            u9Var.f214219b = c0Var.f146138a;
            u9Var.f214227j = z16;
        } else {
            u9Var.f214219b = c0Var.f146138a;
            u9Var.f214220c = c0Var.f146139b;
            u9Var.f214221d = c0Var.f146141d;
            u9Var.getClass();
        }
        favImageServiceEvent.e();
        String str = c0Var.f146138a.T;
        v9 v9Var = favImageServiceEvent.f51585h;
        Bitmap bitmap = v9Var.f214342a;
        boolean z17 = u9Var.f214227j;
        return v9Var.f214342a;
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public void c(b0 b0Var) {
        long j16 = b0Var.f146130c;
        FavImageServiceEvent favImageServiceEvent = new FavImageServiceEvent();
        u9 u9Var = favImageServiceEvent.f51584g;
        u9Var.f214218a = 1;
        u9Var.f214222e = b0Var.f146128a;
        u9Var.f214219b = b0Var.f146129b;
        u9Var.f214220c = b0Var.f146130c;
        u9Var.f214223f = b0Var.f146132e;
        u9Var.f214224g = b0Var.f146133f;
        u9Var.f214225h = b0Var.f146134g;
        favImageServiceEvent.e();
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public void d() {
        FavImageServiceEvent favImageServiceEvent = new FavImageServiceEvent();
        favImageServiceEvent.f51584g.f214218a = 4;
        favImageServiceEvent.e();
    }
}
