package rh2;

import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f345965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f345966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f345967f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f0 f0Var, e0 e0Var, int i16) {
        super(0);
        this.f345965d = f0Var;
        this.f345966e = e0Var;
        this.f345967f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f345965d.f292775d;
        e0 e0Var = this.f345966e;
        if (i16 == 1) {
            m mVarC = n0.c(fc5.f.class);
            o.f(mVarC, "getService(...)");
            fc5.f.Be((fc5.f) mVarC, fc5.e.f227800g, e0Var.f292774d, null, 4, null);
        } else if (i16 != 2) {
            m2.j("NearbyRefreshServiceImp", "finderLiveHomeEntranceExposePredict: predict do nothing, op=" + this.f345967f, null);
            if (((g) ((fc5.f) n0.c(fc5.f.class))).fa()) {
                ((g) ((fc5.f) n0.c(fc5.f.class))).f345972h = "";
            }
        } else {
            m mVarC2 = n0.c(fc5.f.class);
            o.f(mVarC2, "getService(...)");
            fc5.f.Be((fc5.f) mVarC2, fc5.e.f227797d, e0Var.f292774d, null, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
