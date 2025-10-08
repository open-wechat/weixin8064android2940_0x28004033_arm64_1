package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f192352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192353e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f192354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f192355g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pp2.c f192356h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f192357i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Intent intent, nx4.c cVar, long j16, long j17, pp2.c cVar2, String str) {
        super(0);
        this.f192352d = intent;
        this.f192353e = cVar;
        this.f192354f = j16;
        this.f192355g = j17;
        this.f192356h = cVar2;
        this.f192357i = str;
    }

    @Override // di5.a
    public Object invoke() {
        zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
        long j16 = this.f192354f;
        Intent intent = this.f192352d;
        intent.putExtra("CURRENT_FEED_ID", j16);
        intent.putExtra("LAUNCH_WITH_ANIM", true);
        Activity activityG = this.f192353e.g();
        long j17 = this.f192354f;
        long j18 = this.f192355g;
        pp2.c cVar = this.f192356h;
        String string = cVar.f329411b.getString(1);
        String str = string == null ? "" : string;
        String string2 = cVar.f329411b.getString(12);
        ((v52.y4) i0Var).aa(intent, activityG, j17, j18, str, string2 == null ? "" : string2, cVar.f329411b.getString(4), this.f192357i, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
        return oh5.f0.f319900a;
    }
}
