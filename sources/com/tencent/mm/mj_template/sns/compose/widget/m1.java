package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f65987d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(androidx.paging.compose.e eVar) {
        super(0);
        this.f65987d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicSearchPanel", "MusicList: load error, user retry", null);
        z4.y4 y4Var = this.f65987d.f7393c.f441714b;
        if (y4Var != null) {
            y4Var.a();
        }
        return oh5.f0.f319900a;
    }
}
