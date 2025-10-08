package com.tencent.mm.plugin.shake.ui;

import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import dl.x3;
import dl.y3;

/* loaded from: classes9.dex */
public class l1 implements tw4.d1 {

    /* renamed from: a */
    public final /* synthetic */ m1 f152554a;

    public l1(m1 m1Var) {
        this.f152554a = m1Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != -1) {
            return;
        }
        DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
        m1 m1Var = this.f152554a;
        long longExtra = m1Var.f152557a.getIntent().getLongExtra("key_favorite_local_id", -1L);
        x3 x3Var = deleteFavoriteEvent.f51431g;
        x3Var.f214546a = longExtra;
        x3Var.f214548c = 8;
        deleteFavoriteEvent.e();
        long j16 = x3Var.f214546a;
        y3 y3Var = deleteFavoriteEvent.f51432h;
        boolean z16 = y3Var.f214624a;
        if (y3Var.f214624a) {
            m1Var.f152557a.finish();
        }
    }
}
