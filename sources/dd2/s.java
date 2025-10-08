package dd2;

import gl.m4;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f210262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m4 m4Var) {
        super(1);
        this.f210262d = m4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((m4) obj).field_liveId == this.f210262d.field_liveId);
    }
}
