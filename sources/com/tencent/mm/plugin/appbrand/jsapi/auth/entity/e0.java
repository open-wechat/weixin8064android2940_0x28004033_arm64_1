package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class e0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f75030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f75032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f75033g;

    public e0(m0 m0Var, int i16, ArrayList arrayList, l lVar) {
        this.f75030d = m0Var;
        this.f75031e = i16;
        this.f75032f = arrayList;
        this.f75033g = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        x3.h(new d0((IPCBoolean) obj, this.f75030d, this.f75031e, this.f75032f, this.f75033g));
    }
}
