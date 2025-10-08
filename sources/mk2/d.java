package mk2;

import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.sdk.platformtools.m2;
import j23.a0;
import j23.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f305687d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m mVarC = n0.c(f4.class);
        o.f(mVarC, "getService(...)");
        p pVarY7 = a0.Y7((a0) mVarC, "MagicReward", null, 2, null);
        m2.j("MagicRewardView", "initialize kv storage " + pVarY7, null);
        return pVarY7;
    }
}
