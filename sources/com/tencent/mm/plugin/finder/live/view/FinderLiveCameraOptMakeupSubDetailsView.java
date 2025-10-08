package com.tencent.mm.plugin.finder.live.view;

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
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0007HIB'\b\u0007\u0012\u0006\u0010B\u001a\u00020A\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C\u0012\b\b\u0002\u0010E\u001a\u00020\u0002\u00a2\u0006\u0004\bF\u0010GJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@GX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R6\u00104\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R6\u00108\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R*\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010\u001b\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR*\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010\u001b\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010\u001f\u00a8\u0006J"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView;", "Landroid/widget/RelativeLayout;", "", "progress", "Loh5/f0;", "setAndMoveSeekValueText", "setAndMoveDefaultValueIcon", "Lcom/tencent/mm/plugin/finder/live/view/c5;", "value", "e", "Lcom/tencent/mm/plugin/finder/live/view/c5;", "getSelectedEffect", "()Lcom/tencent/mm/plugin/finder/live/view/c5;", "setSelectedEffect", "(Lcom/tencent/mm/plugin/finder/live/view/c5;)V", "selectedEffect", "", "f", "Ljava/util/List;", "getSubMakeupItems", "()Ljava/util/List;", "setSubMakeupItems", "(Ljava/util/List;)V", "subMakeupItems", "Lkotlin/Function0;", "", "g", "Ldi5/a;", "getOnRequestCheckIsDefault", "()Ldi5/a;", "setOnRequestCheckIsDefault", "(Ldi5/a;)V", "onRequestCheckIsDefault", "Lkotlin/Function1;", "h", "Ldi5/l;", "getOnRequestSeekByKey", "()Ldi5/l;", "setOnRequestSeekByKey", "(Ldi5/l;)V", "onRequestSeekByKey", "i", "getOnRequestDefaultSeekByKey", "setOnRequestDefaultSeekByKey", "onRequestDefaultSeekByKey", "Lkotlin/Function2;", "m", "Ldi5/p;", "getOnSeekChanging", "()Ldi5/p;", "setOnSeekChanging", "(Ldi5/p;)V", "onSeekChanging", "n", "getOnSeekDone", "setOnSeekDone", "onSeekDone", "o", "getOnRequestReset", "setOnRequestReset", "onRequestReset", "p", "getOnBackClick", "setOnBackClick", "onBackClick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/live/view/e5", "com/tencent/mm/plugin/finder/live/view/f5", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderLiveCameraOptMakeupSubDetailsView extends RelativeLayout {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f109454z = 0;

    /* renamed from: d, reason: collision with root package name */
    public final e5 f109455d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public c5 selectedEffect;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final List subMakeupItems;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public di5.a onRequestCheckIsDefault;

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

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public di5.a onBackClick;

    /* renamed from: q, reason: collision with root package name */
    public final View f109465q;

    /* renamed from: r, reason: collision with root package name */
    public final View f109466r;

    /* renamed from: s, reason: collision with root package name */
    public final BothSidesSeekBar f109467s;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f109468t;

    /* renamed from: u, reason: collision with root package name */
    public final g4.u f109469u;

    /* renamed from: v, reason: collision with root package name */
    public kotlinx.coroutines.q2 f109470v;

    /* renamed from: w, reason: collision with root package name */
    public final ImageView f109471w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f109472x;

    /* renamed from: y, reason: collision with root package name */
    public final int f109473y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptMakeupSubDetailsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setAndMoveDefaultValueIcon(int i16) {
        int width = this.f109467s.getWidth();
        ImageView imageView = this.f109471w;
        int width2 = width - imageView.getWidth();
        float max = ((i16 / r0.getMax()) * ((r0.getMeasuredWidth() - r0.getPaddingStart()) - r0.getPaddingEnd())) + r0.getThumbOffset();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#setAndMoveDefaultValueIcon progress:" + i16 + " translationX:" + max, null);
        float f16 = (float) width2;
        if (max > f16) {
            max = f16;
        }
        imageView.setTranslationX(max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAndMoveSeekValueText(int i16) {
        String strValueOf;
        BothSidesSeekBar bothSidesSeekBar = this.f109467s;
        int iE = e(i16, bothSidesSeekBar.getMax());
        if (iE > 0) {
            strValueOf = "+" + iE;
        } else {
            strValueOf = String.valueOf(iE);
        }
        TextView textView = this.f109472x;
        textView.setText(strValueOf);
        int width = bothSidesSeekBar.getWidth() - textView.getWidth();
        float f16 = 2;
        float max = ((i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd())) - (Math.abs(bothSidesSeekBar.getThumb().getIntrinsicWidth() - textView.getWidth()) / f16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#setAndMoveSeekValueText progress:" + i16 + " translationX:" + max, null);
        float f17 = (float) width;
        if (max > f17) {
            max = f17;
        }
        float intrinsicWidth = (bothSidesSeekBar.getThumb().getIntrinsicWidth() - textView.getWidth()) / f16;
        if (max < intrinsicWidth) {
            max = intrinsicWidth;
        }
        textView.setTranslationX(max);
    }

    public final boolean b(c5 c5Var, Integer num) {
        if (num == null) {
            di5.l lVar = this.onRequestSeekByKey;
            num = lVar != null ? (Integer) lVar.invoke(Integer.valueOf(c5Var.f109823a)) : null;
        }
        di5.l lVar2 = this.onRequestDefaultSeekByKey;
        return num != null && (lVar2 != null ? ((Number) lVar2.invoke(Integer.valueOf(c5Var.f109823a))).intValue() : -1) == num.intValue();
    }

    public final void c() {
        n82.b bVar;
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        kotlinx.coroutines.q2 q2VarD = null;
        if (eVar != null && (bVar = eVar.f363005i) != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            q2VarD = kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.internal.b0.f293133a, null, new g5(this, null), 2, null);
        }
        this.f109470v = q2VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r11 = this;
            android.view.View r8 = r11.f109466r
            di5.a r0 = r11.onRequestCheckIsDefault
            r9 = 0
            if (r0 == 0) goto L15
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L15
            goto L16
        L15:
            r1 = r9
        L16:
            if (r1 == 0) goto L1c
            r0 = 1050253722(0x3e99999a, float:0.3)
            goto L1e
        L1c:
            r0 = 1065353216(0x3f800000, float:1.0)
        L1e:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r10.add(r0)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r1 = r10.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView"
            java.lang.String r3 = "reloadResetTextLayout"
            java.lang.String r4 = "()V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setAlpha"
            java.lang.String r7 = "(F)V"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = r10.get(r9)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r8.setAlpha(r0)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView"
            java.lang.String r2 = "reloadResetTextLayout"
            java.lang.String r3 = "()V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setAlpha"
            java.lang.String r6 = "(F)V"
            r0 = r8
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupSubDetailsView.d():void");
    }

    public final int e(int i16, int i17) {
        return (int) Math.rint((i16 / i17) * 100.0f);
    }

    public final di5.a getOnBackClick() {
        return this.onBackClick;
    }

    public final di5.a getOnRequestCheckIsDefault() {
        return this.onRequestCheckIsDefault;
    }

    public final di5.l getOnRequestDefaultSeekByKey() {
        return this.onRequestDefaultSeekByKey;
    }

    public final di5.a getOnRequestReset() {
        return this.onRequestReset;
    }

    public final di5.l getOnRequestSeekByKey() {
        return this.onRequestSeekByKey;
    }

    public final di5.p getOnSeekChanging() {
        return this.onSeekChanging;
    }

    public final di5.p getOnSeekDone() {
        return this.onSeekDone;
    }

    public final c5 getSelectedEffect() {
        return this.selectedEffect;
    }

    public final List<c5> getSubMakeupItems() {
        return this.subMakeupItems;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kotlinx.coroutines.q2 q2Var = this.f109470v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    public final void setOnBackClick(di5.a aVar) {
        this.onBackClick = aVar;
    }

    public final void setOnRequestCheckIsDefault(di5.a aVar) {
        this.onRequestCheckIsDefault = aVar;
    }

    public final void setOnRequestDefaultSeekByKey(di5.l lVar) {
        this.onRequestDefaultSeekByKey = lVar;
    }

    public final void setOnRequestReset(di5.a aVar) {
        this.onRequestReset = aVar;
    }

    public final void setOnRequestSeekByKey(di5.l lVar) {
        this.onRequestSeekByKey = lVar;
    }

    public final void setOnSeekChanging(di5.p pVar) {
        this.onSeekChanging = pVar;
    }

    public final void setOnSeekDone(di5.p pVar) {
        this.onSeekDone = pVar;
    }

    public final void setSelectedEffect(c5 c5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#selectedEffect set " + c5Var, null);
        this.selectedEffect = c5Var;
        this.f109455d.notifyDataSetChanged();
        this.f109472x.setVisibility(0);
        kotlinx.coroutines.q2 q2Var = this.f109470v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        c();
        c5 c5Var2 = this.selectedEffect;
        if (c5Var2 != null) {
            di5.l lVar = this.onRequestSeekByKey;
            BothSidesSeekBar bothSidesSeekBar = this.f109467s;
            int i16 = c5Var2.f109823a;
            if (lVar != null) {
                int iIntValue = ((Number) lVar.invoke(Integer.valueOf(i16))).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#selectedEffect set onRequestSeekByKey " + iIntValue, null);
                bothSidesSeekBar.setProgress((int) ((((float) bothSidesSeekBar.getMax()) / 100.0f) * ((float) iIntValue)));
                setAndMoveSeekValueText(bothSidesSeekBar.getProgress());
            }
            di5.l lVar2 = this.onRequestDefaultSeekByKey;
            if (lVar2 != null) {
                int iIntValue2 = ((Number) lVar2.invoke(Integer.valueOf(i16))).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#selectedEffect set onRequestDefaultSeekByKey " + iIntValue2, null);
                setAndMoveDefaultValueIcon((int) ((((float) bothSidesSeekBar.getMax()) / 100.0f) * ((float) iIntValue2)));
            }
        }
    }

    public final void setSubMakeupItems(List<c5> value) {
        kotlin.jvm.internal.o.g(value, "value");
        List list = this.subMakeupItems;
        ((ArrayList) list).clear();
        ((ArrayList) list).addAll(value);
        setSelectedEffect((c5) ph5.n0.X(list));
        this.f109455d.notifyDataSetChanged();
        RecyclerView recyclerView = this.f109468t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView", "setSubMakeupItems", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView", "setSubMakeupItems", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptMakeupSubDetailsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        e5 e5Var = new e5(this);
        this.f109455d = e5Var;
        this.subMakeupItems = new ArrayList();
        View viewInflate = View.inflate(context, R.layout.dn9, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109465q = viewInflate;
        this.f109471w = (ImageView) findViewById(R.id.epr);
        this.f109473y = (is4.a.B(context) / 2) - is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36520d1);
        setVisibility(8);
        View viewFindViewById = findViewById(R.id.eps);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109472x = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.epq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        BothSidesSeekBar bothSidesSeekBar = (BothSidesSeekBar) viewFindViewById2;
        this.f109467s = bothSidesSeekBar;
        View viewFindViewById3 = findViewById(R.id.epp);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        this.f109468t = recyclerView;
        recyclerView.setAdapter(e5Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        bothSidesSeekBar.setOnSeekBarChangeListener(new u4(this));
        View viewFindViewById4 = findViewById(R.id.epo);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109466r = viewFindViewById4;
        md2.k4 k4Var = md2.k4.f304092a;
        md2.k4.b3(k4Var, viewFindViewById4, 0, 0, 6, null);
        viewFindViewById4.setOnClickListener(new x4(this, context));
        View viewFindViewById5 = findViewById(R.id.epm);
        viewFindViewById5.setOnClickListener(new y4(this));
        md2.k4.b3(k4Var, viewFindViewById5, 0, 0, 6, null);
        this.f109469u = new g4.u(context, new a5(this));
        viewInflate.setLongClickable(true);
        viewInflate.setOnTouchListener(new b5(this));
    }
}
