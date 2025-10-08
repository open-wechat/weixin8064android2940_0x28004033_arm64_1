package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.seekbar.BothSidesSeekBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002@AB'\b\u0007\u0012\u0006\u0010:\u001a\u000209\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\u0003\u00a2\u0006\u0004\b>\u0010?J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR6\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010%8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R6\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010%8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R*\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001018\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107\u00a8\u0006B"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsView;", "Landroid/widget/RelativeLayout;", "Lvb5/o;", "", "progress", "Loh5/f0;", "setAndMoveSeekValueText", "setAndMoveDefaultValueIcon", "Lxb5/c;", "value", "f", "Lxb5/c;", "getSelectedEffect", "()Lxb5/c;", "setSelectedEffect", "(Lxb5/c;)V", "selectedEffect", "", "g", "Ljava/util/List;", "getEffectItems", "()Ljava/util/List;", "setEffectItems", "(Ljava/util/List;)V", "effectItems", "Lkotlin/Function1;", "h", "Ldi5/l;", "getOnRequestSeekByKey", "()Ldi5/l;", "setOnRequestSeekByKey", "(Ldi5/l;)V", "onRequestSeekByKey", "i", "getOnRequestDefaultSeekByKey", "setOnRequestDefaultSeekByKey", "onRequestDefaultSeekByKey", "Lkotlin/Function2;", "m", "Ldi5/p;", "getOnSeekChanging", "()Ldi5/p;", "setOnSeekChanging", "(Ldi5/p;)V", "onSeekChanging", "n", "getOnSeekDone", "setOnSeekDone", "onSeekDone", "Lkotlin/Function0;", "o", "Ldi5/a;", "getOnRequestReset", "()Ldi5/a;", "setOnRequestReset", "(Ldi5/a;)V", "onRequestReset", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/live/view/r2", "com/tencent/mm/plugin/finder/live/view/s2", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderLiveCameraOptBeautyPowerfulDetailsView extends RelativeLayout implements vb5.o {

    /* renamed from: d, reason: collision with root package name */
    public final r2 f109411d;

    /* renamed from: e, reason: collision with root package name */
    public Animator f109412e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public xb5.c selectedEffect;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final List effectItems;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public di5.l onRequestSeekByKey;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.l onRequestDefaultSeekByKey;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.p onSeekChanging;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public di5.p onSeekDone;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public di5.a onRequestReset;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulDetailsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setAndMoveDefaultValueIcon(int i16) {
        BothSidesSeekBar bothSidesSeekBar = (BothSidesSeekBar) findViewById(R.id.epq);
        ImageView imageView = (ImageView) findViewById(R.id.epr);
        int width = bothSidesSeekBar.getWidth() - imageView.getWidth();
        float max = (i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#setAndMoveDefaultValueIcon progress:" + i16 + " translationX:" + max, null);
        float f16 = (float) width;
        if (max > f16) {
            max = f16;
        }
        imageView.setTranslationX(max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAndMoveSeekValueText(int i16) {
        BothSidesSeekBar bothSidesSeekBar = (BothSidesSeekBar) findViewById(R.id.epq);
        TextView textView = (TextView) findViewById(R.id.eps);
        int width = bothSidesSeekBar.getWidth() - textView.getWidth();
        float max = (i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#setAndMoveSeekValueText progress:" + i16 + " translationX:" + max, null);
        xb5.c selectedEffect = getSelectedEffect();
        textView.setText(String.valueOf(c(i16, selectedEffect != null ? selectedEffect.f422269c : false, bothSidesSeekBar.getMax())));
        float f16 = width;
        if (max > f16) {
            max = f16;
        }
        textView.setTranslationX(max);
    }

    public void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#hideSelf isAnimator=" + z16, null);
        Animator animator = this.f109412e;
        boolean z17 = false;
        if (animator != null && animator.isRunning()) {
            z17 = true;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#hideSelf visibilityAnimator isRunning", null);
            return;
        }
        if (!z16) {
            setVisibility(8);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new t2(this));
        objectAnimatorOfFloat.start();
        this.f109412e = objectAnimatorOfFloat;
    }

    public final int c(int i16, boolean z16, int i17) {
        Number numberValueOf;
        float f16 = i17;
        float f17 = f16 / 2.0f;
        if (z16) {
            float f18 = i16;
            numberValueOf = f18 < f17 ? Float.valueOf(((f18 / f17) * 100.0f) - 100.0f) : f18 > f17 ? Float.valueOf(((f18 - f17) / f17) * 100.0f) : 0;
        } else {
            numberValueOf = Float.valueOf((i16 / f16) * 100.0f);
        }
        return numberValueOf.intValue();
    }

    public List<xb5.c> getEffectItems() {
        return this.effectItems;
    }

    public di5.l getOnRequestDefaultSeekByKey() {
        return this.onRequestDefaultSeekByKey;
    }

    public di5.a getOnRequestReset() {
        return this.onRequestReset;
    }

    public di5.l getOnRequestSeekByKey() {
        return this.onRequestSeekByKey;
    }

    public di5.p getOnSeekChanging() {
        return this.onSeekChanging;
    }

    public di5.p getOnSeekDone() {
        return this.onSeekDone;
    }

    public xb5.c getSelectedEffect() {
        return this.selectedEffect;
    }

    @Override // vb5.o
    public void setEffectItems(List<xb5.c> value) {
        kotlin.jvm.internal.o.g(value, "value");
        getEffectItems().clear();
        getEffectItems().addAll(value);
        setSelectedEffect((xb5.c) ph5.n0.X(getEffectItems()));
        this.f109411d.notifyDataSetChanged();
    }

    @Override // vb5.o
    public void setOnRequestDefaultSeekByKey(di5.l lVar) {
        this.onRequestDefaultSeekByKey = lVar;
    }

    @Override // vb5.o
    public void setOnRequestReset(di5.a aVar) {
        this.onRequestReset = aVar;
    }

    @Override // vb5.o
    public void setOnRequestSeekByKey(di5.l lVar) {
        this.onRequestSeekByKey = lVar;
    }

    @Override // vb5.o
    public void setOnSeekChanging(di5.p pVar) {
        this.onSeekChanging = pVar;
    }

    @Override // vb5.o
    public void setOnSeekDone(di5.p pVar) {
        this.onSeekDone = pVar;
    }

    public void setSelectedEffect(xb5.c cVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#selectedEffect set " + cVar, null);
        this.selectedEffect = cVar;
        this.f109411d.notifyDataSetChanged();
        xb5.c cVar2 = this.selectedEffect;
        if (cVar2 != null) {
            di5.l onRequestSeekByKey = getOnRequestSeekByKey();
            int i16 = cVar2.f422267a;
            boolean z16 = cVar2.f422269c;
            if (onRequestSeekByKey != null) {
                int iIntValue = ((Number) onRequestSeekByKey.invoke(Integer.valueOf(i16))).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#selectedEffect set onRequestSeekByKey " + iIntValue, null);
                BothSidesSeekBar bothSidesSeekBar = (BothSidesSeekBar) findViewById(R.id.epq);
                if (bothSidesSeekBar != null) {
                    bothSidesSeekBar.setBothSidesMode(z16);
                    float max = bothSidesSeekBar.getMax();
                    float f16 = max / 2.0f;
                    if (z16) {
                        float f17 = f16 / 100.0f;
                        if (iIntValue != 0) {
                            f16 += iIntValue * f17;
                        }
                    } else {
                        f16 = (max / 100.0f) * iIntValue;
                    }
                    bothSidesSeekBar.setProgress((int) f16);
                    setAndMoveSeekValueText(bothSidesSeekBar.getProgress());
                }
            }
            di5.l onRequestDefaultSeekByKey = getOnRequestDefaultSeekByKey();
            if (onRequestDefaultSeekByKey != null) {
                int iIntValue2 = ((Number) onRequestDefaultSeekByKey.invoke(Integer.valueOf(i16))).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#selectedEffect set onRequestDefaultSeekByKey " + iIntValue2, null);
                BothSidesSeekBar bothSidesSeekBar2 = (BothSidesSeekBar) findViewById(R.id.epq);
                if (bothSidesSeekBar2 != null) {
                    float max2 = bothSidesSeekBar2.getMax();
                    float f18 = max2 / 2.0f;
                    if (z16) {
                        float f19 = f18 / 100.0f;
                        if (iIntValue2 != 0) {
                            f18 += iIntValue2 * f19;
                        }
                    } else {
                        f18 = (max2 / 100.0f) * iIntValue2;
                    }
                    setAndMoveDefaultValueIcon((int) f18);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulDetailsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        r2 r2Var = new r2(this);
        this.f109411d = r2Var;
        this.effectItems = new ArrayList();
        View.inflate(context, R.layout.aoc, this);
        b(false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.epp);
        recyclerView.setAdapter(r2Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        ((BothSidesSeekBar) findViewById(R.id.epq)).setOnSeekBarChangeListener(new m2(this));
        findViewById(R.id.epn).setOnClickListener(new p2(context, this));
    }
}
