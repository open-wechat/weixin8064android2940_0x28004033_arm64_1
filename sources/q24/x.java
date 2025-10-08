package q24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f332730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f332732f;

    public x(a0 a0Var, n1 n1Var, int i16, int i17) {
        this.f332732f = a0Var;
        this.f332730d = n1Var;
        this.f332731e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        String str;
        a0.f332662q++;
        n1 n1Var = this.f332730d;
        int type = n1Var.getType();
        a0 a0Var = this.f332732f;
        if (type == 128) {
            a0Var.f332666g = false;
            dw0.l lVar = (dw0.l) n1Var;
            i16 = lVar.f216667i;
            str = lVar.f216664f;
        } else {
            if (n1Var.getType() != 329) {
                m2.e("MicroMsg.VoiceRemindService", "onSceneEnd Error SceneType:" + n1Var.getType(), null);
                a0.f332662q = a0.f332662q + (-1);
                return;
            }
            a0Var.f332667h = false;
            g gVar = (g) n1Var;
            i16 = gVar.f332687h;
            str = gVar.f332685f;
        }
        if (str != null && ((HashMap) a0Var.f332665f).get(str) != null) {
            Map map = a0Var.f332665f;
            ((eo.j) ((HashMap) map).get(str)).a();
            ((HashMap) map).remove(str);
        }
        n1Var.getType();
        int i17 = this.f332731e;
        if (i17 == 3 && i16 != 0) {
            a0Var.f332669m--;
        } else if (i17 != 0) {
            a0Var.f332669m = 0;
        }
        int i18 = a0Var.f332669m;
        boolean z16 = a0Var.f332666g;
        boolean z17 = a0Var.f332667h;
        if (i18 > 0) {
            a0.a(a0Var);
        } else if (!z17 && !z16) {
            a0Var.b();
        }
        a0.f332662q--;
    }
}
