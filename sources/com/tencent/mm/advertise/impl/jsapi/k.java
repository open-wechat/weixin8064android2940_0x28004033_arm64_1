package com.tencent.mm.advertise.impl.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import l23.x;

/* loaded from: classes.dex */
public final class k implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f50525d;

    public k(l lVar) {
        this.f50525d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        l lVar = this.f50525d;
        if (z16) {
            lVar.r().invoke(lVar.k());
        } else {
            lVar.r().invoke(lVar.i(x.f295369c));
        }
    }
}
