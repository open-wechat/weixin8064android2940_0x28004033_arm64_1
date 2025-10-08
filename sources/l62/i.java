package l62;

import com.tencent.mm.sdk.platformtools.m2;
import di5.r;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.dy3;
import wq4.u52;

/* loaded from: classes3.dex */
public final class i extends q implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f296150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(4);
        this.f296150d = kVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String source = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        u52 u52Var = (u52) obj4;
        o.g(source, "source");
        l lVar = l.f296163a;
        dy3 dy3VarB = iIntValue != 1 ? iIntValue != 2 ? null : l.b(lVar, jLongValue, u52Var, 0, 4, null) : lVar.a(jLongValue, u52Var);
        this.f296150d.getClass();
        m2.j("LiveFreeTimeManager", source + " timer generator liveId:" + jLongValue + ", mode:" + iIntValue + ", " + qd2.a.f335566a.r(dy3VarB), null);
        return dy3VarB;
    }
}
