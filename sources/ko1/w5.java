package ko1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;

/* loaded from: classes10.dex */
public class w5 implements Runnable {

    /* renamed from: d */
    public volatile int f292530d = 0;

    /* renamed from: e */
    public final boolean[] f292531e = new boolean[3];

    /* renamed from: f */
    public final TextView[] f292532f = new TextView[3];

    /* renamed from: g */
    public final int[] f292533g = new int[3];

    /* renamed from: h */
    public final int[] f292534h = {100, 100, 100};

    /* renamed from: i */
    public final /* synthetic */ CleanNewUI f292535i;

    public w5(CleanNewUI cleanNewUI, r5 r5Var) {
        this.f292535i = cleanNewUI;
    }

    public void a(int i16) {
        this.f292531e[i16] = true;
        int i17 = 0;
        while (true) {
            boolean[] zArr = this.f292531e;
            if (i17 >= zArr.length || !zArr[i17]) {
                break;
            } else {
                i17++;
            }
        }
        this.f292530d = i17;
        run();
    }

    public void b(int i16, int i17, int i18) {
        if (i17 < 0) {
            i17 = 0;
        } else if (i17 > i18) {
            i17 = i18;
        }
        int[] iArr = this.f292533g;
        iArr[i16] = Math.max(i17, iArr[i16]);
        this.f292534h[i16] = i18;
        if (i16 == this.f292530d) {
            ((rd5.t0) rd5.t0.f344539d).B(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f292530d < 0 || this.f292530d >= 3) {
            return;
        }
        this.f292532f[this.f292530d].setText(this.f292535i.getString(R.string.b7w, Integer.valueOf((this.f292533g[this.f292530d] * 100) / this.f292534h[this.f292530d])));
    }
}
