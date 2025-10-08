package gc5;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qbar.QbarNative$QbarAiModelParam;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import w80.q2;
import w80.r2;
import w80.s2;

/* loaded from: classes13.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f237412d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f237413e;

    /* renamed from: f, reason: collision with root package name */
    public final QbarNative$QbarAiModelParam f237414f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f237415g;

    /* renamed from: h, reason: collision with root package name */
    public final r2 f237416h;

    /* renamed from: i, reason: collision with root package name */
    public final String f237417i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r0 f237418m;

    public q0(r0 r0Var, String str, Bitmap bitmap, QbarNative$QbarAiModelParam qbarNative$QbarAiModelParam, int[] iArr, r2 r2Var) {
        this.f237418m = r0Var;
        this.f237415g = new int[]{0};
        this.f237412d = str;
        this.f237413e = bitmap;
        this.f237414f = qbarNative$QbarAiModelParam;
        if (iArr != null && iArr.length > 0) {
            this.f237415g = iArr;
        }
        this.f237416h = r2Var;
        this.f237417i = r2Var != null ? r2Var.f389760d : null;
    }

    public final void a(s2 s2Var, r2 r2Var) {
        synchronized (this.f237418m.f237429d) {
            if (((HashMap) this.f237418m.f237428c).containsKey(this.f237412d)) {
                Iterator it = ((List) ((HashMap) this.f237418m.f237428c).get(this.f237412d)).iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    if (((HashMap) this.f237418m.f237427b).containsKey(Long.valueOf(jLongValue))) {
                        ((q2) ((HashMap) this.f237418m.f237427b).get(Long.valueOf(jLongValue))).a(jLongValue, s2Var);
                        ((HashMap) this.f237418m.f237427b).remove(Long.valueOf(jLongValue));
                    }
                    ((HashMap) this.f237418m.f237426a).remove(Long.valueOf(jLongValue));
                }
                ((HashMap) this.f237418m.f237428c).remove(this.f237412d);
            }
            if (((HashMap) this.f237418m.f237428c).isEmpty()) {
                Object[] objArr = new Object[1];
                objArr[0] = r2Var != null ? Boolean.valueOf(r2Var.f389763g) : "null";
                m2.j("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] release QBar %s", objArr);
                synchronized (this.f237418m.f237430e) {
                    Object[] objArr2 = new Object[1];
                    objArr2[0] = r2Var != null ? Boolean.valueOf(r2Var.f389763g) : "null";
                    m2.j("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] release QBar %s", objArr2);
                    n0 n0Var = n0.f237399a;
                    if (n0Var.d() && (r2Var == null || r2Var.f389763g)) {
                        n0Var.release();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 1544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gc5.q0.run():void");
    }
}
