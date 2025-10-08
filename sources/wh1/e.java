package wh1;

import android.animation.Animator;
import com.tencent.mm.plugin.ball.model.BallInfo;
import ki1.p1;

/* loaded from: classes13.dex */
public class e implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f392023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f392024e;

    public e(b bVar, k kVar) {
        this.f392024e = bVar;
        this.f392023d = kVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        k kVar;
        BallInfo ballInfo;
        b bVar = this.f392024e;
        fi1.c cVar = bVar.f392014m;
        if (cVar != null) {
            cVar.getClass();
        }
        fi1.e eVar = bVar.f392013i;
        if (eVar == null || (kVar = this.f392023d) == null || (ballInfo = kVar.f392034d) == null) {
            return;
        }
        eVar.b(ballInfo, kVar.f392035e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        fi1.c cVar = this.f392024e.f392014m;
        if (cVar != null) {
            ((p1) cVar).a();
        }
    }
}
