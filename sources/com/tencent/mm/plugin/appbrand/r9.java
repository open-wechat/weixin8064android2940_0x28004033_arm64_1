package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.pointers.PBool;

/* loaded from: classes8.dex */
public class r9 implements com.tencent.xweb.e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f82682a;

    public r9(PBool pBool) {
        this.f82682a = pBool;
    }

    @Override // com.tencent.xweb.e1
    public void a() {
        this.f82682a.value = true;
    }

    @Override // com.tencent.xweb.e1
    public void b() {
        this.f82682a.value = false;
    }
}
