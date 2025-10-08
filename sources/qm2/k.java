package qm2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.e0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f338106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e0 e0Var) {
        super(1);
        this.f338106d = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f338106d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            m2.j("LogPost.FinderPostSpeedUpManager", "[starAdvancedProcess] progress:" + fFloatValue, null);
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}
