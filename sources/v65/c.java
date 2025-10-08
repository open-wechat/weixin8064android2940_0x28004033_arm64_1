package v65;

import android.animation.Animator;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f379527d;

    public c(d dVar) {
        this.f379527d = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f379527d.f373358a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        float fHeight;
        float f16;
        int iWidth;
        d dVar = this.f379527d;
        e eVar = dVar.f379534i;
        if (eVar != null) {
            eVar.b();
        }
        m2.j("MicroMsg.AdaptImageAnim", "AdaptImageAnim onAnimationEnd", null);
        dVar.f373358a = true;
        f fVar = dVar.f379535j;
        fVar.f379538f.set(fVar.f379537e);
        f fVar2 = dVar.f379535j;
        fVar2.f379553x = fVar2.d(fVar2.f379538f) * f.F;
        if (dVar.f379533h) {
            f fVar3 = dVar.f379535j;
            fVar3.f379552w = fVar3.d(fVar3.f379538f) * 3.0f;
            f fVar4 = dVar.f379535j;
            Rect rawImageRect = fVar4.getRawImageRect();
            float fWidth = (rawImageRect.width() * 1.0f) / rawImageRect.height();
            if (fWidth < (fVar4.getBoardRect().width() * 1.0f) / fVar4.getBoardRect().height()) {
                fHeight = fVar4.getBoardRect().width() / fWidth;
                fVar4.getBoardRect().height();
            } else {
                fHeight = fVar4.getBoardRect().height();
                fVar4.getBoardRect().width();
            }
            if (fVar4.c(fVar4.f379537e) % 180.0f == 0.0f) {
                f16 = fHeight * 1.0f;
                iWidth = rawImageRect.height();
            } else {
                f16 = fHeight * 1.0f;
                iWidth = rawImageRect.width();
            }
            float f17 = f16 / iWidth;
            if (fVar4.f379552w < f17) {
                fVar4.f379552w = f17 * 1.2f;
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        m2.j("MicroMsg.AdaptImageAnim", "AdaptImageAnim onAnimationStart", null);
        d dVar = this.f379527d;
        e eVar = dVar.f379534i;
        if (eVar != null) {
            eVar.onStart();
        }
        dVar.f373358a = false;
    }
}
