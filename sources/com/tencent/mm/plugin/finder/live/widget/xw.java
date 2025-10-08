package com.tencent.mm.plugin.finder.live.widget;

import java.util.List;
import wq4.q32;

/* loaded from: classes.dex */
public final class xw implements i62.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qp2.f f113655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f113656b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f113657c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f113658d;

    public xw(qp2.f fVar, int i16, List list, yw ywVar) {
        this.f113655a = fVar;
        this.f113656b = i16;
        this.f113657c = list;
        this.f113658d = ywVar;
    }

    @Override // i62.h0
    public void a(int i16, int i17, String str) {
        ah0.v.V(new vw(this.f113655a, i16, i17, str, this.f113658d));
    }

    @Override // i62.h0
    public void b(q32 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new ww(this.f113655a, this.f113656b, this.f113657c, this.f113658d));
    }
}
