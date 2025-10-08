package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.autogen.events.DeleteFavoriteEvent;

/* loaded from: classes9.dex */
public class k0 implements tw4.d1 {

    /* renamed from: a */
    public final /* synthetic */ l0 f150237a;

    public k0(l0 l0Var) {
        this.f150237a = l0Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != -1) {
            return;
        }
        DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
        l0 l0Var = this.f150237a;
        long longExtra = l0Var.f150242a.getIntent().getLongExtra("key_favorite_local_id", -1L);
        dl.x3 x3Var = deleteFavoriteEvent.f51431g;
        x3Var.f214546a = longExtra;
        x3Var.f214548c = 10;
        deleteFavoriteEvent.e();
        long j16 = x3Var.f214546a;
        dl.y3 y3Var = deleteFavoriteEvent.f51432h;
        boolean z16 = y3Var.f214624a;
        if (y3Var.f214624a) {
            l0Var.f150242a.finish();
        }
    }
}
