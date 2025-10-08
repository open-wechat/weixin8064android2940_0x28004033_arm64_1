package c84;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import y64.v;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f20876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f20877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f20878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, long j16, float f16) {
        super(1);
        this.f20876d = rVar;
        this.f20877e = j16;
        this.f20878f = f16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r rVar = this.f20876d;
        m2.j(rVar.f20904l, "call onPrepared", null);
        if (rVar.f20898f || rVar.f20897e) {
            m2.s(rVar.f20904l, "has call stop " + rVar.f20897e + ", has call pause " + rVar.f20898f, null);
        } else {
            di5.l lVar = rVar.f20905m;
            if (lVar != null) {
                lVar.invoke(rVar);
            }
            boolean z16 = rVar.f20896d;
            y64.b bVar = rVar.f20902j;
            if (!z16) {
                long j16 = this.f20877e;
                if (j16 > 0) {
                    rVar.seek(j16);
                }
                v vVar = (v) bVar;
                float f16 = this.f20878f;
                vVar.f432470m = f16;
                y64.c cVar = vVar.f432460c;
                if (cVar != null) {
                    cVar.setPlaySpeedRatio(f16);
                }
                rVar.f20896d = true;
            }
            ((v) bVar).x(0);
        }
        return f0.f319900a;
    }
}
