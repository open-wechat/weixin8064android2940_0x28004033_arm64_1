package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class v7 implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f78598a;

    /* renamed from: b */
    public final /* synthetic */ int f78599b;

    /* renamed from: c */
    public final /* synthetic */ w7 f78600c;

    public v7(w7 w7Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f78600c = w7Var;
        this.f78598a = t8Var;
        this.f78599b = i16;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        this.f78598a.a(this.f78599b, this.f78600c.o("ok"));
    }
}
