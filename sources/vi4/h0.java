package vi4;

import android.os.Looper;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class h0 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ m0 f382846a;

    /* renamed from: b */
    public final /* synthetic */ String f382847b;

    public h0(m0 m0Var, String str) {
        this.f382846a = m0Var;
        this.f382847b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        try {
            lf0.e eVar = new lf0.e((String) obj);
            int length = eVar.length();
            String[] strArr = new String[length];
            for (int i16 = 0; i16 < length; i16++) {
                strArr[i16] = eVar.get(i16);
            }
            if (!(length == 0)) {
                m0 m0Var = this.f382846a;
                m0Var.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new l0(m0Var, strArr));
                return;
            }
            m0 m0Var2 = this.f382846a;
            String str = this.f382847b;
            if (m0Var2.f382874t >= m0Var2.f382873s) {
                m2.s("MicroMsg.WebViewTransHelper", "performCyclicTasks finish!", null);
                return;
            }
            e4 e4Var = new e4(Looper.getMainLooper(), (d4) new j0(m0Var2, str), false);
            long j16 = m0Var2.f382872r * (m0Var2.f382874t + 1);
            e4Var.c(j16, j16);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebViewTransHelper", e16, "", new Object[0]);
        }
    }
}
