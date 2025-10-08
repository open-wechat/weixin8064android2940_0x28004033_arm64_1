package lu2;

import android.widget.RelativeLayout;

/* loaded from: classes9.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300609d;

    public a1(x xVar) {
        this.f300609d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f300609d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) xVar.f300715o.getLayoutParams();
        layoutParams.topMargin = xVar.f300716p.getTop() + ((xVar.f300716p.getHeight() - xVar.f300715o.getHeight()) / 2);
        xVar.f300715o.setLayoutParams(layoutParams);
    }
}
