package ck0;

import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.magicbrush.j4;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f24403d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f24403d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVarC = n0.c(j4.class);
        o.f(mVarC, "getService(...)");
        return j4.R8((j4) mVarC, this.f24403d.e().f302069a, null, 2, null).b();
    }
}
