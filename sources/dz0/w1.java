package dz0;

import com.tencent.mm.plugin.finder.storage.ad0;

/* loaded from: classes2.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f217460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217461e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(di5.p pVar, long j16) {
        super(1);
        this.f217460d = pVar;
        this.f217461e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String topic = (String) obj;
        kotlin.jvm.internal.o.g(topic, "topic");
        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            this.f217460d.invoke(topic, new com.tencent.mm.plugin.finder.assist.r0(this.f217461e, 0, null, null, 14, null));
        }
        return oh5.f0.f319900a;
    }
}
