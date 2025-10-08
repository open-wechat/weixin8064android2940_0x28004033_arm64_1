package uc1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f372051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n1 n1Var) {
        super(1);
        this.f372051d = n1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.CgiWxaAppGetPrivacyUseRecord", "invokeOnCancellation", null);
        c3.b(this.f372051d);
        return f0.f319900a;
    }
}
