package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f77309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77311f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77312g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77313h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77314i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77315m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77316n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(c2 c2Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7) {
        super(0);
        this.f77309d = c2Var;
        this.f77310e = arrayList;
        this.f77311f = arrayList2;
        this.f77312g = arrayList3;
        this.f77313h = arrayList4;
        this.f77314i = arrayList5;
        this.f77315m = arrayList6;
        this.f77316n = arrayList7;
    }

    @Override // di5.a
    public Object invoke() {
        c2 c2Var = this.f77309d;
        c2Var.mResult.f76789d = -1;
        c2Var.mResult.f76790e = "image";
        JSApiBizChooseImage$ChooseTaskRequest jSApiBizChooseImage$ChooseTaskRequest = c2Var.mRequest;
        if (jSApiBizChooseImage$ChooseTaskRequest == null) {
            kotlin.jvm.internal.o.o("mRequest");
            throw null;
        }
        if (jSApiBizChooseImage$ChooseTaskRequest.getSupportLivePhoto()) {
            c2Var.mResult.f76791f = this.f77309d.m(this.f77310e, this.f77311f, this.f77312g, this.f77313h, this.f77314i, this.f77315m, this.f77316n);
        } else {
            c2Var.mResult.f76791f = c2Var.n(this.f77310e, this.f77311f, this.f77315m, this.f77316n);
        }
        c2Var.finishProcess(c2Var.mResult);
        return oh5.f0.f319900a;
    }
}
