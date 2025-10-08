package ko1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;

/* loaded from: classes.dex */
public final class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f292552d = 5;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f292553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f292554f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f292555g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292556h;

    public y1(com.tencent.mm.ui.widget.dialog.g0 g0Var, TextView textView, String str, CleanCacheUI cleanCacheUI) {
        this.f292553e = g0Var;
        this.f292554f = textView;
        this.f292555g = str;
        this.f292556h = cleanCacheUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f292552d - 1;
        this.f292552d = i16;
        if (i16 <= 0) {
            this.f292553e.dismiss();
            return;
        }
        this.f292554f.setText(this.f292555g + '\n' + this.f292556h.getString(R.string.b7s, Integer.valueOf(this.f292552d)));
        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
        t0Var.getClass();
        t0Var.z(this, 1000L, false);
    }
}
