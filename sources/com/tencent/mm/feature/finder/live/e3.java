package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes9.dex */
public final class e3 implements pp2.e5 {

    /* renamed from: a */
    public final /* synthetic */ String f62814a;

    /* renamed from: b */
    public final /* synthetic */ boolean f62815b;

    /* renamed from: c */
    public final /* synthetic */ Context f62816c;

    /* renamed from: d */
    public final /* synthetic */ Intent f62817d;

    /* renamed from: e */
    public final /* synthetic */ v4 f62818e;

    /* renamed from: f */
    public final /* synthetic */ long f62819f;

    /* renamed from: g */
    public final /* synthetic */ Long f62820g;

    /* renamed from: h */
    public final /* synthetic */ String f62821h;

    /* renamed from: i */
    public final /* synthetic */ String f62822i;

    /* renamed from: j */
    public final /* synthetic */ String f62823j;

    /* renamed from: k */
    public final /* synthetic */ String f62824k;

    /* renamed from: l */
    public final /* synthetic */ Integer f62825l;

    /* renamed from: m */
    public final /* synthetic */ long f62826m;

    public e3(String str, boolean z16, Context context, Intent intent, v4 v4Var, long j16, Long l16, String str2, String str3, String str4, String str5, Integer num, long j17) {
        this.f62814a = str;
        this.f62815b = z16;
        this.f62816c = context;
        this.f62817d = intent;
        this.f62818e = v4Var;
        this.f62819f = j16;
        this.f62820g = l16;
        this.f62821h = str2;
        this.f62822i = str3;
        this.f62823j = str4;
        this.f62824k = str5;
        this.f62825l = num;
        this.f62826m = j17;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        h3.a(this.f62814a, this.f62815b, this.f62816c, this.f62817d, this.f62818e, this.f62819f, this.f62820g, this.f62821h, this.f62822i, this.f62823j, this.f62824k, this.f62825l, this.f62826m, obj instanceof FinderObject ? (FinderObject) obj : null, true);
    }
}
