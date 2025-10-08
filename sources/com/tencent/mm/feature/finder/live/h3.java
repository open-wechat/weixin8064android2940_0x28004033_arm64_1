package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.w6;

/* loaded from: classes9.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f62880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f62882g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f62883h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Intent f62884i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ v4 f62885m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Long f62886n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f62887o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f62888p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f62889q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Integer f62890r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f62891s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(String str, long j16, String str2, boolean z16, Context context, Intent intent, v4 v4Var, Long l16, String str3, String str4, String str5, Integer num, long j17) {
        super(0);
        this.f62879d = str;
        this.f62880e = j16;
        this.f62881f = str2;
        this.f62882g = z16;
        this.f62883h = context;
        this.f62884i = intent;
        this.f62885m = v4Var;
        this.f62886n = l16;
        this.f62887o = str3;
        this.f62888p = str4;
        this.f62889q = str5;
        this.f62890r = num;
        this.f62891s = j17;
    }

    public static final void a(String str, boolean z16, Context context, Intent intent, v4 v4Var, long j16, Long l16, String str2, String str3, String str4, String str5, Integer num, long j17, FinderObject finderObject, boolean z17) {
        if (finderObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveFeatureService", "enterFinderProfileUI requestFinderObject null", null);
            if (z17) {
                ah0.v.V(new f3(context));
                return;
            }
            return;
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(str);
        if (z16 && ed2.h.f220512a.c(context, finderObject)) {
            return;
        }
        ah0.v.V(new g3(intent, finderObject, context, v4Var, j16, l16, str2, str3, str, str4, str5, num, j17));
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f62879d;
        if ((str.length() > 0) && !kotlin.jvm.internal.o.b(String.valueOf(this.f62880e), str)) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            long j16 = this.f62880e;
            String str2 = this.f62879d;
            FinderObject finderObjectYg = ((w6) f5Var).Yg(j16, str2, 0, false, true, "", new e3(this.f62881f, this.f62882g, this.f62883h, this.f62884i, this.f62885m, j16, this.f62886n, str2, this.f62887o, this.f62888p, this.f62889q, this.f62890r, this.f62891s));
            String str3 = this.f62881f;
            boolean z16 = this.f62882g;
            Context context = this.f62883h;
            Intent intent = this.f62884i;
            v4 v4Var = this.f62885m;
            long j17 = this.f62880e;
            Long l16 = this.f62886n;
            String str4 = this.f62879d;
            String str5 = this.f62887o;
            String str6 = this.f62888p;
            String str7 = this.f62889q;
            Integer num = this.f62890r;
            long j18 = this.f62891s;
            if (finderObjectYg == null) {
                finderObjectYg = null;
            }
            a(str3, z16, context, intent, v4Var, j17, l16, str4, str5, str6, str7, num, j18, finderObjectYg, false);
        }
        return oh5.f0.f319900a;
    }
}
