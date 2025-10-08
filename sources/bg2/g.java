package bg2;

import com.tencent.mm.sdk.platformtools.m2;
import g32.l3;
import wq4.mo3;

/* loaded from: classes2.dex */
public class g implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final pj0.t f15518a;

    /* renamed from: b, reason: collision with root package name */
    public final pj0.r f15519b;

    public g(pj0.t tVar, pj0.r task) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f15518a = tVar;
        this.f15519b = task;
    }

    @Override // g32.l3
    public boolean a(int i16, int i17, String str, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        pj0.t tVar = this.f15518a;
        if (tVar == null) {
            return false;
        }
        int i18 = tVar.f327770f;
        pj0.r rVar = this.f15519b;
        if (i18 == rVar.f327763h) {
            return false;
        }
        rVar.b(pj0.u.f327774f);
        m2.s("CgiConsumeCallback", "[isFetchConsume] executorToken=" + tVar.f327770f + " taskToken=" + rVar.f327763h, null);
        return true;
    }
}
