package oq3;

import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f321426d;

    public i(j jVar) {
        this.f321426d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f321426d;
        jVar.f321427d.f321432e.setVisibility(0);
        n nVar = jVar.f321427d;
        nVar.f321432e.startAnimation(AnimationUtils.loadAnimation(nVar.getContext(), R.anim.f34630bc));
    }
}
