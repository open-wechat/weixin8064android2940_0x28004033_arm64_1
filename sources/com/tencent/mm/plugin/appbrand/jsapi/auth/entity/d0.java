package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCBoolean f75024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f75025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f75026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f75027g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f75028h;

    public d0(IPCBoolean iPCBoolean, m0 m0Var, int i16, ArrayList arrayList, l lVar) {
        this.f75024d = iPCBoolean;
        this.f75025e = m0Var;
        this.f75026f = i16;
        this.f75027g = arrayList;
        this.f75028h = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IPCBoolean iPCBoolean = this.f75024d;
        boolean z16 = iPCBoolean != null ? iPCBoolean.f64400d : false;
        int i16 = this.f75026f;
        m0 m0Var = this.f75025e;
        if (z16) {
            m0Var.f75058e.clear();
            m0Var.f75058e.addAll(this.f75027g);
            m2.j("WxaUserInfoListOperationController", "delete avatar success.index:" + i16 + "  current szie=" + m0Var.f75058e.size(), null);
        } else {
            m0Var.e(m0Var.f75058e);
            m2.j("WxaUserInfoListOperationController", "delete avatar failed, revert delete item. index:" + i16, Integer.valueOf(i16));
        }
        l lVar = this.f75028h;
        if (lVar != null) {
            lVar.a(z16);
        }
    }
}
