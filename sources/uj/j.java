package uj;

import android.animation.ValueAnimator;
import com.tencent.mm.sdk.platformtools.m2;
import gk.z;
import java.util.ListIterator;

/* loaded from: classes13.dex */
public class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f373370d;

    public j(l lVar) {
        this.f373370d = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue("deltaY")).floatValue();
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("deltaX")).floatValue();
        l lVar = this.f373370d;
        float f16 = lVar.f373377h;
        z zVar = lVar.f373372c;
        float f17 = fFloatValue2 - lVar.f373378i;
        float f18 = fFloatValue - lVar.f373377h;
        String str = lVar.f373374e;
        ul.g gVar = (ul.g) zVar.d();
        if (gVar != null) {
            ListIterator listIteratorF = gVar.f();
            while (true) {
                if (!listIteratorF.hasPrevious()) {
                    break;
                }
                gf0.f fVar = (gf0.f) listIteratorF.previous();
                if (fVar.s().equals(str)) {
                    fVar.A(f17, f18, fVar.f237922o, fVar.f237921n);
                    zVar.q();
                    break;
                }
            }
        } else {
            m2.s("MicroMsg.EmojiAndTextArtist", "cache is null!", null);
        }
        lVar.f373377h = fFloatValue;
        lVar.f373378i = fFloatValue2;
    }
}
