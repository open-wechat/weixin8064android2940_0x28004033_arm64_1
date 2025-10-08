package com.tencent.mm.plugin.appbrand.jsapi.lab;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.jsapi.l;

/* loaded from: classes8.dex */
public class e implements r {

    /* renamed from: d */
    public final /* synthetic */ l f76598d;

    /* renamed from: e */
    public final /* synthetic */ int f76599e;

    /* renamed from: f */
    public final /* synthetic */ h f76600f;

    public e(h hVar, l lVar, int i16) {
        this.f76600f = hVar;
        this.f76598d = lVar;
        this.f76599e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        h hVar = this.f76600f;
        int i16 = this.f76599e;
        l lVar = this.f76598d;
        if (iPCBoolean == null || !iPCBoolean.f64400d) {
            lVar.a(i16, hVar.o("fail"));
        } else {
            lVar.a(i16, hVar.o("ok"));
        }
    }
}
