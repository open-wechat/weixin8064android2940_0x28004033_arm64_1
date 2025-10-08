package j03;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f275372d;

    public x(y yVar) {
        this.f275372d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        y yVar = this.f275372d;
        yVar.f275374b.f275356v.startAnimation(AnimationUtils.loadAnimation(yVar.f275374b.getContext(), R.anim.bd));
        yVar.f275374b.f275356v.setVisibility(8);
    }
}
