package uz1;

import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f377027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f377028e;

    public i(q qVar, double d16) {
        this.f377028e = qVar;
        this.f377027d = d16;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f377028e;
        int i16 = qVar.A.getContext().getResources().getDisplayMetrics().widthPixels;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) qVar.A.getLayoutParams();
        int i17 = (int) (i16 * 0.7d);
        layoutParams.width = i17;
        double d16 = this.f377027d;
        layoutParams.height = (int) (i17 * d16);
        layoutParams.addRule(13, -1);
        qVar.A.setLayoutParams(layoutParams);
        qVar.A.setAspectRatio(d16);
        qVar.A.getmAspectRatio();
    }
}
