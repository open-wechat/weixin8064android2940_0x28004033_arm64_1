package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes13.dex */
public class v4 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f87831d;

    public v4(m4 m4Var) {
        this.f87831d = m4Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(iPCBoolean != null && iPCBoolean.f64400d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doExitPageAnimationInNotMMProcess onCallback %s", objArr);
        this.f87831d.n2();
    }
}
