package vd4;

import android.opengl.GLES20;
import android.util.Size;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class r0 extends r1 {
    public boolean Q;
    public ud4.b R;
    public ud4.b S;

    public r0(int i16, int i17, int i18, int i19, int i26, int i27, boolean z16, int i28, kotlin.jvm.internal.i iVar) {
        super(i16, i17, (i28 & 4) != 0 ? i16 : i18, (i28 & 8) != 0 ? i17 : i19, (i28 & 16) != 0 ? 1 : i26, (i28 & 32) != 0 ? 2 : i27);
        this.Q = z16;
        G();
    }

    @Override // vd4.r1
    public Size A() {
        int i16 = this.f346944n;
        return (i16 == 0 || i16 == 180) ? new Size(this.f346931a, this.f346932b) : new Size(this.f346932b, this.f346931a);
    }

    @Override // vd4.r1
    public void F(boolean z16) {
        if (this.Q != z16) {
            this.Q = z16;
            G();
        }
    }

    public final void G() {
        if (this.Q) {
            if (this.R == null) {
                this.R = new ud4.b(true);
            }
        } else if (this.S == null) {
            this.S = new ud4.b(false);
        }
    }

    @Override // vd4.r1, rm0.a
    public void n() {
        ud4.b bVar = this.R;
        if (bVar != null) {
            GLES20.glDeleteProgram(bVar.f372490b);
        }
        ud4.b bVar2 = this.S;
        if (bVar2 != null) {
            GLES20.glDeleteProgram(bVar2.f372490b);
        }
        super.n();
    }

    @Override // vd4.r1, rm0.a
    public void p() {
        super.p();
        boolean z16 = this.Q;
        float[] fArr = this.f346942l;
        FloatBuffer floatBuffer = this.f346937g;
        FloatBuffer floatBuffer2 = this.f346938h;
        if (z16) {
            ud4.b bVar = this.R;
            if (bVar != null) {
                bVar.a(floatBuffer2, floatBuffer, this.C, fArr);
                return;
            }
            return;
        }
        ud4.b bVar2 = this.S;
        if (bVar2 != null) {
            bVar2.a(floatBuffer2, floatBuffer, this.C, fArr);
        }
    }
}
