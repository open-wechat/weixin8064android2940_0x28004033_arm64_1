package k83;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m1 f287471d;

    public j1(m1 m1Var) {
        this.f287471d = m1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m1 m1Var = this.f287471d;
        int i16 = ((ViewGroup.MarginLayoutParams) m1Var.f287508h.getLayoutParams()).bottomMargin;
        int height = (int) (m1Var.f287511n.getHeight() - ((r1.getHeight() + i16) + r2.topMargin));
        RecyclerView recyclerView = m1Var.f287510m;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
        int i17 = (i1.f287437i * 3) + (i1.f287432d * 2);
        if (height >= i17) {
            layoutParams.height = i17;
        } else {
            layoutParams.height = height;
        }
        recyclerView.setLayoutParams(layoutParams);
    }
}
