package qt2;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f339970d;

    public q0(r0 r0Var) {
        this.f339970d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        r0 r0Var = this.f339970d;
        r0Var.f339995b.f130135q.startAnimation(AnimationUtils.loadAnimation(r0Var.f339995b.getContext(), R.anim.f34631bd));
        r0Var.f339995b.f130135q.setVisibility(8);
    }
}
