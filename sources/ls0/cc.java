package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;

/* loaded from: classes6.dex */
public final class cc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f299511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f299512f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJAsyncTaskInfo f299513g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(String str, long j16, di5.l lVar, MJAsyncTaskInfo mJAsyncTaskInfo) {
        super(1);
        this.f299510d = str;
        this.f299511e = j16;
        this.f299512f = lVar;
        this.f299513g = mJAsyncTaskInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ms0.b bVar = ms0.b.f306467a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f299511e;
        int i16 = ms0.a.f306466b;
        String funName = this.f299510d;
        kotlin.jvm.internal.o.g(funName, "funName");
        bVar.e(100, funName, "cancel", jCurrentTimeMillis, i16);
        this.f299512f.invoke(this.f299513g);
        return oh5.f0.f319900a;
    }
}
