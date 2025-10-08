package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes6.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f76359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.c0 f76360e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(ICommLibReader iCommLibReader, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        super(1);
        this.f76359d = iCommLibReader;
        this.f76360e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (!(string == null || string.length() == 0)) {
            this.f76360e.evaluateJavascript(this.f76359d.n(string), null);
        }
        return oh5.f0.f319900a;
    }
}
