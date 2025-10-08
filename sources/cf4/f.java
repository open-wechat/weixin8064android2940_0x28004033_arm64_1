package cf4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class f implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23418a;

    public f(u uVar) {
        this.f23418a = uVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        m2.j("WeCoinConsumeLogic", "onFailed,errorType:%s,errorCode:%s, msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        u uVar = this.f23418a;
        if (i17 != -3) {
            uVar.d(new ge4.a(ge4.j.f237847f));
            return;
        }
        ef4.c0 c0Var = uVar.f23471c;
        if (c0Var == null) {
            kotlin.jvm.internal.o.o("consumePanel");
            throw null;
        }
        if (c0Var.f220909c.f()) {
            return;
        }
        m2.e("WeCoinConsumeLogic", "call cancel", null);
        u.a(uVar);
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        u.b(this.f23418a);
    }
}
