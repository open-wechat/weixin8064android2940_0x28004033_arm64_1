package po2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f329227d;

    /* renamed from: e */
    public final /* synthetic */ int f329228e;

    /* renamed from: f */
    public final /* synthetic */ int f329229f;

    /* renamed from: g */
    public final /* synthetic */ int f329230g;

    /* renamed from: h */
    public final /* synthetic */ t f329231h;

    public r(t tVar, int i16, int i17, int i18, int i19) {
        this.f329231h = tVar;
        this.f329227d = i16;
        this.f329228e = i17;
        this.f329229f = i18;
        this.f329230g = i19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        t tVar = this.f329231h;
        FinderTabLayout finderTabLayout = tVar.f329243p;
        f4.e eVar = FinderTabLayout.W;
        finderTabLayout.getClass();
        int i16 = this.f329228e;
        int iRound = this.f329227d + Math.round((i16 - r2) * animatedFraction);
        tVar.f329243p.getClass();
        int i17 = this.f329230g;
        int iRound2 = this.f329229f + Math.round(animatedFraction * (i17 - r3));
        if (iRound == tVar.f329239i && iRound2 == tVar.f329240m) {
            return;
        }
        tVar.f329239i = iRound;
        tVar.f329240m = iRound2;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(tVar);
    }
}
