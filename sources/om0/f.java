package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f320702d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f320703e;

    /* renamed from: f */
    public final /* synthetic */ long f320704f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f320705g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, byte[] bArr, long j16, di5.l lVar) {
        super(0);
        this.f320702d = kVar;
        this.f320703e = bArr;
        this.f320704f = j16;
        this.f320705g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f320702d.f320747v) {
            try {
                pm0.c.l(this.f320702d.f320726a, this.f320703e, false, 2, null);
                this.f320702d.f320726a.p();
                k kVar = this.f320702d;
                if (kVar.f320732g != null) {
                    kVar.i(this.f320704f);
                    um0.h hVar = this.f320702d.f320730e;
                    if (hVar != null) {
                        um0.i.f374260a.v(hVar.f374256a, hVar.f374257b);
                    }
                }
                di5.l lVar = this.f320702d.f320731f;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
                this.f320705g.invoke(this.f320703e);
            } catch (Exception e16) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecWriteYUVError", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 27L, 1L);
                m2.n(this.f320702d.f320727b, e16, "", new Object[0]);
                di5.l lVar2 = this.f320702d.f320731f;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
            }
        } else {
            m2.e(this.f320702d.f320727b, "requestDraw not init now", null);
        }
        return oh5.f0.f319900a;
    }
}
