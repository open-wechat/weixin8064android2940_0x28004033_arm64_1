package com.tencent.mm.plugin.vlog.ui.plugin.timeedit;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import di5.l;
import di5.p;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jk3.j;
import kj3.c;
import kj3.e;
import kj3.x;
import kotlin.Metadata;
import mj3.d;
import oh5.g;
import oh5.h;
import tb4.a0;
import xh3.n;
import yb4.b0;
import yb4.c0;
import yb4.d0;
import yb4.f0;
import yb4.g0;
import yb4.m;
import yb4.o;
import yb4.q;
import yb4.r;
import yb4.s;
import yb4.t;
import yb4.v;
import yb4.z;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\\\u001a\u00020[\u0012\b\u0010^\u001a\u0004\u0018\u00010]\u0012\u0006\u0010`\u001a\u00020_\u00a2\u0006\u0004\ba\u0010bB\u001b\b\u0016\u0012\u0006\u0010\\\u001a\u00020[\u0012\b\u0010^\u001a\u0004\u0018\u00010]\u00a2\u0006\u0004\ba\u0010cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\nJ\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011R#\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010 \u001a\n \u0016*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR#\u0010%\u001a\n \u0016*\u0004\u0018\u00010!0!8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$R#\u0010(\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010,R0\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0013\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R2\u0010:\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000106\u0012\u0004\u0012\u00020\u0013\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00100\u001a\u0004\b8\u00102\"\u0004\b9\u00104R2\u0010>\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0013\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u00100\u001a\u0004\b<\u00102\"\u0004\b=\u00104R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER0\u0010K\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u0013\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bH\u00100\u001a\u0004\bI\u00102\"\u0004\bJ\u00104R2\u0010O\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0013\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bL\u00100\u001a\u0004\bM\u00102\"\u0004\bN\u00104R0\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0013\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bP\u00100\u001a\u0004\bQ\u00102\"\u0004\bR\u00104R\"\u0010Z\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y\u00a8\u0006d"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditorItemContainer;", "Lcom/tencent/mm/ui/widget/InsectRelativeLayout;", "Ltb4/a0;", "", "getDialogTitle", "getDialogMenu", "Ljava/util/ArrayList;", "Lkj3/a;", "Lkotlin/collections/ArrayList;", "getEditorDataList", "", "Lkj3/n;", "getAllItemViews", "getAllEditorData", "Loh5/o;", "", "getAllTTSData", "", "enable", "Loh5/f0;", "setEnableTouch", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "q", "Loh5/g;", "getItemLayout", "()Landroid/view/ViewGroup;", "itemLayout", "Landroid/widget/TextView;", "r", "getDeleteView", "()Landroid/widget/TextView;", "deleteView", "Landroid/widget/ImageView;", "s", "getDeleteViewIcon", "()Landroid/widget/ImageView;", "deleteViewIcon", "t", "getDeleteViewGroup", "deleteViewGroup", "Lyb4/m;", "u", "getTimeEditIcon", "()Lyb4/m;", "timeEditIcon", "Lkotlin/Function1;", "x", "Ldi5/l;", "getDeleteStateListener", "()Ldi5/l;", "setDeleteStateListener", "(Ldi5/l;)V", "deleteStateListener", "Landroid/view/View;", "y", "getItemChangeListener", "setItemChangeListener", "itemChangeListener", "z", "getTimeEditClickListener", "setTimeEditClickListener", "timeEditClickListener", "Landroid/view/View$OnClickListener;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View$OnClickListener;", "getClickListener", "()Landroid/view/View$OnClickListener;", "setClickListener", "(Landroid/view/View$OnClickListener;)V", "clickListener", "Lhj3/h;", "B", "getShowCaptionDialogListener", "setShowCaptionDialogListener", "showCaptionDialogListener", "C", "getReadTextListener", "setReadTextListener", "readTextListener", "D", "getTimeEditMenuChangeListener", "setTimeEditMenuChangeListener", "timeEditMenuChangeListener", ExifInterface.LONGITUDE_EAST, "J", "getSegmentOffset", "()J", "setSegmentOffset", "(J)V", "segmentOffset", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TimeEditorItemContainer extends InsectRelativeLayout implements a0 {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f165895J = 0;

    /* renamed from: A, reason: from kotlin metadata */
    public View.OnClickListener clickListener;

    /* renamed from: B, reason: from kotlin metadata */
    public l showCaptionDialogListener;

    /* renamed from: C, reason: from kotlin metadata */
    public l readTextListener;

    /* renamed from: D, reason: from kotlin metadata */
    public l timeEditMenuChangeListener;

    /* renamed from: E, reason: from kotlin metadata */
    public long segmentOffset;
    public boolean F;
    public final Runnable G;
    public final p H;
    public final f0 I;

    /* renamed from: m, reason: collision with root package name */
    public final o f165896m;

    /* renamed from: n, reason: collision with root package name */
    public RecordConfigProvider f165897n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f165898o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f165899p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final g itemLayout;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final g deleteView;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final g deleteViewIcon;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public final g deleteViewGroup;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final g timeEditIcon;

    /* renamed from: v, reason: collision with root package name */
    public View f165905v;

    /* renamed from: w, reason: collision with root package name */
    public View f165906w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public l deleteStateListener;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public l itemChangeListener;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public l timeEditClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeEditorItemContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f165896m = new o();
        this.f165899p = new Rect();
        this.itemLayout = h.a(new d0(this));
        this.deleteView = h.a(new yb4.a0(this));
        this.deleteViewIcon = h.a(new c0(this));
        this.deleteViewGroup = h.a(new b0(this));
        this.timeEditIcon = h.a(new g0(context));
        this.F = true;
        this.G = new v(this);
        this.H = new z(context, this);
        this.I = new f0(context, this);
        View.inflate(context, R.layout.cw8, this);
        n nVar = n.f423880a;
        n.f423882c.set(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        addView(getTimeEditIcon(), new RelativeLayout.LayoutParams(-2, -2));
        getTimeEditIcon().setVisibility(4);
        getTimeEditIcon().setEditTimeListener(new yb4.p(this));
        getTimeEditIcon().setDeleteListener(new q(this));
        getTimeEditIcon().setEditContentListener(new r(this));
        getTimeEditIcon().setEditCaptionListener(new s(this));
        getTimeEditIcon().setReadTextListener(new t(this));
    }

    private final TextView getDeleteView() {
        return (TextView) ((oh5.n) this.deleteView).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getDeleteViewGroup() {
        return (ViewGroup) ((oh5.n) this.deleteViewGroup).getValue();
    }

    private final ImageView getDeleteViewIcon() {
        return (ImageView) ((oh5.n) this.deleteViewIcon).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDialogMenu() {
        View view = this.f165906w;
        if (view instanceof kj3.b0) {
            String string = getContext().getString(R.string.btv);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (view instanceof c ? true : view instanceof kj3.l) {
            String strR = a.r(getContext(), R.string.k88);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            return strR;
        }
        if (view instanceof hj3.h) {
            String strR2 = a.r(getContext(), R.string.f49189k85);
            kotlin.jvm.internal.o.f(strR2, "getString(...)");
            return strR2;
        }
        String strR3 = a.r(getContext(), R.string.k88);
        kotlin.jvm.internal.o.f(strR3, "getString(...)");
        return strR3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDialogTitle() {
        View view = this.f165906w;
        if (view instanceof kj3.b0) {
            String strR = a.r(getContext(), R.string.k8k);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            return strR;
        }
        if (view instanceof c ? true : view instanceof kj3.l) {
            String strR2 = a.r(getContext(), R.string.k89);
            kotlin.jvm.internal.o.f(strR2, "getString(...)");
            return strR2;
        }
        if (view instanceof hj3.h) {
            String strR3 = a.r(getContext(), R.string.k86);
            kotlin.jvm.internal.o.f(strR3, "getString(...)");
            return strR3;
        }
        String strR4 = a.r(getContext(), R.string.k89);
        kotlin.jvm.internal.o.f(strR4, "getString(...)");
        return strR4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getItemLayout() {
        return (ViewGroup) ((oh5.n) this.itemLayout).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m getTimeEditIcon() {
        return (m) ((oh5.n) this.timeEditIcon).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j(TimeEditorItemContainer timeEditorItemContainer, View view, boolean z16) {
        timeEditorItemContainer.getClass();
        if (view instanceof jk3.s) {
            jk3.s sVar = (jk3.s) view;
            RectF drawRect = sVar.getDrawRect();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int i16 = n.f423883d.top;
            float f16 = r6.bottom - drawRect.bottom;
            float f17 = i16;
            float f18 = drawRect.top - f17;
            float f19 = 2;
            float fHeight = f17 + (drawRect.height() / f19) + a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv);
            float fHeight2 = r6.bottom - (((drawRect.height() / f19) + a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv)) + timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight());
            if (!(view instanceof hj3.h)) {
                if (view instanceof x ? true : view instanceof kj3.b0) {
                    m timeEditIcon = timeEditorItemContainer.getTimeEditIcon();
                    kj3.a editorData = sVar.getEditorData();
                    boolean z17 = editorData != null ? editorData.f290589e : false;
                    timeEditIcon.f433653m.setVisibility(0);
                    timeEditIcon.f433652i.setVisibility(z17 ? 0 : 8);
                    timeEditIcon.f433654n.setVisibility(8);
                    if (timeEditIcon.f433656p) {
                        timeEditIcon.f433655o.setVisibility(z17 ? 0 : 8);
                    }
                    if (f16 >= timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight() || f16 >= f18) {
                        timeEditorItemContainer.getTimeEditIcon().c();
                        timeEditorItemContainer.getTimeEditIcon().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        m timeEditIcon2 = timeEditorItemContainer.getTimeEditIcon();
                        float fH = drawRect.bottom + a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv);
                        if (fH >= fHeight) {
                            fHeight = fH;
                        }
                        timeEditIcon2.setTranslationY(fHeight);
                    } else {
                        timeEditorItemContainer.getTimeEditIcon().a();
                        timeEditorItemContainer.getTimeEditIcon().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        m timeEditIcon3 = timeEditorItemContainer.getTimeEditIcon();
                        float fH2 = (drawRect.top - a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv)) - timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight();
                        if (fH2 <= fHeight2) {
                            fHeight2 = fH2;
                        }
                        timeEditIcon3.setTranslationY(fHeight2);
                    }
                    timeEditorItemContainer.getTimeEditIcon().setTranslationX(drawRect.centerX() - (timeEditorItemContainer.getTimeEditIcon().getMeasuredWidth() / 2));
                    timeEditorItemContainer.t();
                } else {
                    m timeEditIcon4 = timeEditorItemContainer.getTimeEditIcon();
                    kj3.a editorData2 = sVar.getEditorData();
                    boolean z18 = editorData2 != null ? editorData2.f290589e : false;
                    timeEditIcon4.f433653m.setVisibility(8);
                    timeEditIcon4.f433654n.setVisibility(8);
                    timeEditIcon4.f433652i.setVisibility(z18 ? 0 : 8);
                    timeEditIcon4.f433655o.setVisibility(8);
                    if (f16 >= timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight() || f16 >= f18) {
                        timeEditorItemContainer.getTimeEditIcon().c();
                        timeEditorItemContainer.getTimeEditIcon().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        m timeEditIcon5 = timeEditorItemContainer.getTimeEditIcon();
                        float fH3 = drawRect.bottom + a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv);
                        if (fH3 >= fHeight) {
                            fHeight = fH3;
                        }
                        timeEditIcon5.setTranslationY(fHeight);
                    } else {
                        timeEditorItemContainer.getTimeEditIcon().a();
                        timeEditorItemContainer.getTimeEditIcon().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        m timeEditIcon6 = timeEditorItemContainer.getTimeEditIcon();
                        float fH4 = (drawRect.top - a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv)) - timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight();
                        if (fH4 <= fHeight2) {
                            fHeight2 = fH4;
                        }
                        timeEditIcon6.setTranslationY(fHeight2);
                    }
                    timeEditorItemContainer.getTimeEditIcon().setTranslationX(drawRect.centerX() - (timeEditorItemContainer.getTimeEditIcon().getMeasuredWidth() / 2));
                }
            } else {
                if (!((hj3.h) view).getEnableEdit()) {
                    timeEditorItemContainer.getTimeEditIcon().setVisibility(4);
                    return;
                }
                m timeEditIcon7 = timeEditorItemContainer.getTimeEditIcon();
                timeEditIcon7.f433653m.setVisibility(0);
                timeEditIcon7.f433654n.setVisibility(0);
                timeEditIcon7.f433652i.setVisibility(8);
                timeEditIcon7.f433655o.setVisibility(8);
                if (f18 >= timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight() || f18 >= f16) {
                    timeEditorItemContainer.getTimeEditIcon().a();
                    timeEditorItemContainer.getTimeEditIcon().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    m timeEditIcon8 = timeEditorItemContainer.getTimeEditIcon();
                    float fH5 = (drawRect.top - a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv)) - timeEditorItemContainer.getTimeEditIcon().getMeasuredHeight();
                    if (fH5 <= fHeight2) {
                        fHeight2 = fH5;
                    }
                    timeEditIcon8.setTranslationY(fHeight2);
                } else {
                    timeEditorItemContainer.getTimeEditIcon().c();
                    timeEditorItemContainer.getTimeEditIcon().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    m timeEditIcon9 = timeEditorItemContainer.getTimeEditIcon();
                    float fH6 = drawRect.bottom + a.h(timeEditorItemContainer.getContext(), R.dimen.f36550dv);
                    if (fH6 >= fHeight) {
                        fHeight = fH6;
                    }
                    timeEditIcon9.setTranslationY(fHeight);
                }
                timeEditorItemContainer.getTimeEditIcon().setTranslationX((timeEditorItemContainer.getContext().getResources().getDisplayMetrics().widthPixels / 2.0f) - (timeEditorItemContainer.getTimeEditIcon().getMeasuredWidth() / 2));
            }
            timeEditorItemContainer.getTimeEditIcon().setVisibility(0);
            l lVar = timeEditorItemContainer.timeEditMenuChangeListener;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            if (z16) {
                timeEditorItemContainer.getTimeEditIcon().bringToFront();
            }
            timeEditorItemContainer.getTimeEditIcon().invalidate();
        }
    }

    @Override // com.tencent.mm.ui.widget.InsectRelativeLayout
    public boolean a(int i16) {
        ViewGroup.LayoutParams layoutParams = getDeleteViewGroup().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i16 + a.b(getContext(), 32);
        getDeleteViewGroup().setLayoutParams(marginLayoutParams);
        return true;
    }

    @Override // tb4.a0
    public void c(long j16) {
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
            jk3.s sVar = childAt instanceof jk3.s ? (jk3.s) childAt : null;
            if (sVar != null) {
                if (sVar instanceof hj3.h) {
                    sVar.a(j16);
                } else {
                    sVar.a(this.segmentOffset + j16);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.F) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final List<kj3.a> getAllEditorData() {
        kj3.a editorData;
        ArrayList arrayList = new ArrayList();
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
            if ((childAt instanceof jk3.s) && (editorData = ((jk3.s) childAt).getEditorData()) != null) {
                arrayList.add(editorData);
            }
        }
        return arrayList;
    }

    public final List<kj3.n> getAllItemViews() {
        ArrayList arrayList = new ArrayList();
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getItemLayout().getChildAt(i16);
            if (childAt instanceof kj3.n) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<oh5.o> getAllTTSData() {
        List<kj3.a> allEditorData = getAllEditorData();
        ArrayList<kj3.a> arrayList = new ArrayList();
        for (Object obj : allEditorData) {
            kj3.o oVar = (kj3.a) obj;
            if ((oVar instanceof kj3.p) && ((kj3.p) oVar).a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (kj3.a aVar : arrayList) {
            long jC = aVar.f290587c.c();
            kj3.p pVar = (kj3.p) aVar;
            long jC2 = aVar.f290587c.c() + pVar.b().f305619b;
            d dVar = aVar.f290586b;
            if (dVar != null) {
                jC = dVar.c();
                jC2 = dVar.b();
            }
            arrayList2.add(new oh5.o(pVar.b().f305618a, Long.valueOf(jC), Long.valueOf(jC2)));
        }
        return arrayList2;
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public final l getDeleteStateListener() {
        return this.deleteStateListener;
    }

    public final ArrayList<kj3.a> getEditorDataList() {
        kj3.a aVarF;
        ArrayList<kj3.a> arrayList = new ArrayList<>();
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
            if ((childAt instanceof kj3.n) && (aVarF = ((kj3.n) childAt).f()) != null) {
                arrayList.add(aVarF);
            }
        }
        return arrayList;
    }

    public final l getItemChangeListener() {
        return this.itemChangeListener;
    }

    public final l getReadTextListener() {
        return this.readTextListener;
    }

    public final long getSegmentOffset() {
        return this.segmentOffset;
    }

    public final l getShowCaptionDialogListener() {
        return this.showCaptionDialogListener;
    }

    public final l getTimeEditClickListener() {
        return this.timeEditClickListener;
    }

    public final l getTimeEditMenuChangeListener() {
        return this.timeEditMenuChangeListener;
    }

    @Override // tb4.a0
    public void h(tb4.c0 c0Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [kj3.m, kj3.v] */
    /* JADX WARN: Type inference failed for: r0v23, types: [kj3.x] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kj3.b0, kj3.c] */
    /* JADX WARN: Type inference failed for: r2v4, types: [kj3.l] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(kj3.a r12) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer.k(kj3.a):void");
    }

    public final ArrayList l(String objectId) {
        kj3.n nVar;
        kj3.a aVarF;
        kotlin.jvm.internal.o.g(objectId, "objectId");
        ArrayList arrayList = new ArrayList();
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
            if ((childAt instanceof kj3.n) && (aVarF = (nVar = (kj3.n) childAt).f()) != null && kotlin.jvm.internal.o.b(aVarF.f290588d, objectId)) {
                lj3.a aVarG = kj3.n.g(nVar, null, 1, null);
                kotlin.jvm.internal.o.d(aVarG);
                arrayList.add(aVarG);
            }
        }
        return arrayList;
    }

    public final void m() {
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getItemLayout().getChildAt(i16);
            if (childAt instanceof kj3.l) {
                ((kj3.l) childAt).pause();
            }
        }
    }

    public final void n(e type) {
        kotlin.jvm.internal.o.g(type, "type");
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getItemLayout().getChildAt(i16);
            if (childAt instanceof hj3.h) {
                hj3.h hVar = (hj3.h) childAt;
                hVar.getClass();
                kj3.d dVar = hVar.f262181n;
                if ((dVar != null ? dVar.f290585a : null) == type) {
                    getItemLayout().removeView(getItemLayout().getChildAt(i16));
                    return;
                }
            }
        }
    }

    public final void o(j type) {
        kotlin.jvm.internal.o.g(type, "type");
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
            kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.view.IEditView");
            if (((jk3.s) childAt).getType() == type) {
                getItemLayout().removeViewAt(i16);
                return;
            }
        }
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j("MicroMsg.TimeEditorItemContainer", "onSizeChanged, w:" + i16 + ", h:" + i17, null);
        this.f165899p.set(0, 0, i16, i17);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View view;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getActionMasked() == 0 && (view = this.f165906w) != null) {
            kotlin.jvm.internal.o.d(view);
            p(view, false);
            l lVar = this.timeEditMenuChangeListener;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        }
        return super.onTouchEvent(event);
    }

    public final void p(View view, boolean z16) {
        if (!z16) {
            this.f165906w = null;
            getTimeEditIcon().setVisibility(4);
        } else if (!kotlin.jvm.internal.o.b(view, this.f165906w)) {
            View view2 = this.f165906w;
            if (view2 != null) {
                view2.setActivated(false);
            }
            this.f165906w = view;
            if (view != null) {
                view.bringToFront();
            }
        }
        if (view == null) {
            return;
        }
        view.setActivated(z16);
    }

    public final void q() {
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getItemLayout().getChildAt(i16);
            if ((childAt instanceof kj3.l) && !this.f165898o) {
                ((kj3.l) childAt).resume();
            }
        }
    }

    public final void r() {
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (getItemLayout().getChildAt(i16) instanceof hj3.h) {
                View childAt = getItemLayout().getChildAt(i16);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditorItemContainer", "showCaptionItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditorItemContainer", "showCaptionItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
    }

    public final void reset() {
        getItemLayout().removeAllViews();
        getTimeEditIcon().setVisibility(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(String objectId) {
        kotlin.jvm.internal.o.g(objectId, "objectId");
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (getItemLayout().getChildAt(i16) instanceof jk3.s) {
                KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
                kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.view.IEditView");
                jk3.s sVar = (jk3.s) childAt;
                if (sVar instanceof View) {
                    kj3.a editorData = sVar.getEditorData();
                    if (editorData == null || !kotlin.jvm.internal.o.b(objectId, editorData.f290588d)) {
                        View view = (View) sVar;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(4);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue = ((Integer) arrayList.get(0)).intValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(iIntValue));
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        View view2 = (View) sVar;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(iIntValue2));
                        Collections.reverse(arrayList4);
                        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtObjectId", "(Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    public final void setDeleteStateListener(l lVar) {
        this.deleteStateListener = lVar;
    }

    public final void setEnableTouch(boolean z16) {
        this.F = z16;
    }

    public final void setItemChangeListener(l lVar) {
        this.itemChangeListener = lVar;
    }

    public final void setReadTextListener(l lVar) {
        this.readTextListener = lVar;
    }

    public final void setSegmentOffset(long j16) {
        this.segmentOffset = j16;
    }

    public final void setShowCaptionDialogListener(l lVar) {
        this.showCaptionDialogListener = lVar;
    }

    public final void setTimeEditClickListener(l lVar) {
        this.timeEditClickListener = lVar;
    }

    public final void setTimeEditMenuChangeListener(l lVar) {
        this.timeEditMenuChangeListener = lVar;
    }

    public final void t() {
        KeyEvent.Callback callback = this.f165906w;
        jk3.s sVar = callback instanceof jk3.s ? (jk3.s) callback : null;
        Object editorData = sVar != null ? sVar.getEditorData() : null;
        kj3.p pVar = editorData instanceof kj3.p ? (kj3.p) editorData : null;
        boolean zA = pVar != null ? pVar.a() : false;
        m timeEditIcon = getTimeEditIcon();
        timeEditIcon.getClass();
        int i16 = zA ? 0 : 4;
        View viewFindViewById = timeEditIcon.f433655o.findViewById(R.id.bs7);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditMenuView", "doSetMenuChecked", "(Landroid/view/ViewGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditMenuView", "doSetMenuChecked", "(Landroid/view/ViewGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void u(kj3.a info) {
        kotlin.jvm.internal.o.g(info, "info");
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
            kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.view.IEditView");
            if (kotlin.jvm.internal.o.b(((jk3.s) childAt).getEditorData(), info)) {
                View childAt2 = getItemLayout().getChildAt(i16);
                kotlin.jvm.internal.o.f(childAt2, "getChildAt(...)");
                this.f165896m.getClass();
                if (yb4.n.f433659a[info.f290585a.ordinal()] == 2) {
                    kj3.b0 b0Var = (kj3.b0) childAt2;
                    b0Var.setText((kj3.a0) info);
                    b0Var.setEnableNotify(true);
                    b0Var.setVisibility(0);
                    return;
                }
                return;
            }
        }
    }

    public final void x(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        int childCount = getItemLayout().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (getItemLayout().getChildAt(i16) instanceof jk3.s) {
                KeyEvent.Callback childAt = getItemLayout().getChildAt(i16);
                kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.view.IEditView");
                ((jk3.s) childAt).setValidArea(validRect);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimeEditorItemContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
