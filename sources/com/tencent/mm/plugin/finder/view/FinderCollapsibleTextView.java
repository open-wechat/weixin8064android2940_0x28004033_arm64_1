package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001_B\u001b\b\u0016\u0012\u0006\u0010X\u001a\u00020W\u0012\b\u0010Z\u001a\u0004\u0018\u00010Y\u00a2\u0006\u0004\b[\u0010\\B#\b\u0016\u0012\u0006\u0010X\u001a\u00020W\u0012\b\u0010Z\u001a\u0004\u0018\u00010Y\u0012\u0006\u0010]\u001a\u00020\u001e\u00a2\u0006\u0004\b[\u0010^R#\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R#\u0010\r\u001a\n \u0003*\u0004\u0018\u00010\t0\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\"\u0010-\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\u0010\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014R\"\u0010/\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010\u0010\u001a\u0004\b/\u0010\u0012\"\u0004\b0\u0010\u0014R*\u00103\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010\u0010\u001a\u0004\b3\u0010\u0012\"\u0004\b4\u0010\u0014R0\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000206\u0018\u0001058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R.\u0010E\u001a\u0004\u0018\u00010>2\b\u00101\u001a\u0004\u0018\u00010>8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010I\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010 \u001a\u0004\bG\u0010\"\"\u0004\bH\u0010$R$\u0010M\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010B\"\u0004\bL\u0010DR$\u0010P\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bN\u0010\"\"\u0004\bO\u0010$R$\u0010S\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bQ\u0010\"\"\u0004\bR\u0010$R$\u0010V\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00168F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bT\u0010\u001a\"\u0004\bU\u0010\u001c\u00a8\u0006`"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderCollapsibleTextView;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/plugin/finder/view/FadeNeatTextView;", "kotlin.jvm.PlatformType", "d", "Loh5/g;", "getContentTextView", "()Lcom/tencent/mm/plugin/finder/view/FadeNeatTextView;", "contentTextView", "Lcom/tencent/mm/ui/widget/MMNeat7extView;", "e", "getCollapseTextView", "()Lcom/tencent/mm/ui/widget/MMNeat7extView;", "collapseTextView", "", "f", "Z", "getEnableClickCollapse", "()Z", "setEnableClickCollapse", "(Z)V", "enableClickCollapse", "", "g", "F", "getCollapseTextViewRight", "()F", "setCollapseTextViewRight", "(F)V", "collapseTextViewRight", "", "h", "I", "getLocalExpanText", "()I", "setLocalExpanText", "(I)V", "localExpanText", "i", "getExpanText", "setExpanText", "expanText", "m", "getFadeCollapseStyle", "setFadeCollapseStyle", "fadeCollapseStyle", "n", "isTopicExpand", "setTopicExpand", "value", "q", "isCollapse", "setCollapse", "Lkotlin/Function1;", "Loh5/f0;", "t", "Ldi5/l;", "getOnCollapse", "()Ldi5/l;", "setOnCollapse", "(Ldi5/l;)V", "onCollapse", "", "u", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", MimeTypes.BASE_TYPE_TEXT, BaseSwitches.V, "getLimitLine", "setLimitLine", "limitLine", "w", "getRealContent", "setRealContent", "realContent", "getTextColor", "setTextColor", "textColor", "getExpandTextColor", "setExpandTextColor", "expandTextColor", "getTextSize", "setTextSize", "textSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/i3", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCollapsibleTextView extends RelativeLayout {

    /* renamed from: x */
    public static final i3 f123105x = new i3(null);

    /* renamed from: y */
    public static final int f123106y = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.dv);

    /* renamed from: d, reason: from kotlin metadata */
    public final oh5.g contentTextView;

    /* renamed from: e, reason: from kotlin metadata */
    public final oh5.g collapseTextView;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean enableClickCollapse;

    /* renamed from: g, reason: from kotlin metadata */
    public float collapseTextViewRight;

    /* renamed from: h, reason: from kotlin metadata */
    public int localExpanText;

    /* renamed from: i, reason: from kotlin metadata */
    public int expanText;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean fadeCollapseStyle;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isTopicExpand;

    /* renamed from: o */
    public final int f123115o;

    /* renamed from: p */
    public final int f123116p;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isCollapse;

    /* renamed from: r */
    public Rect f123118r;

    /* renamed from: s */
    public float f123119s;

    /* renamed from: t, reason: from kotlin metadata */
    public di5.l onCollapse;

    /* renamed from: u, reason: from kotlin metadata */
    public CharSequence com.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String;

    /* renamed from: v */
    public int limitLine;

    /* renamed from: w, reason: from kotlin metadata */
    public CharSequence realContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCollapsibleTextView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.contentTextView = oh5.h.a(new n3(this));
        this.collapseTextView = oh5.h.a(new m3(this));
        this.enableClickCollapse = true;
        this.localExpanText = R.string.cl4;
        this.expanText = R.string.cl4;
        a20 a20Var = a20.f118939a;
        this.fadeCollapseStyle = ((Boolean) ((o32.g) ((oh5.n) a20.f118950aa).getValue()).p()).booleanValue();
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.afa, (ViewGroup) this, true);
        if (!this.fadeCollapseStyle) {
            getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
        }
        getContentTextView().setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(getContentTextView(), new com.tencent.mm.pluginsdk.ui.span.w0()));
        e(true, true);
        getCollapseTextView().setOnClickListener(new g3(this));
        this.f123115o = getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
        this.f123116p = getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
        this.isCollapse = true;
        this.f123118r = new Rect();
        this.limitLine = 3;
    }

    public static void a(FinderCollapsibleTextView finderCollapsibleTextView, CharSequence charSequence, View view, di5.l callBack, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            view = null;
        }
        if ((i16 & 4) != 0) {
            callBack = j3.f124419d;
        }
        finderCollapsibleTextView.getClass();
        kotlin.jvm.internal.o.g(callBack, "callBack");
        finderCollapsibleTextView.setText(charSequence);
        if (view != null) {
            view.post(new k3(view, finderCollapsibleTextView, charSequence, callBack));
        }
    }

    public static final void b(FinderCollapsibleTextView finderCollapsibleTextView, float f16, float f17, float f18) {
        if (finderCollapsibleTextView.getContentTextView().f201801e && f17 - f16 <= f18) {
            finderCollapsibleTextView.c("#1");
            return;
        }
        if (f16 + f18 > f17) {
            finderCollapsibleTextView.getContentTextView().j(TextUtils.TruncateAt.END, f18);
        } else if (finderCollapsibleTextView.getContentTextView().getExtraEllipsizeWidth() <= 0.0f) {
            finderCollapsibleTextView.getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
        }
        finderCollapsibleTextView.post(new w3(finderCollapsibleTextView, f18, f17));
    }

    public final void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CollapsibleTextView", "go to defaule logic,source:" + str, null);
        getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
        getContentTextView().setEnableFade(false);
        ViewGroup.LayoutParams layoutParams = getCollapseTextView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.removeRule(11);
        layoutParams2.removeRule(8);
        layoutParams2.addRule(3, R.id.c1_);
        layoutParams2.addRule(5, R.id.c1_);
        layoutParams2.setMarginEnd(0);
        getCollapseTextView().setLayoutParams(layoutParams2);
        MMNeat7extView collapseTextView = getCollapseTextView();
        kotlin.jvm.internal.o.f(collapseTextView, "<get-collapseTextView>(...)");
        collapseTextView.setPadding(0, 0, 0, 0);
        d();
    }

    public final void d() {
        CharSequence charSequence;
        CharSequence charSequence2 = this.com.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String;
        if ((charSequence2 == null || charSequence2.length() == 0) || (charSequence = this.com.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String) == null) {
            return;
        }
        post(new l3(this, charSequence));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            getContentTextView().setTag(R.id.ohu, new int[]{(int) event.getRawX(), (int) event.getRawY()});
        }
        return super.dispatchTouchEvent(event);
    }

    public final void e(boolean z16, boolean z17) {
        if (!z16) {
            getContentTextView().setOnLongClickListener(null);
            getContentTextView().setOnClickListener(null);
            getContentTextView().setBackgroundResource(R.drawable.b84);
            getContentTextView().setClickable(false);
            getContentTextView().setLongClickable(false);
            return;
        }
        if (z17) {
            getContentTextView().setOnLongClickListener(new s3(this));
        } else {
            getContentTextView().setLongClickable(false);
            getContentTextView().setOnLongClickListener(null);
        }
        getContentTextView().setOnClickListener(new t3(this));
        getContentTextView().setBackgroundResource(R.color.a9e);
        getContentTextView().setClickable(true);
        getContentTextView().setLongClickable(true);
    }

    public final void f() throws Exception {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CollapsibleTextView", "on btn ClickFun", null);
        if (this.enableClickCollapse) {
            setCollapse(!this.isCollapse);
        }
        if (!this.isCollapse) {
            ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).getClass();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_TIP_COLLAPSIBLE_INT;
            rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
        }
        g(this.isCollapse);
        di5.l lVar = this.onCollapse;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.isCollapse));
        }
    }

    public final void g(boolean z16) throws Exception {
        if (getCollapseTextView().getVisibility() != 0) {
            getContentTextView().setEnableFade(false);
            getContentTextView().b(this.com.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String);
            if (this.fadeCollapseStyle) {
                return;
            }
            getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
            return;
        }
        if (z16) {
            ViewGroup.LayoutParams layoutParams = getCollapseTextView().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(11);
            layoutParams2.addRule(8, R.id.c1_);
            layoutParams2.removeRule(3);
            layoutParams2.removeRule(5);
            layoutParams2.setMarginEnd((int) this.collapseTextViewRight);
            getCollapseTextView().setLayoutParams(layoutParams2);
            getCollapseTextView().l(0, getContentTextView().getTextSize());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CollapsibleTextView", "isSpecialText:" + getContentTextView().f201801e, null);
            post(new u3(this));
            return;
        }
        getContentTextView().setEnableFade(false);
        if (!this.fadeCollapseStyle) {
            getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = getCollapseTextView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.removeRule(11);
        layoutParams4.removeRule(8);
        layoutParams4.addRule(3, R.id.c1_);
        layoutParams4.addRule(5, R.id.c1_);
        layoutParams4.setMarginEnd(0);
        getCollapseTextView().setLayoutParams(layoutParams4);
        MMNeat7extView collapseTextView = getCollapseTextView();
        kotlin.jvm.internal.o.f(collapseTextView, "<get-collapseTextView>(...)");
        collapseTextView.setPadding(0, 0, 0, 0);
    }

    public final MMNeat7extView getCollapseTextView() {
        return (MMNeat7extView) this.collapseTextView.getValue();
    }

    public final float getCollapseTextViewRight() {
        return this.collapseTextViewRight;
    }

    public final FadeNeatTextView getContentTextView() {
        return (FadeNeatTextView) this.contentTextView.getValue();
    }

    public final boolean getEnableClickCollapse() {
        return this.enableClickCollapse;
    }

    public final int getExpanText() {
        return this.expanText;
    }

    public final int getExpandTextColor() {
        return getCollapseTextView().getCurrentTextColor();
    }

    public final boolean getFadeCollapseStyle() {
        return this.fadeCollapseStyle;
    }

    public final int getLimitLine() {
        return this.limitLine;
    }

    public final int getLocalExpanText() {
        return this.localExpanText;
    }

    public final di5.l getOnCollapse() {
        return this.onCollapse;
    }

    public final CharSequence getRealContent() {
        return this.realContent;
    }

    /* renamed from: getText, reason: from getter */
    public final CharSequence getCom.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String() {
        return this.com.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String;
    }

    public final int getTextColor() {
        return getContentTextView().getCurrentTextColor();
    }

    public final float getTextSize() {
        return getContentTextView().getTextSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h() throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r4.fadeCollapseStyle
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            com.tencent.mm.ui.widget.MMNeat7extView r0 = r4.getCollapseTextView()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L12
        L10:
            r0 = r2
            goto L28
        L12:
            r0 = r1
            goto L28
        L14:
            com.tencent.mm.plugin.finder.view.FadeNeatTextView r0 = r4.getContentTextView()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L24
            rb5.a r0 = r0.getLayout()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L24
            int r3 = r4.limitLine     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L24
            int r3 = r3 - r2
            int r0 = r0.l(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L24
            goto L25
        L24:
            r0 = -1
        L25:
            if (r0 <= 0) goto L12
            goto L10
        L28:
            boolean r3 = r4.isCollapse
            if (r3 == 0) goto L32
            if (r0 == 0) goto L32
            r4.f()
            return r2
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView.h():boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        super.onMeasure(i16, i17);
        rb5.a layout = getContentTextView().getLayout();
        try {
            int i19 = this.limitLine;
            int iD = layout.d();
            if (i19 > iD) {
                i19 = iD;
            }
            i18 = i19 - 1;
        } catch (Exception unused) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        int iG = i18 >= 0 ? layout.g(i18, 10000.0f) : 0;
        int visibility = getCollapseTextView().getVisibility();
        if (layout == null || iG <= 0 || iG >= getContentTextView().a().length()) {
            getCollapseTextView().setVisibility(8);
        } else {
            getCollapseTextView().setVisibility(0);
        }
        if (visibility != getCollapseTextView().getVisibility()) {
            super.onMeasure(i16, i17);
        }
    }

    public final void setCollapse(boolean z16) throws Exception {
        this.isCollapse = z16;
        i3 i3Var = f123105x;
        int i16 = this.f123115o;
        int i17 = this.f123116p;
        if (z16) {
            if (getContentTextView().getMaxLines() != this.limitLine) {
                getContentTextView().setMaxLines(this.limitLine);
            }
            getCollapseTextView().b(getContext().getString(this.expanText));
            this.f123118r = new Rect(i16, i16, i17, i16);
            MMNeat7extView collapseTextView = getCollapseTextView();
            kotlin.jvm.internal.o.f(collapseTextView, "<get-collapseTextView>(...)");
            Rect rect = this.f123118r;
            i3Var.a(collapseTextView, rect.left, rect.top, rect.right, rect.bottom);
            return;
        }
        if (getContentTextView().getMaxLines() != Integer.MAX_VALUE) {
            getContentTextView().setMaxLines(Integer.MAX_VALUE);
        }
        getCollapseTextView().b(getContext().getString(R.string.b9d));
        this.f123118r = new Rect(i17, 0, i17, i16);
        MMNeat7extView collapseTextView2 = getCollapseTextView();
        kotlin.jvm.internal.o.f(collapseTextView2, "<get-collapseTextView>(...)");
        Rect rect2 = this.f123118r;
        i3Var.a(collapseTextView2, rect2.left, rect2.top, rect2.right, rect2.bottom);
    }

    public final void setCollapseTextViewRight(float f16) {
        this.collapseTextViewRight = f16;
    }

    public final void setEnableClickCollapse(boolean z16) {
        this.enableClickCollapse = z16;
    }

    public final void setExpanText(int i16) {
        this.expanText = i16;
    }

    public final void setExpandTextColor(int i16) {
        getCollapseTextView().setTextColor(i16);
    }

    public final void setFadeCollapseStyle(boolean z16) {
        this.fadeCollapseStyle = z16;
    }

    public final void setLimitLine(int i16) {
        this.limitLine = i16;
        if (getContentTextView().getMaxLines() != i16) {
            getContentTextView().setMaxLines(i16);
        }
    }

    public final void setLocalExpanText(int i16) {
        this.localExpanText = i16;
    }

    public final void setOnCollapse(di5.l lVar) {
        this.onCollapse = lVar;
    }

    public final void setRealContent(CharSequence charSequence) {
        this.realContent = charSequence;
    }

    public final void setText(CharSequence charSequence) {
        this.com.tencent.thumbplayer.tmediacodec.util.MimeTypes.BASE_TYPE_TEXT java.lang.String = charSequence;
        getContentTextView().b(charSequence);
        post(new x3(this));
    }

    public final void setTextColor(int i16) {
        getContentTextView().setTextColor(i16);
    }

    public final void setTextSize(float f16) {
        getContentTextView().setTextSize(f16);
    }

    public final void setTopicExpand(boolean z16) {
        this.isTopicExpand = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCollapsibleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.contentTextView = oh5.h.a(new n3(this));
        this.collapseTextView = oh5.h.a(new m3(this));
        this.enableClickCollapse = true;
        this.localExpanText = R.string.cl4;
        this.expanText = R.string.cl4;
        a20 a20Var = a20.f118939a;
        this.fadeCollapseStyle = ((Boolean) ((o32.g) ((oh5.n) a20.f118950aa).getValue()).p()).booleanValue();
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.afa, (ViewGroup) this, true);
        if (!this.fadeCollapseStyle) {
            getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
        }
        getContentTextView().setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(getContentTextView(), new com.tencent.mm.pluginsdk.ui.span.w0()));
        e(true, true);
        getCollapseTextView().setOnClickListener(new g3(this));
        this.f123115o = getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
        this.f123116p = getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
        this.isCollapse = true;
        this.f123118r = new Rect();
        this.limitLine = 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCollapsibleTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.contentTextView = oh5.h.a(new n3(this));
        this.collapseTextView = oh5.h.a(new m3(this));
        this.enableClickCollapse = true;
        this.localExpanText = R.string.cl4;
        this.expanText = R.string.cl4;
        a20 a20Var = a20.f118939a;
        this.fadeCollapseStyle = ((Boolean) ((o32.g) ((oh5.n) a20.f118950aa).getValue()).p()).booleanValue();
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.afa, (ViewGroup) this, true);
        if (!this.fadeCollapseStyle) {
            getContentTextView().j(TextUtils.TruncateAt.END, 0.0f);
        }
        getContentTextView().setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(getContentTextView(), new com.tencent.mm.pluginsdk.ui.span.w0()));
        e(true, true);
        getCollapseTextView().setOnClickListener(new g3(this));
        this.f123115o = getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
        this.f123116p = getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
        this.isCollapse = true;
        this.f123118r = new Rect();
        this.limitLine = 3;
    }
}
