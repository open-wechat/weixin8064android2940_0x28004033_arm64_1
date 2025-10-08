package f74;

import gf5.xa0;
import kotlin.Result;

/* loaded from: classes10.dex */
public final class q2 implements vj.e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f226924a;

    public q2(di5.l lVar) {
        this.f226924a = lVar;
    }

    @Override // vj.e8
    public void a(int i16, String filePath, double d16) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        Result.Companion companion = Result.INSTANCE;
        xa0 xa0Var = new xa0();
        xa0Var.f246071d = i16;
        boolean[] zArr = xa0Var.f246074g;
        zArr[1] = true;
        xa0Var.f246072e = filePath;
        zArr[2] = true;
        xa0Var.f246073f = (int) d16;
        zArr[3] = true;
        this.f226924a.invoke(Result.m310boximpl(Result.m311constructorimpl(xa0Var.toByteArray())));
    }
}
