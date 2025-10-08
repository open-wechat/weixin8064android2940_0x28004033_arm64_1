package qn2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oh5.n;
import ph5.d0;
import ph5.p0;
import qn2.m;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final Map f338209e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final Map f338210f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final Map f338211g = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final f f338212a;

    /* renamed from: b, reason: collision with root package name */
    public final c f338213b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f338214c;

    /* renamed from: d, reason: collision with root package name */
    public final List f338215d;

    public m(f playStrategy, c conflictStrategy, List interceptors, final o lifecycle, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            a20 a20Var = a20.f118939a;
            int iIntValue = ((Number) ((o32.g) ((n) a20.Gb).getValue()).p()).intValue();
            playStrategy = iIntValue != 0 ? iIntValue != 1 ? f.f338185f : f.f338184e : f.f338183d;
        }
        if ((i16 & 2) != 0) {
            a20 a20Var2 = a20.f118939a;
            conflictStrategy = ((Number) ((o32.g) ((n) a20.Hb).getValue()).p()).intValue() == 0 ? c.f338178d : c.f338179e;
        }
        interceptors = (i16 & 4) != 0 ? p0.f327427d : interceptors;
        kotlin.jvm.internal.o.g(playStrategy, "playStrategy");
        kotlin.jvm.internal.o.g(conflictStrategy, "conflictStrategy");
        kotlin.jvm.internal.o.g(interceptors, "interceptors");
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        this.f338212a = playStrategy;
        this.f338213b = conflictStrategy;
        this.f338214c = true;
        ArrayList arrayList = new ArrayList();
        this.f338215d = arrayList;
        lifecycle.a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.finder.view.animation.btncarousel.ToolbarButtonCarouselAnimationHelper$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                Map map = m.f338209e;
                Iterator it = ((LinkedHashMap) m.f338211g).entrySet().iterator();
                while (it.hasNext()) {
                    ((Animator) ((Map.Entry) it.next()).getValue()).cancel();
                }
                ((LinkedHashMap) m.f338211g).clear();
                ((LinkedHashMap) m.f338210f).clear();
                m2.j("ToolbarButtonCarouselAnimationHelper", "removeAllHolders", null);
                lifecycle.c(this);
            }
        });
        arrayList.addAll(interceptors);
    }

    public static final void a(m mVar, rn2.b bVar, List list, s0 s0Var) {
        int i16;
        int i17;
        m mVar2 = mVar;
        s0 s0Var2 = s0Var;
        mVar.getClass();
        int iHashCode = s0Var.hashCode();
        c cVar = c.f338179e;
        Map map = f338211g;
        if (mVar2.f338213b == cVar) {
            Animator animator = (Animator) ((LinkedHashMap) map).get(Integer.valueOf(iHashCode));
            if (animator != null) {
                animator.cancel();
            } else {
                m2.j("ToolbarButtonCarouselAnimationHelper", "startButtonEduAnimation: lastAnimator is null", null);
            }
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var2.f20435i;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b bVar2 = ((a) it.next()).f338174c;
            arrayList.add(new oh5.l(bVar2, mVar2.b(bVar2, s0Var2)));
        }
        kotlin.jvm.internal.o.d(baseFinderFeed);
        bVar.b(arrayList, baseFinderFeed);
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
        for (Iterator it5 = list.iterator(); it5.hasNext(); it5 = it5) {
            a aVar = (a) it5.next();
            long j16 = aVar.f338172a;
            b bVar3 = aVar.f338174c;
            int iOrdinal = bVar3.ordinal();
            if (iOrdinal == 0) {
                i16 = R.id.f43303ng5;
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                i16 = R.id.a_x;
            }
            View viewN = s0Var2.n(i16);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            ViewGroup viewGroup = (ViewGroup) viewN;
            int iOrdinal2 = bVar3.ordinal();
            if (iOrdinal2 == 0) {
                i17 = R.id.f43301ng3;
            } else {
                if (iOrdinal2 != 1) {
                    throw new oh5.j();
                }
                i17 = R.id.i1g;
            }
            View viewN2 = s0Var2.n(i17);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            TextView textViewB = mVar2.b(bVar3, s0Var2);
            int i18 = viewGroup.getLayoutParams().height;
            int height = viewGroup.getHeight();
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.height = height;
            viewGroup.setLayoutParams(layoutParams);
            int height2 = viewN2.getHeight();
            textViewB.setVisibility(0);
            textViewB.setAlpha(0.0f);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(j16);
            duration.addUpdateListener(new h(viewN2, height2, textViewB));
            ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(j16);
            duration2.addUpdateListener(new i(viewN2, height2, textViewB));
            duration2.setStartDelay(aVar.f338173b);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(duration, duration2);
            j jVar = new j(viewN2, textViewB, viewGroup, i18);
            animatorSet2.addListener(new g(jVar, s0Var, aVar, jVar, s0Var, aVar));
            arrayList2.add(animatorSet2);
            mVar2 = mVar;
            s0Var2 = s0Var;
            iHashCode = iHashCode;
        }
        int i19 = iHashCode;
        animatorSet.playTogether(arrayList2);
        animatorSet.addListener(new l(i19, s0Var, i19, s0Var));
        map.put(Integer.valueOf(i19), animatorSet);
        animatorSet.start();
    }

    public final TextView b(b bVar, s0 s0Var) {
        int i16;
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            i16 = R.id.s77;
        } else {
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
            i16 = R.id.rts;
        }
        View viewN = s0Var.n(i16);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        return (TextView) viewN;
    }
}
