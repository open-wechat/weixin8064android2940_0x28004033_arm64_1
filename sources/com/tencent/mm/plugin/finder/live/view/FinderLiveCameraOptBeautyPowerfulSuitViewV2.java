package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0015\u00a2\u0006\u0004\b5\u00106R.\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R*\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010(\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00158\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010/\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitViewV2;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/plugin/finder/live/plugin/i;", "value", "e", "Lcom/tencent/mm/plugin/finder/live/plugin/i;", "getOutSidePlugin", "()Lcom/tencent/mm/plugin/finder/live/plugin/i;", "setOutSidePlugin", "(Lcom/tencent/mm/plugin/finder/live/plugin/i;)V", "outSidePlugin", "Lkotlin/Function1;", "", "Loh5/f0;", "f", "Ldi5/l;", "getOnModeSwitch", "()Ldi5/l;", "setOnModeSwitch", "(Ldi5/l;)V", "onModeSwitch", "", "g", "getOnSuitSwitch", "setOnSuitSwitch", "onSuitSwitch", "Lkotlin/Function0;", "h", "Ldi5/a;", "getOnCloseClick", "()Ldi5/a;", "setOnCloseClick", "(Ldi5/a;)V", "onCloseClick", "m", "I", "getSuit", "()I", "setSuit", "(I)V", "suit", "n", "Z", "getSuitMode", "()Z", "setSuitMode", "(Z)V", "suitMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCameraOptBeautyPowerfulSuitViewV2 extends RelativeLayout {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f109445o = 0;

    /* renamed from: d, reason: collision with root package name */
    public final FinderLiveGoToSkinSettingView f109446d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public com.tencent.mm.plugin.finder.live.plugin.i outSidePlugin;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public di5.l onModeSwitch;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public di5.l onSuitSwitch;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public di5.a onCloseClick;

    /* renamed from: i, reason: collision with root package name */
    public Animator f109451i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int suit;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean suitMode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulSuitViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void a(FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2, int i16) {
        finderLiveCameraOptBeautyPowerfulSuitViewV2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulSuitView", "#switchSuitByUser suitSelect=" + i16, null);
        if (finderLiveCameraOptBeautyPowerfulSuitViewV2.suit != i16) {
            finderLiveCameraOptBeautyPowerfulSuitViewV2.setSuit(i16);
            di5.l lVar = finderLiveCameraOptBeautyPowerfulSuitViewV2.onSuitSwitch;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(finderLiveCameraOptBeautyPowerfulSuitViewV2.suit));
            }
        }
    }

    public final void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulSuitView", "#switchModeByUser mode=" + z16, null);
        setSuitMode(z16);
        di5.l lVar = this.onModeSwitch;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.suitMode));
        }
    }

    public final di5.a getOnCloseClick() {
        return this.onCloseClick;
    }

    public final di5.l getOnModeSwitch() {
        return this.onModeSwitch;
    }

    public final di5.l getOnSuitSwitch() {
        return this.onSuitSwitch;
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i getOutSidePlugin() {
        return this.outSidePlugin;
    }

    public final int getSuit() {
        return this.suit;
    }

    public final boolean getSuitMode() {
        return this.suitMode;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f109451i;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void setOnCloseClick(di5.a aVar) {
        this.onCloseClick = aVar;
    }

    public final void setOnModeSwitch(di5.l lVar) {
        this.onModeSwitch = lVar;
    }

    public final void setOnSuitSwitch(di5.l lVar) {
        this.onSuitSwitch = lVar;
    }

    public final void setOutSidePlugin(com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        FinderLiveGoToSkinSettingView finderLiveGoToSkinSettingView;
        androidx.lifecycle.j0 j0VarL4;
        this.outSidePlugin = iVar;
        if (iVar != null) {
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if (!((v0Var == null || (j0VarL4 = v0Var.L4()) == null) ? false : kotlin.jvm.internal.o.b(j0VarL4.getValue(), Boolean.TRUE)) || (finderLiveGoToSkinSettingView = this.f109446d) == null) {
                return;
            }
            finderLiveGoToSkinSettingView.a(iVar, new r4(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSuit(int r22) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulSuitViewV2.setSuit(int):void");
    }

    public final void setSuitMode(boolean z16) {
        StringBuilder sb6 = new StringBuilder("#mode set value=");
        sb6.append(z16);
        sb6.append(" field=");
        sb6.append(this.suitMode);
        sb6.append(" isAnimatorRunning=");
        Animator animator = this.f109451i;
        sb6.append(animator != null ? Boolean.valueOf(animator.isRunning()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulSuitView", sb6.toString(), null);
        if (z16 != this.suitMode) {
            Animator animator2 = this.f109451i;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
            this.suitMode = z16;
            float f16 = z16 ? 0.0f : 1.0f;
            float f17 = z16 ? 1.0f : 0.0f;
            Animator animator3 = this.f109451i;
            if (animator3 != null) {
                animator3.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
            valueAnimatorOfFloat.addUpdateListener(new s4(this));
            valueAnimatorOfFloat.addListener(new t4(this));
            valueAnimatorOfFloat.setDuration(360L);
            valueAnimatorOfFloat.start();
            this.f109451i = valueAnimatorOfFloat;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulSuitViewV2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        int i17 = xb5.f.f422275a;
        this.suit = -1;
        this.suitMode = true;
        View.inflate(context, R.layout.aoh, this);
        FinderLiveGoToSkinSettingView finderLiveGoToSkinSettingView = (FinderLiveGoToSkinSettingView) findViewById(R.id.p1i);
        if (finderLiveGoToSkinSettingView != null) {
            s65.a1.h(finderLiveGoToSkinSettingView, new h4(this));
        } else {
            finderLiveGoToSkinSettingView = null;
        }
        this.f109446d = finderLiveGoToSkinSettingView;
        View viewFindViewById = findViewById(R.id.epu);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new j4(this));
        }
        View viewFindViewById2 = findViewById(R.id.ert);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new k4(this));
        }
        View viewFindViewById3 = findViewById(R.id.erv);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new l4(this));
        }
        View viewFindViewById4 = findViewById(R.id.erx);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new m4(this));
        }
        View viewFindViewById5 = findViewById(R.id.f41140es0);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new n4(this));
        }
        View viewFindViewById6 = findViewById(R.id.f41141es1);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new o4(this));
        }
        View viewFindViewById7 = findViewById(R.id.f41142es2);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(new p4(this));
        }
        View viewFindViewById8 = findViewById(R.id.f41143es3);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new q4(this));
        }
        setOnTouchListener(new i4(findViewById(R.id.erz), this));
    }
}
