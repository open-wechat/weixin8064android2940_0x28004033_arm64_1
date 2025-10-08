package ri0;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class o0 extends rm0.e {
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f346210J;
    public int K;
    public int L;
    public int M;
    public final String N;
    public final boolean O;
    public final String P;
    public final oh5.g Q;

    public o0(int i16, int i17, int i18, int i19) {
        super(i16, i17, i18, i19, 1, 2);
        this.N = um0.n.f374270d.e();
        this.O = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_live_render_use_direct, 0) == 1;
        this.P = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_voip_render_use_direct_lists, "QUALCOMM Adreno(TM) 750$QUALCOMM Adreno(TM) 732$QUALCOMM Adreno(TM) 735", true);
        this.Q = oh5.h.a(new n0(this));
    }

    @Override // rm0.a
    public void g() {
        if (((Boolean) this.Q.getValue()).booleanValue()) {
            GLES20.glEnable(36784);
            GLES20.glHint(36784, 36787);
        }
        if (System.currentTimeMillis() - 0 <= 0) {
            int i16 = this.I;
            float fCurrentTimeMillis = 0.0f + (((System.currentTimeMillis() - 0) * 1.0f) / 0);
            int i17 = (int) (i16 * fCurrentTimeMillis);
            this.f346933c = i17;
            int i18 = this.f346210J;
            int i19 = (int) (i18 * fCurrentTimeMillis);
            this.f346934d = i19;
            if (i17 > i16) {
                this.f346933c = i16;
            }
            if (i19 > i18) {
                this.f346933c = i18;
            }
            this.K = (i16 - this.f346933c) / 2;
            this.L = (i18 - i19) / 2;
        }
        float[] fArr = this.f346942l;
        Matrix.setIdentityM(fArr, 0);
        di5.l lVar = this.f346943m;
        if (lVar != null) {
            lVar.invoke(fArr);
        }
        Matrix.rotateM(this.f346942l, 0, this.f346944n, 0.0f, 0.0f, -1.0f);
        if (this.f346946p) {
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        if (this.f346936f == 5) {
            i(this.f346933c / this.f346934d, this.f346931a / this.f346932b);
        }
        m();
        v();
        GLES20.glViewport(this.K, this.L, this.f346933c, this.f346934d);
        int i26 = this.M;
        if (i26 > 0) {
            this.M = i26 - 1;
            StringBuilder sb6 = new StringBuilder("cubeBuffer:[");
            FloatBuffer floatBuffer = this.f346938h;
            sb6.append(floatBuffer.get(0));
            sb6.append(", ");
            sb6.append(floatBuffer.get(1));
            sb6.append(" \n ");
            sb6.append(floatBuffer.get(2));
            sb6.append(", ");
            sb6.append(floatBuffer.get(3));
            sb6.append(" \n ");
            sb6.append(floatBuffer.get(4));
            sb6.append(", ");
            sb6.append(floatBuffer.get(5));
            sb6.append(" \n ");
            sb6.append(floatBuffer.get(6));
            sb6.append(", ");
            sb6.append(floatBuffer.get(7));
            sb6.append("]\ntextureCoordBuff:[");
            FloatBuffer floatBuffer2 = this.f346937g;
            sb6.append(floatBuffer2.get(0));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(1));
            sb6.append(" \n ");
            sb6.append(floatBuffer2.get(2));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(3));
            sb6.append(" \n ");
            sb6.append(floatBuffer2.get(4));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(5));
            sb6.append(" \n ");
            sb6.append(floatBuffer2.get(6));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(7));
            sb6.append("]\n");
            m2.j("LiveScreenRenderProc", sb6.toString(), null);
        }
    }

    @Override // rm0.a
    public void u(int i16, int i17) {
        super.u(i16, i17);
        this.I = i16;
        this.f346210J = i17;
    }
}
