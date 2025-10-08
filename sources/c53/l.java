package c53;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.MediaGalleryVideoSeekBar;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.tools.r6;
import com.tencent.mm.sdk.platformtools.m2;
import hl.e1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.i0;

/* loaded from: classes3.dex */
public final class l extends n43.d implements r6, e {

    /* renamed from: s, reason: collision with root package name */
    public final l43.p f19670s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f19671t;

    /* renamed from: u, reason: collision with root package name */
    public e1 f19672u;

    /* renamed from: v, reason: collision with root package name */
    public int f19673v;

    /* renamed from: w, reason: collision with root package name */
    public int f19674w;

    /* renamed from: x, reason: collision with root package name */
    public final Runnable f19675x;

    /* renamed from: y, reason: collision with root package name */
    public final oq3.e f19676y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(l43.p apiCenter) {
        super(apiCenter, "MediaGallery.VideoOperationLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f19670s = apiCenter;
        this.f19671t = oh5.h.a(new i(this));
        this.f19675x = new k(this);
        this.f19676y = new j(this);
    }

    @Override // l43.e, l43.n
    public l43.p C() {
        return this.f19670s;
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_b, (ViewGroup) null);
        this.f19672u = new e1(viewInflate);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    public void S() {
        e1 e1Var = this.f19672u;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var.a().setVisibility(8);
        e1 e1Var2 = this.f19672u;
        if (e1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var2.b().setIsPlay(false);
        e1 e1Var3 = this.f19672u;
        if (e1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var3.b().a(0);
        G().clearAnimation();
        View viewG = G();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/video/VideoOperationLayer", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewG, "com/tencent/mm/plugin/media/video/VideoOperationLayer", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void T(boolean z16) {
        e1 e1Var = this.f19672u;
        if (e1Var != null) {
            e1Var.b().setIsPlay(z16);
        } else {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
    }

    public void U(int i16, int i17) {
        m2.j("MediaGallery.VideoOperationLayer", "progress: " + i16 + ' ' + i17, null);
        this.f19673v = i16 / 1000;
        this.f19674w = i17 / 1000;
        e1 e1Var = this.f19672u;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MediaGalleryVideoSeekBar mediaGalleryVideoSeekBarB = e1Var.b();
        Runnable runnable = this.f19675x;
        mediaGalleryVideoSeekBarB.removeCallbacks(runnable);
        e1 e1Var2 = this.f19672u;
        if (e1Var2 != null) {
            e1Var2.b().post(runnable);
        } else {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r6
    public void a(float f16) {
        ki5.d apiKClass = i0.a(m.class);
        l43.p pVar = this.f19670s;
        pVar.getClass();
        kotlin.jvm.internal.o.g(apiKClass, "apiKClass");
        m mVar = (m) pVar.a(ci5.a.b(apiKClass));
        if (mVar != null) {
            f53.a aVar = ((s) mVar).f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            ThumbPlayerViewContainer thumbPlayerViewContainer = ((f53.i) aVar).f226000b;
            kotlin.jvm.internal.o.e(thumbPlayerViewContainer, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
            thumbPlayerViewContainer.setVideoSpeedRatio(f16);
            float f17 = thumbPlayerViewContainer.getF();
            e1 e1Var = this.f19672u;
            if (e1Var == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            e1Var.b().setSpeedRatio(f17);
            e1 e1Var2 = this.f19672u;
            if (e1Var2 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            e1Var2.b().B();
            K("onVideoSpeedChanged " + f17, new Object[0]);
        }
    }

    @Override // l43.e, l43.l
    public void b(l43.r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        super.b(bindContext);
        S();
        d53.c cVarA = bindContext.f295711a.a();
        U(0, (int) (cVarA != null ? cVarA.f208201d : 0L));
    }

    @Override // l43.l
    public void e(float f16) {
        if (f16 > 0.0f) {
            View viewG = G();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/video/VideoOperationLayer", "onPageVerticalExit", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewG.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/media/video/VideoOperationLayer", "onPageVerticalExit", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // l43.e, l43.l
    public void h() {
        this.f295707n = false;
        e1 e1Var = this.f19672u;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var.b().setSpeedRatio(1.0f);
        e1 e1Var2 = this.f19672u;
        if (e1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var2.b().B();
        S();
    }

    @Override // l43.l
    public void p(float f16) {
        float f17 = 1.0f - f16;
        e1 e1Var = this.f19672u;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        View view = e1Var.f262598a;
        float fMax = Math.max(1.0f - (f17 * 2), 0.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMax));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/media/video/VideoOperationLayer", "onPageHorizontalScroll", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/media/video/VideoOperationLayer", "onPageHorizontalScroll", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // l43.e, l43.l
    public void s(View parentView) throws Resources.NotFoundException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
        new h53.b().a(G());
        e1 e1Var = this.f19672u;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (e1Var.f262601d == null) {
            e1Var.f262601d = (FrameLayout) e1Var.f262598a.findViewById(R.id.f40426bz2);
        }
        FrameLayout frameLayout = e1Var.f262601d;
        kotlin.jvm.internal.o.f(frameLayout, "getCloseBtn(...)");
        n43.d.O(this, frameLayout, null, new f(this), 1, null);
        e1 e1Var2 = this.f19672u;
        if (e1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MediaGalleryVideoSeekBar mediaGalleryVideoSeekBarB = e1Var2.b();
        kotlin.jvm.internal.o.f(mediaGalleryVideoSeekBarB, "getSeekBar(...)");
        String strP = P(mediaGalleryVideoSeekBarB);
        Map map = this.f308674o;
        if (map.containsKey(strP)) {
            throw new RuntimeException("register touchable view, duplicate id: " + strP);
        }
        map.put(strP, new n43.l(mediaGalleryVideoSeekBarB));
        e1 e1Var3 = this.f19672u;
        if (e1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MediaGalleryVideoSeekBar mediaGalleryVideoSeekBarB2 = e1Var3.b();
        mediaGalleryVideoSeekBarB2.setVisibility(0);
        mediaGalleryVideoSeekBarB2.setOnPlayTextUpdate(new g(this));
        mediaGalleryVideoSeekBarB2.F(mediaGalleryVideoSeekBarB2.getLightStyle());
        mediaGalleryVideoSeekBarB2.setExtendPlayBtnClick(true);
        e1 e1Var4 = this.f19672u;
        if (e1Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var4.b().setPlayBtnOnClickListener(new h(this));
        e1 e1Var5 = this.f19672u;
        if (e1Var5 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        e1Var5.b().setIplaySeekCallback(this.f19676y);
        e1 e1Var6 = this.f19672u;
        if (e1Var6 != null) {
            e1Var6.b().setOnVideoSpeedChangeListener(this);
        } else {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
    }

    @Override // l43.e, h53.c
    public void u() throws Resources.NotFoundException, ClassNotFoundException {
        new h53.b().a(G());
    }

    @Override // l43.e, h53.c
    public void v() throws Resources.NotFoundException, ClassNotFoundException {
        new h53.b().b(G());
    }
}
