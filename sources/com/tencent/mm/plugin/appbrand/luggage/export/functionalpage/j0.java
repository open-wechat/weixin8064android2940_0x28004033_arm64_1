package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import org.json.JSONException;

/* loaded from: classes8.dex */
public final class j0 implements kb1.r {

    /* renamed from: a */
    public final /* synthetic */ di5.a f80695a;

    /* renamed from: b */
    public final /* synthetic */ l0 f80696b;

    /* renamed from: c */
    public final /* synthetic */ String f80697c;

    /* renamed from: d */
    public final /* synthetic */ String f80698d;

    public j0(di5.a aVar, l0 l0Var, String str, String str2) {
        this.f80695a = aVar;
        this.f80696b = l0Var;
        this.f80697c = str;
        this.f80698d = str2;
    }

    @Override // kb1.r
    public void a() {
        this.f80695a.invoke();
    }

    @Override // kb1.r
    public void c(int i16, String str) throws JSONException {
        if (str == null) {
            str = "";
        }
        this.f80696b.d(this.f80697c, e.a("fail ".concat(str), this.f80698d));
    }

    @Override // kb1.r
    public void onCancel() throws JSONException {
        this.f80696b.d(this.f80697c, e.a("fail:auth canceled", this.f80698d));
    }
}
