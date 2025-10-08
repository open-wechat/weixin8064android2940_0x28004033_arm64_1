package qo4;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes9.dex */
public class b0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ p90.h f338466d;

    /* renamed from: e */
    public final /* synthetic */ boolean f338467e;

    /* renamed from: f */
    public final /* synthetic */ i0 f338468f;

    /* renamed from: g */
    public final /* synthetic */ String f338469g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f338470h;

    /* renamed from: i */
    public final /* synthetic */ Context f338471i;

    /* renamed from: m */
    public final /* synthetic */ int f338472m;

    public b0(p90.h hVar, boolean z16, i0 i0Var, String str, Bundle bundle, Context context, int i16) {
        this.f338466d = hVar;
        this.f338467e = z16;
        this.f338468f = i0Var;
        this.f338469g = str;
        this.f338470h = bundle;
        this.f338471i = context;
        this.f338472m = i16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (this.f338466d != n1Var) {
            return;
        }
        rg0.j1.d().s(1200, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "doTicketsDeepLink: errType = %s; errCode = %s; errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof p90.h) {
            if (!this.f338467e) {
                ((rd5.t0) rd5.t0.f344539d).a(new a0(this, n1Var, i16, i17, str));
            } else {
                i0 i0Var = this.f338468f;
                if (i0Var != null) {
                    i0Var.b(i16, i17, str, n1Var, true);
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DeepLinkHelper", "doTicketsDeepLink justGetTranslateLinkResult, return", null);
            }
        }
    }
}
