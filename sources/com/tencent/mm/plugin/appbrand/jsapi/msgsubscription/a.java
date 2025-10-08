package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.yf5;

/* loaded from: classes13.dex */
public final class a implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ww0.d f77460a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ww0.b f77461b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ww0.e f77462c;

    public a(ww0.d dVar, ww0.b bVar, ww0.e eVar) {
        this.f77460a = dVar;
        this.f77461b = bVar;
        this.f77462c = eVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        yf5 yf5Var = (yf5) obj;
        ww0.e eVar = this.f77462c;
        ww0.b bVar = this.f77461b;
        ww0.d dVar = this.f77460a;
        if (yf5Var == null) {
            m2.e("Luggage.WXA.FULL.CompatNetSceneDispatcherDefaultAdapter", "onTerminate null response, uri=" + ((ww0.c) dVar).f417745e, null);
            if (bVar != null) {
                ((nw0.f) bVar).b(4, -1, null, eVar);
                return;
            }
            return;
        }
        try {
            ((ww0.c) dVar).f417743c.parseFrom(yf5Var.toByteArray());
            if (bVar != null) {
                ((nw0.f) bVar).b(0, 0, null, eVar);
            }
        } catch (IOException e16) {
            m2.e("Luggage.WXA.FULL.CompatNetSceneDispatcherDefaultAdapter", "onTerminate uri=" + ((ww0.c) dVar).f417745e + ", parse responseProtoBuf get e=" + e16, null);
            if (bVar != null) {
                ((nw0.f) bVar).b(5, 0, null, eVar);
            }
        }
    }
}
