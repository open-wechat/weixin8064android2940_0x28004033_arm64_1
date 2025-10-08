package lt1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringCardActivity;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SpringCardActivity f300308d;

    public b(SpringCardActivity springCardActivity) {
        this.f300308d = springCardActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SpringCardActivity springCardActivity = this.f300308d;
        r3 r3Var = springCardActivity.f92059i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        springCardActivity.f92059i = r3.g(springCardActivity, springCardActivity.getString(R.string.bu5), true, 0, null);
    }
}
