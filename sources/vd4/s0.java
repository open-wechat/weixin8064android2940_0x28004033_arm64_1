package vd4;

import android.opengl.GLES20;
import com.tencent.wxmm.v2helper;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class s0 extends r1 {
    public int Q;
    public final ud4.b R;
    public final ud4.d S;
    public ud4.a T;

    public s0(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        super(i16, i17, (i28 & 4) != 0 ? i16 : i18, (i28 & 8) != 0 ? i17 : i19, (i28 & 16) != 0 ? 1 : i26, (i28 & 32) != 0 ? 2 : i27);
        this.S = new ud4.d();
        this.R = new ud4.b(true);
    }

    @Override // vd4.r1
    public void C(int i16) {
        if (i16 > 0) {
            this.f346935e = 2;
            if (this.T == null) {
                this.T = new ud4.a();
            }
            ud4.a aVar = this.T;
            if (aVar != null) {
                aVar.f372479d = i16;
            }
        }
    }

    @Override // vd4.r1
    public void D(int i16) {
        ud4.a aVar;
        if (i16 <= 0 || (aVar = this.T) == null) {
            return;
        }
        aVar.f372480e = i16 > 0;
    }

    @Override // vd4.r1
    public void E(int i16) {
        this.Q = i16;
    }

    @Override // rm0.a
    public void j(boolean z16) {
        if (this.f346935e == 2) {
            this.f346946p = !z16;
        } else {
            this.f346946p = z16;
        }
    }

    @Override // vd4.r1, rm0.a
    public void n() {
        ud4.a aVar = this.T;
        if (aVar != null) {
            GLES20.glDeleteProgram(aVar.f372481f);
            xm4.c cVar = aVar.f372476a;
            if (cVar != null) {
                cVar.a();
            }
        }
        ud4.d dVar = this.S;
        if (dVar != null) {
            lm0.c cVar2 = dVar.f372500d;
            if (cVar2 != null) {
                cVar2.close();
            }
            lm0.c cVar3 = dVar.f372501e;
            if (cVar3 != null) {
                cVar3.close();
            }
            lm0.c cVar4 = dVar.f372502f;
            if (cVar4 != null) {
                cVar4.close();
            }
            GLES20.glDeleteProgram(dVar.f372497a);
        }
        GLES20.glDeleteProgram(this.R.f372490b);
        super.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // vd4.r1, rm0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vd4.s0.p():void");
    }

    @Override // rm0.a
    public void s(int i16) {
        if (this.f346935e == 2) {
            this.f346944n = (i16 + 180) % v2helper.VOIP_ENC_HEIGHT_LV1;
        } else {
            this.f346944n = i16;
        }
    }

    @Override // vd4.r1
    public void y(ByteBuffer pBuff, int i16, int i17) {
        kotlin.jvm.internal.o.g(pBuff, "pBuff");
        ud4.d dVar = this.S;
        if (dVar != null) {
            pBuff.position(0);
            lm0.c cVar = dVar.f372500d;
            if (cVar != null) {
                cVar.a(i16, i17, 6409, pBuff, 9729, 33071);
            }
            int i18 = i16 * i17;
            pBuff.position(i18);
            lm0.c cVar2 = dVar.f372501e;
            if (cVar2 != null) {
                cVar2.a(i16 / 2, i17 / 2, 6409, pBuff, 9729, 33071);
            }
            pBuff.position((i18 * 5) / 4);
            lm0.c cVar3 = dVar.f372502f;
            if (cVar3 != null) {
                cVar3.a(i16 / 2, i17 / 2, 6409, pBuff, 9729, 33071);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    @Override // vd4.r1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(byte[] r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vd4.s0.z(byte[], int, int):void");
    }
}
