package cp0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class j extends BaseComposingPanel {
    public ViewGroup A;
    public LinearLayoutCompat B;
    public LinearLayoutCompat C;
    public View D;
    public ImageView E;
    public TextView F;
    public final int G;
    public boolean H;
    public pq0.a0 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f204859J;
    public final oh5.g K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(context, null, 0, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.G = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 40);
        this.H = true;
        this.K = oh5.h.a(new g(context));
    }

    private final int getEditOperationMarginBottom() {
        return ((Number) ((oh5.n) this.K).getValue()).intValue();
    }

    public final void B(int i16) {
        h(this.f204859J, "ClipPanel is not attached");
        View view = this.D;
        if (view == null) {
            kotlin.jvm.internal.o.o("volumeButton");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i16 + this.G;
        view.setLayoutParams(layoutParams2);
        I();
        H();
        E();
        K();
        D();
    }

    public final void C(View view, boolean z16) {
        float f16;
        if (z16) {
            r6 r6Var = s6.f205032d;
            f16 = 1.0f;
        } else {
            r6 r6Var2 = s6.f205032d;
            f16 = 0.3f;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel", "setEditItemEnabled", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel", "setEditItemEnabled", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D() {
        /*
            r3 = this;
            pq0.a0 r0 = r3.I
            if (r0 != 0) goto L5
            return
        L5:
            pq0.r r0 = r0.n()
            boolean r1 = r0 instanceof pq0.f
            if (r1 == 0) goto L10
            pq0.f r0 = (pq0.f) r0
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L14
            return
        L14:
            bg.m r1 = r0.f329849c
            int r1 = r1.ordinal()
            r2 = 2
            if (r1 == r2) goto L21
            r2 = 3
            if (r1 == r2) goto L21
            goto L30
        L21:
            com.tencent.maas.moviecomposing.segments.ElementSegment r0 = r0.f329810f
            boolean r1 = r0.k0()
            if (r1 != 0) goto L32
            boolean r0 = r0.j0()
            if (r0 == 0) goto L30
            goto L32
        L30:
            r0 = 0
            goto L33
        L32:
            r0 = 1
        L33:
            androidx.appcompat.widget.LinearLayoutCompat r1 = r3.getStorylineSegmentEditOptContainer$plugin_mj_template_release()
            qo0.a r2 = qo0.a.f338311g
            android.view.View r1 = r1.findViewWithTag(r2)
            java.lang.String r2 = "findViewWithTag(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r3.C(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.j.D():void");
    }

    public final void E() {
        pq0.v vVar;
        List list;
        pq0.a0 a0Var = this.I;
        pq0.r rVarN = a0Var != null ? a0Var.n() : null;
        LinearLayoutCompat musicSegmentEditOptContainer$plugin_mj_template_release = getMusicSegmentEditOptContainer$plugin_mj_template_release();
        qo0.a aVar = qo0.a.f338309e;
        View viewFindViewWithTag = musicSegmentEditOptContainer$plugin_mj_template_release.findViewWithTag(aVar);
        kotlin.jvm.internal.o.f(viewFindViewWithTag, "findViewWithTag(...)");
        C(viewFindViewWithTag, rVarN != null);
        pq0.a0 a0Var2 = this.I;
        int size = (a0Var2 == null || (vVar = a0Var2.f329777g) == null || (list = vVar.f329857e) == null) ? 0 : ((ArrayList) list).size();
        View viewFindViewWithTag2 = getStorylineSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(aVar);
        kotlin.jvm.internal.o.f(viewFindViewWithTag2, "findViewWithTag(...)");
        C(viewFindViewWithTag2, rVarN != null && size > 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F() {
        /*
            r11 = this;
            pq0.a0 r0 = r11.I
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.c0 r2 = iw1.c0.clicfg_finder_mj_publisher_digizoom_enabled
            oy1.e r1 = (oy1.e) r1
            r3 = 1
            int r1 = r1.sa(r2, r3)
            r2 = 0
            if (r1 != r3) goto L1b
            r1 = r3
            goto L1c
        L1b:
            r1 = r2
        L1c:
            if (r1 == 0) goto L52
            bg.m r1 = bg.m.ImageClip
            pq0.v r4 = r0.f329777g
            r4.getClass()
            java.util.List r4 = r4.f329857e
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L35
            r5 = r4
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L35
            goto L52
        L35:
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.util.Iterator r4 = r4.iterator()
        L3b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L52
            java.lang.Object r5 = r4.next()
            pq0.r r5 = (pq0.r) r5
            bg.m r5 = r5.f329849c
            if (r5 != r1) goto L4d
            r5 = r3
            goto L4e
        L4d:
            r5 = r2
        L4e:
            if (r5 == 0) goto L3b
            r1 = r3
            goto L53
        L52:
            r1 = r2
        L53:
            if (r1 == 0) goto Lba
            boolean r0 = r0.B()
            if (r0 == 0) goto L5f
            r0 = 2131234165(0x7f080d75, float:1.8084488E38)
            goto L62
        L5f:
            r0 = 2131234164(0x7f080d74, float:1.8084486E38)
        L62:
            r8 = r0
            androidx.appcompat.widget.LinearLayoutCompat r0 = r11.getStorylineSegmentEditOptContainer$plugin_mj_template_release()
            qo0.a r6 = qo0.a.f338327z
            android.view.View r0 = r0.findViewWithTag(r6)
            if (r0 == 0) goto L70
            r2 = r3
        L70:
            java.lang.String r0 = "<this>"
            if (r2 == 0) goto L91
            androidx.appcompat.widget.LinearLayoutCompat r1 = r11.getStorylineSegmentEditOptContainer$plugin_mj_template_release()
            kotlin.jvm.internal.o.g(r1, r0)
            android.view.View r0 = r1.findViewWithTag(r6)
            if (r0 != 0) goto L82
            goto Lcd
        L82:
            java.lang.String r1 = "icon"
            android.view.View r0 = r0.findViewWithTag(r1)
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = (com.tencent.mm.ui.widget.imageview.WeImageView) r0
            if (r0 != 0) goto L8d
            goto Lcd
        L8d:
            r0.setImageResource(r8)
            goto Lcd
        L91:
            androidx.appcompat.widget.LinearLayoutCompat r1 = r11.getStorylineSegmentEditOptContainer$plugin_mj_template_release()
            mr0.s r4 = mr0.s.f306316a
            r7 = 2131771418(0x7f10401a, float:1.9174167E38)
            r9 = 0
            cp0.k4 r10 = new cp0.k4
            r10.<init>(r11)
            r5 = r11
            android.view.View r2 = r4.a(r5, r6, r7, r8, r9, r10)
            qo0.a r4 = qo0.a.f338308d
            kotlin.jvm.internal.o.g(r1, r0)
            android.view.View r0 = r1.findViewWithTag(r4)
            if (r0 != 0) goto Lb1
            goto Lcd
        Lb1:
            int r0 = r1.indexOfChild(r0)
            int r0 = r0 + r3
            r1.addView(r2, r0)
            goto Lcd
        Lba:
            androidx.appcompat.widget.LinearLayoutCompat r0 = r11.getStorylineSegmentEditOptContainer$plugin_mj_template_release()
            qo0.a r1 = qo0.a.f338327z
            android.view.View r0 = r0.findViewWithTag(r1)
            if (r0 == 0) goto Lcd
            androidx.appcompat.widget.LinearLayoutCompat r1 = r11.getStorylineSegmentEditOptContainer$plugin_mj_template_release()
            r1.removeView(r0)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.j.F():void");
    }

    public final void G() {
        pq0.a0 a0Var = this.I;
        pq0.r rVarN = a0Var != null ? a0Var.n() : null;
        if (rVarN == null) {
            getMusicSegmentEditOptContainer$plugin_mj_template_release().setVisibility(8);
            getStorylineSegmentEditOptContainer$plugin_mj_template_release().setVisibility(8);
            return;
        }
        if (rVarN.f329849c == bg.m.Music) {
            getMusicSegmentEditOptContainer$plugin_mj_template_release().setVisibility(0);
            getStorylineSegmentEditOptContainer$plugin_mj_template_release().setVisibility(8);
        } else {
            getMusicSegmentEditOptContainer$plugin_mj_template_release().setVisibility(8);
            getStorylineSegmentEditOptContainer$plugin_mj_template_release().setVisibility(0);
        }
        I();
        H();
        E();
        K();
        D();
    }

    public final void H() {
        pq0.r rVarN;
        pq0.a0 a0Var = this.I;
        if (a0Var == null || (rVarN = a0Var.n()) == null) {
            return;
        }
        bg.m mVar = bg.m.Music;
        bg.m mVar2 = rVarN.f329849c;
        if (mVar2 == mVar) {
            return;
        }
        int iOrdinal = mVar2.ordinal();
        boolean z16 = iOrdinal == 2 || iOrdinal == 3;
        View viewFindViewWithTag = getStorylineSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338316o);
        kotlin.jvm.internal.o.f(viewFindViewWithTag, "findViewWithTag(...)");
        C(viewFindViewWithTag, z16);
    }

    public final void I() {
        pq0.r rVarN;
        pq0.a0 a0Var = this.I;
        if (a0Var == null || (rVarN = a0Var.n()) == null) {
            return;
        }
        if (rVarN.f329849c == bg.m.Music) {
            return;
        }
        MJTime mJTime = (MJTime) a0Var.f329786p.getValue();
        boolean zK = mJTime != null ? rVarN.k(mJTime) : false;
        View viewFindViewWithTag = getStorylineSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338312h);
        kotlin.jvm.internal.o.f(viewFindViewWithTag, "findViewWithTag(...)");
        C(viewFindViewWithTag, zK);
    }

    public final void J(boolean z16) {
        if (this.f204859J) {
            if (z16) {
                ImageView imageView = this.E;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("volumeIconView");
                    throw null;
                }
                imageView.setImageResource(R.drawable.cng);
                TextView textView = this.F;
                if (textView != null) {
                    textView.setText(R.string.lmv);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("volumeTextView");
                    throw null;
                }
            }
            ImageView imageView2 = this.E;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("volumeIconView");
                throw null;
            }
            imageView2.setImageResource(R.drawable.cm8);
            TextView textView2 = this.F;
            if (textView2 != null) {
                textView2.setText(R.string.lmw);
            } else {
                kotlin.jvm.internal.o.o("volumeTextView");
                throw null;
            }
        }
    }

    public final void K() {
        pq0.r rVarN;
        pq0.a0 a0Var = this.I;
        if (a0Var == null || (rVarN = a0Var.n()) == null) {
            return;
        }
        View viewFindViewWithTag = getStorylineSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338317p);
        kotlin.jvm.internal.o.f(viewFindViewWithTag, "findViewWithTag(...)");
        C(viewFindViewWithTag, rVarN.f329849c == bg.m.MovieClip);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public ao0.g0 b() {
        return new ao0.f0(true);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfp, bodyContainerLayout);
        View viewFindViewById = findViewById(R.id.q4p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.A = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.q8s);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setMusicSegmentEditOptContainer$plugin_mj_template_release((LinearLayoutCompat) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.qaj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        setStorylineSegmentEditOptContainer$plugin_mj_template_release((LinearLayoutCompat) viewFindViewById3);
        WeImageView weImageView = (WeImageView) findViewById(R.id.qbi);
        if (this.H) {
            weImageView.setVisibility(0);
            weImageView.setEnableColorFilter(false);
            weImageView.setOnClickListener(new h(this));
        } else {
            weImageView.setVisibility(8);
        }
        View viewFindViewById4 = findViewById(R.id.q3p);
        View viewFindViewById5 = viewFindViewById4.findViewById(R.id.q3q);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.E = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewFindViewById4.findViewById(R.id.q3r);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.F = (TextView) viewFindViewById6;
        viewFindViewById4.setOnClickListener(new i(this));
        this.D = viewFindViewById4;
        getStorylineSegmentEditOptContainer$plugin_mj_template_release().removeAllViews();
        LinearLayoutCompat storylineSegmentEditOptContainer$plugin_mj_template_release = getStorylineSegmentEditOptContainer$plugin_mj_template_release();
        storylineSegmentEditOptContainer$plugin_mj_template_release.setVisibility(0);
        storylineSegmentEditOptContainer$plugin_mj_template_release.setOrientation(0);
        mr0.s sVar = mr0.s.f306316a;
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338326y, R.string.mtp, R.drawable.cwg, 0, new c4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338308d, R.string.lkz, R.drawable.cms, 0, new d4(this)));
        View view = new View(storylineSegmentEditOptContainer$plugin_mj_template_release.getContext());
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(view.getContext().getResources().getDimensionPixelSize(R.dimen.f36457bh), view.getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs));
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = view.getContext().getResources().getDimensionPixelSize(R.dimen.f36489c8);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = view.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(-1);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.1f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel_StorylineEditKt", "initStorylineEditOptContainer", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel_StorylineEditKt", "initStorylineEditOptContainer", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(view);
        qo0.a aVar = qo0.a.f338309e;
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, aVar, R.string.ll8, R.drawable.cmv, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new e4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338310f, R.string.lla, R.drawable.cmy, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new f4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338311g, R.string.f48312ll0, R.drawable.cmt, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new g4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338312h, R.string.llc, R.drawable.f37838cn0, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new h4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338313i, R.string.ll9, R.drawable.cmw, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new i4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338325x, R.string.mtq, R.drawable.cwh, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new j4(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338314m, R.string.f48313ll1, R.drawable.cmu, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new y3(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338316o, R.string.llb, R.drawable.cmz, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new z3(this)));
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338315n, R.string.ll_, R.drawable.cmx, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new a4(this)));
        qo0.a aVar2 = qo0.a.f338317p;
        storylineSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(storylineSegmentEditOptContainer$plugin_mj_template_release, aVar2, R.string.lld, R.drawable.f37840cn1, storylineSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new b4(this)));
        getMusicSegmentEditOptContainer$plugin_mj_template_release().removeAllViews();
        LinearLayoutCompat musicSegmentEditOptContainer$plugin_mj_template_release = getMusicSegmentEditOptContainer$plugin_mj_template_release();
        musicSegmentEditOptContainer$plugin_mj_template_release.setVisibility(8);
        musicSegmentEditOptContainer$plugin_mj_template_release.setOrientation(0);
        musicSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(musicSegmentEditOptContainer$plugin_mj_template_release, aVar, R.string.ll8, R.drawable.cmv, 0, new w3(this)));
        musicSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(musicSegmentEditOptContainer$plugin_mj_template_release, aVar2, R.string.lld, R.drawable.f37840cn1, musicSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), new x3(this)));
    }

    public final LinearLayoutCompat getMusicSegmentEditOptContainer$plugin_mj_template_release() {
        LinearLayoutCompat linearLayoutCompat = this.C;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        kotlin.jvm.internal.o.o("musicSegmentEditOptContainer");
        throw null;
    }

    public final boolean getShouldShowAssetAddingEntry() {
        return this.H;
    }

    public final LinearLayoutCompat getStorylineSegmentEditOptContainer$plugin_mj_template_release() {
        LinearLayoutCompat linearLayoutCompat = this.B;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        kotlin.jvm.internal.o.o("storylineSegmentEditOptContainer");
        throw null;
    }

    public final pq0.a0 getTimelineViewModel() {
        return this.I;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        this.f204859J = true;
        ViewGroup viewGroup = this.A;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("editOperationRootContainer");
            throw null;
        }
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(this, viewGroup, Integer.valueOf(getEditOperationMarginBottom()));
        G();
    }

    public final void setMusicSegmentEditOptContainer$plugin_mj_template_release(LinearLayoutCompat linearLayoutCompat) {
        kotlin.jvm.internal.o.g(linearLayoutCompat, "<set-?>");
        this.C = linearLayoutCompat;
    }

    public final void setShouldShowAssetAddingEntry(boolean z16) {
        this.H = z16;
    }

    public final void setStorylineSegmentEditOptContainer$plugin_mj_template_release(LinearLayoutCompat linearLayoutCompat) {
        kotlin.jvm.internal.o.g(linearLayoutCompat, "<set-?>");
        this.B = linearLayoutCompat;
    }

    public final void setTimelineViewModel(pq0.a0 a0Var) {
        this.I = a0Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void t() {
        this.f204859J = false;
    }
}
