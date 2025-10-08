package com.tencent.mm.plugin.appbrand.page;

import android.view.View;

/* loaded from: classes8.dex */
public class t9 extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f82014h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f82015i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f82016j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float[] f82017k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f82018l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f82019m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f82020n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f82021o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ba f82022p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(ba baVar, long j16, Boolean bool, View view, int i16, int i17, float[] fArr, int i18, boolean z16, boolean z17, boolean z18) {
        super(j16, bool);
        this.f82022p = baVar;
        this.f82014h = view;
        this.f82015i = i16;
        this.f82016j = i17;
        this.f82017k = fArr;
        this.f82018l = i18;
        this.f82019m = z16;
        this.f82020n = z17;
        this.f82021o = z18;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return Boolean.valueOf(this.f82022p.g(this.f82014h, this.f82015i, this.f82016j, this.f82017k, this.f82018l, this.f82019m, this.f82020n, this.f82021o));
    }
}
