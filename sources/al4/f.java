package al4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.WeImageFeature;
import java.nio.Buffer;
import kc0.k;
import kotlin.jvm.internal.o;
import lc0.a0;
import wm4.a3;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a */
    public long f4166a;

    /* renamed from: b */
    public String f4167b = "";

    public final float[] a(Buffer dataBuffer, int i16, int i17) {
        o.g(dataBuffer, "dataBuffer");
        long j16 = this.f4166a;
        if (j16 == 0) {
            m2.j("MicroMsg.WeChatImageFeatureManager", "applyReq but handler is null", null);
            return new float[0];
        }
        float[] fArrNApply = WeImageFeature.nApply(j16, dataBuffer, i16, i17);
        o.f(fArrNApply, "nApply(...)");
        return fArrNApply;
    }

    public final void b() {
        m2.j("MicroMsg.WeChatImageFeatureManager", "destroyFeatureEnv >> " + this.f4166a, null);
        long j16 = this.f4166a;
        if (j16 != 0) {
            WeImageFeature.nRelease(j16);
            this.f4166a = 0L;
        }
    }

    public final boolean c(String str) {
        ((k) ((a0) n0.c(a0.class))).getClass();
        a3 a3Var = a3.f393682a;
        if (str == null) {
            str = "MODEL_PRETRAIN_IMAGE_FEATURE_NEWLIFE";
        }
        String strF = a3Var.f(str);
        if (strF == null) {
            strF = "";
        }
        this.f4167b = strF;
        if (strF.length() == 0) {
            m2.e("MicroMsg.WeChatImageFeatureManager", "initFeatureEnv model path is empty", null);
            return false;
        }
        long jNInit = WeImageFeature.nInit(this.f4167b, 2);
        this.f4166a = jNInit;
        if (jNInit == 0) {
            m2.e("MicroMsg.WeChatImageFeatureManager", "initFeatureEnv >> init error", null);
            return false;
        }
        m2.j("MicroMsg.WeChatImageFeatureManager", "init success >> " + this.f4166a, null);
        return true;
    }
}
