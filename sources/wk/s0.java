package wk;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f392640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f392641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f392642f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f392643g;

    public s0(q0 q0Var, n1 n1Var, int i16, int i17) {
        this.f392643g = q0Var;
        this.f392640d = n1Var;
        this.f392641e = i16;
        this.f392642f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        String str;
        long jA;
        n1 n1Var = this.f392640d;
        int type = n1Var.getType();
        q0 q0Var = this.f392643g;
        if (type == 128) {
            q0Var.f392624m = false;
            dw0.l lVar = (dw0.l) n1Var;
            i16 = lVar.f216667i;
            str = lVar.f216664f;
        } else if (n1Var.getType() != 127) {
            m2.e("MicroMsg.SceneVoiceService", "onSceneEnd Error SceneType:" + n1Var.getType(), null);
            return;
        } else {
            q0Var.f392625n = false;
            dw0.p pVar = (dw0.p) n1Var;
            i16 = pVar.f216697n;
            str = pVar.f216692f;
        }
        dw0.w0 w0VarJ = dw0.x0.j(str);
        if (n1Var.getType() == 128 && w0VarJ != null) {
            if (((w0VarJ.f216754v & 1) != 0) && w0VarJ.f216741i != 98) {
                dw0.x0.s(str);
                m2.s("MicroMsg.SceneVoiceService", "re-download set error", null);
            }
        }
        if (str == null || ((HashMap) q0Var.f392623i).get(str) == null) {
            jA = 0;
        } else {
            Map map = q0Var.f392623i;
            jA = ((eo.j) ((HashMap) map).get(str)).a();
            ((HashMap) map).remove(str);
        }
        StringBuilder sb6 = new StringBuilder("onSceneEnd SceneType:");
        sb6.append(n1Var.getType());
        sb6.append(" errtype:");
        int i17 = this.f392641e;
        sb6.append(i17);
        sb6.append(" errCode:");
        sb6.append(this.f392642f);
        sb6.append(" retCode:");
        sb6.append(i16);
        sb6.append(" file:");
        sb6.append(str);
        sb6.append(" time:");
        sb6.append(jA);
        m2.j("MicroMsg.SceneVoiceService", sb6.toString(), null);
        if (i17 == 3 && i16 != 0) {
            q0Var.f392627p--;
        } else if (i17 != 0) {
            q0Var.f392627p = 0;
        }
        m2.j("MicroMsg.SceneVoiceService", "onSceneEnd stop:" + q0Var.f392627p + " running:" + q0Var.f392626o + " recving:" + q0Var.f392624m + " sending:" + q0Var.f392625n, null);
        if (q0Var.f392627p > 0) {
            q0.b(q0Var);
            return;
        }
        if (q0Var.f392625n || q0Var.f392624m) {
            return;
        }
        q0Var.c();
        m2.j("MicroMsg.SceneVoiceService", "onSceneEnd fin and try next delay 3s [%d, %d] [%b]", Integer.valueOf(i17), Integer.valueOf(i16), Boolean.valueOf(q0.f392616t));
        if (q0.f392616t && i17 == 4) {
            q0Var.d().postDelayed(new r0(this), 10000L);
        }
    }

    public String toString() {
        return super.toString() + "|onSceneEnd";
    }
}
