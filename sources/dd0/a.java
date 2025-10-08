package dd0;

import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f210132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.l lVar) {
        super(1);
        this.f210132d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Result.Companion companion = Result.INSTANCE;
        this.f210132d.invoke(Result.m310boximpl(Result.m311constructorimpl(Long.valueOf(jLongValue))));
        return f0.f319900a;
    }
}
