package v24;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f377924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f377925e;

    public c(n nVar, m mVar) {
        this.f377925e = nVar;
        this.f377924d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f377924d;
        int measuredHeight = mVar.f377958n.getMeasuredHeight();
        if (measuredHeight > 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mVar.f377946b.getLayoutParams();
            n nVar = this.f377925e;
            layoutParams.topMargin = is4.a.f(nVar.f377961o, R.dimen.f36462bl);
            mVar.f377946b.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) mVar.f377947c.getLayoutParams();
            layoutParams2.topMargin = is4.a.f(nVar.f377961o, R.dimen.f36462bl);
            mVar.f377947c.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) mVar.f377945a.getLayoutParams();
            layoutParams3.topMargin = (int) ((measuredHeight * 0.5f) - is4.a.f(nVar.f377961o, R.dimen.f36511cs));
            mVar.f377945a.setLayoutParams(layoutParams3);
        }
    }
}
