package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f192210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f192212f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f192213g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pp2.c f192214h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f192215i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Intent intent, nx4.c cVar, long j16, long j17, pp2.c cVar2, String str) {
        super(2);
        this.f192210d = intent;
        this.f192211e = cVar;
        this.f192212f = j16;
        this.f192213g = j17;
        this.f192214h = cVar2;
        this.f192215i = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent i16 = (Intent) obj2;
        kotlin.jvm.internal.o.g(i16, "i");
        zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
        long j16 = this.f192212f;
        Intent intent = this.f192210d;
        intent.putExtra("CURRENT_FEED_ID", j16);
        intent.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
        Activity activityG = this.f192211e.g();
        long j17 = this.f192212f;
        long j18 = this.f192213g;
        pp2.c cVar = this.f192214h;
        String string = cVar.f329411b.getString(1);
        String str = string == null ? "" : string;
        String string2 = cVar.f329411b.getString(12);
        ((v52.y4) i0Var).aa(intent, activityG, j17, j18, str, string2 == null ? "" : string2, cVar.f329411b.getString(4), this.f192215i, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
        return oh5.f0.f319900a;
    }
}
