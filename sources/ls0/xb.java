package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;

/* loaded from: classes6.dex */
public final class xb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f300169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f300170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f300171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJAsyncTaskInfo f300172g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(String str, long j16, di5.l lVar, MJAsyncTaskInfo mJAsyncTaskInfo) {
        super(1);
        this.f300169d = str;
        this.f300170e = j16;
        this.f300171f = lVar;
        this.f300172g = mJAsyncTaskInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder();
        String funName = this.f300169d;
        sb6.append(funName);
        sb6.append(" call cancel");
        com.tencent.mm.sdk.platformtools.m2.s("MaasFuncUtils", sb6.toString(), null);
        ms0.b bVar = ms0.b.f306467a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f300170e;
        int i16 = ms0.a.f306466b;
        kotlin.jvm.internal.o.g(funName, "funName");
        bVar.e(100, funName, "cancel", jCurrentTimeMillis, i16);
        this.f300171f.invoke(this.f300172g);
        return oh5.f0.f319900a;
    }
}
