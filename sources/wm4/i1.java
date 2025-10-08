package wm4;

import wq4.cv6;

/* loaded from: classes4.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f393789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393790e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(int i16, int i17) {
        super(1);
        this.f393789d = i16;
        this.f393790e = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cv6 cv6Var = (cv6) obj;
        return Boolean.valueOf(cv6Var.f396829d == this.f393789d && cv6Var.f396830e == this.f393790e);
    }
}
