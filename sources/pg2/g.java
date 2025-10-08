package pg2;

import android.content.Context;
import b32.i1;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import pp2.f5;
import rg0.j1;
import to2.c0;
import wq4.al2;
import wq4.w21;

/* loaded from: classes9.dex */
public final class g implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f327039d;

    /* renamed from: e, reason: collision with root package name */
    public final int f327040e;

    /* renamed from: f, reason: collision with root package name */
    public final String f327041f;

    /* renamed from: g, reason: collision with root package name */
    public final String f327042g;

    /* renamed from: h, reason: collision with root package name */
    public final String f327043h;

    /* renamed from: i, reason: collision with root package name */
    public final String f327044i;

    /* renamed from: m, reason: collision with root package name */
    public z f327045m;

    /* renamed from: n, reason: collision with root package name */
    public di5.s f327046n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f327047o;

    public g(Context context, int i16, String byPass, String encrypted_object_id, String object_nonce_id, String title) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(byPass, "byPass");
        kotlin.jvm.internal.o.g(encrypted_object_id, "encrypted_object_id");
        kotlin.jvm.internal.o.g(object_nonce_id, "object_nonce_id");
        kotlin.jvm.internal.o.g(title, "title");
        this.f327039d = context;
        this.f327040e = i16;
        this.f327041f = byPass;
        this.f327042g = encrypted_object_id;
        this.f327043h = object_nonce_id;
        this.f327044i = title;
    }

    public final void a(al2 contextObj, boolean z16, boolean z17, di5.s callback) {
        qp2.x xVarE;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(callback, "callback");
        sh2.a aVar = sh2.d.f356473a;
        sh2.d.f356473a.c("startFetchTabs");
        m2.j("NearbyLiveSquareTabFetcher", "fetch forcePermission:" + z16 + " isUseCache:" + z17, null);
        this.f327046n = callback;
        if (z17) {
            mh2.d dVar = mh2.d.f304978a;
            oh2.h hVar = mh2.d.f304979b;
            if (hVar != null) {
                qh2.s sVar = qh2.s.f337091a;
                boolean z18 = hVar.f319598n == oh2.a.f319587h;
                m2.j("FinderNearbyLiveLoadingReporter", "tickHasCacheFromClick isFromClick : " + qh2.s.f337094d + " hasCache: " + z18, null);
                if (qh2.s.f337094d) {
                    qh2.s.f337096f = z18;
                }
                int iOrdinal = hVar.f319598n.ordinal();
                if (iOrdinal == 1) {
                    hVar.f(new a(this, contextObj, z16));
                    return;
                } else if (iOrdinal == 5 && (xVarE = hVar.e()) != null) {
                    onSceneEnd(xVarE.f338775b, xVarE.f338774a, xVarE.f338776c, (n1) xVarE.f338777d);
                    return;
                }
            }
        }
        b(contextObj, z16, 2);
    }

    public final void b(al2 al2Var, boolean z16, int i16) {
        m2.j("NearbyLiveSquareTabFetcher", "fetchLiveSquareTabs, contextObj:" + al2Var + " forcePermission:" + z16 + " invokeSource:" + i16, null);
        if (!z16) {
            c(al2Var);
            return;
        }
        m2.j("NearbyLiveSquareTabFetcher", "fetchLiveSquareTabsForPermission, contextObj:" + al2Var + " invokeSource:" + i16, null);
        d dVar = new d(this, al2Var);
        e eVar = new e(this, al2Var);
        c0 c0Var = (c0) ((i1) d05.u.f207372a.e(f5.class).c(i1.class));
        if (!c0Var.A3()) {
            m2.s("NearbyLiveSquareTabFetcher", "fetchLiveSquareTabsForPermission no location permission", null);
        } else if (kc.a() - c0Var.D3() < 300000) {
            eVar.invoke();
        } else {
            dVar.invoke();
        }
    }

    public final void c(al2 al2Var) {
        z zVar = new z(al2Var, this.f327040e, this.f327041f, this.f327044i, this.f327042g, this.f327043h);
        this.f327045m = zVar;
        Context context = this.f327039d;
        zVar.M(context, context.getResources().getString(R.string.f9y), 500L);
        j1.d().a(4210, this);
        j1.d().g(this.f327045m);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        m2.j("NearbyLiveSquareTabFetcher", "onSceneEnd handle NetSceneNearbyLiveSquareTabs, errType:" + i16 + " errCode:" + i17, null);
        j1.d().s(4210, this);
        if ((i16 != 0 || i17 != 0) && i17 != -200008) {
            m2.e("NearbyLiveSquareTabFetcher", "onSceneEnd handle NetSceneNearbyLiveSquareTabs error", null);
            return;
        }
        com.tencent.mm.modelbase.o oVar = ((z) scene).f327093h;
        kotlin.jvm.internal.o.d(oVar);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveTabsResponse");
        sh2.d.f356473a.c("fetchTabsDone");
        ah0.v.V(new f((w21) fVar, this));
    }
}
