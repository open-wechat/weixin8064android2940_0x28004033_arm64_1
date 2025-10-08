package com.tencent.mm.plugin.appbrand.headless;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class c implements com.tencent.mm.ipcinvoker.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f73854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f73855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f73856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f73857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f73858h;

    public c(AtomicBoolean atomicBoolean, p pVar, String str, d dVar, int i16) {
        this.f73854d = atomicBoolean;
        this.f73855e = pVar;
        this.f73856f = str;
        this.f73857g = dVar;
        this.f73858h = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        BindRemoteServiceResult bindRemoteServiceResult = (BindRemoteServiceResult) obj;
        p pVar = this.f73855e;
        if (bindRemoteServiceResult == null) {
            m2.e("MicroMsg.AppBrandHeadlessStartService", "bindRemoteService onCallback with NULL data, id:" + this.f73858h, null);
            if (pVar != null) {
                p.b(pVar, -4, null, 2, null);
                return;
            }
            return;
        }
        this.f73854d.set(true);
        String str = this.f73856f;
        int i16 = bindRemoteServiceResult.f73850d;
        if (i16 == 0) {
            if (pVar != null) {
                pVar.onSuccess(str);
            }
        } else if (pVar != null) {
            pVar.a(i16, bindRemoteServiceResult.f73851e);
        }
        d0.i(str, this.f73857g);
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception exc) {
        m2.e("MicroMsg.AppBrandHeadlessStartService", "bindRemoteService onCaughtInvokeException, id:" + this.f73858h + ", exception:" + exc, null);
        p pVar = this.f73855e;
        if (pVar != null) {
            p.b(pVar, -4, null, 2, null);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
        m2.e("MicroMsg.AppBrandHeadlessStartService", "bindRemoteService onBridgeNotFound, id:" + this.f73858h, null);
        p pVar = this.f73855e;
        if (pVar != null) {
            p.b(pVar, -4, null, 2, null);
        }
    }
}
