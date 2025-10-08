package l93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f296878d;

    /* renamed from: e */
    public final /* synthetic */ long f296879e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, long j16) {
        super(0);
        this.f296878d = tVar;
        this.f296879e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f296878d;
        if (!tVar.p()) {
            long j16 = this.f296879e;
            if (1 <= j16 && j16 <= tVar.o()) {
                tVar.l();
                t.t(this.f296878d, new MultiTaskInfo(), null, false, 4, null);
                tVar.r(j16);
                m2.j("MicroMsg.MultiTaskNewUIManager", "tryAttachFloatBallContainer timeLeft: " + j16, null);
            }
        }
        return f0.f319900a;
    }
}
