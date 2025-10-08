package wk2;

import wq4.pr0;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f392952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pr0 f392953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, pr0 pr0Var) {
        super(0);
        this.f392952d = pVar;
        this.f392953e = pr0Var;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f392952d.f393014f.f383838y;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.f392953e.getInteger(14) == 1));
        }
        return oh5.f0.f319900a;
    }
}
