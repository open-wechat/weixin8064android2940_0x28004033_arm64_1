package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class kk extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f124504c;

    /* renamed from: d, reason: collision with root package name */
    public final hk f124505d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f124506e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f124507f;

    /* renamed from: g, reason: collision with root package name */
    public final View f124508g;

    /* renamed from: h, reason: collision with root package name */
    public final View f124509h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f124510i;

    /* renamed from: j, reason: collision with root package name */
    public int f124511j;

    /* renamed from: k, reason: collision with root package name */
    public int f124512k;

    /* renamed from: l, reason: collision with root package name */
    public long f124513l;

    /* renamed from: m, reason: collision with root package name */
    public int f124514m;

    /* renamed from: n, reason: collision with root package name */
    public final di5.a f124515n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f124516o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(Context context, hk hkVar) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f124504c = context;
        this.f124505d = hkVar;
        this.f124512k = is4.a.b(context, 16);
        this.f124513l = 10000L;
        setContentView(LayoutInflater.from(context).inflate(R.layout.b_k, (ViewGroup) null));
        setClippingEnabled(false);
        View viewFindViewById = getContentView().findViewById(R.id.oqc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f124507f = (TextView) viewFindViewById;
        View viewFindViewById2 = getContentView().findViewById(R.id.ovk);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f124508g = viewFindViewById2;
        View viewFindViewById3 = getContentView().findViewById(R.id.jge);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f124509h = viewFindViewById3;
        setOutsideTouchable(true);
        getContentView().setOnClickListener(new gk(this));
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderTipsBubbleWindow$2
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    kk kkVar = this.f123676d;
                    kkVar.dismiss();
                    ((MMActivity) kkVar.f124504c).getLifecycle().c(this);
                }
            });
        }
        this.f124515n = new ik(this);
        this.f124516o = new ArrayList();
    }

    public final void a() {
        View contentView = getContentView();
        if (contentView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderTipsBubbleWindow", "setVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/finder/view/FinderTipsBubbleWindow", "setVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b(View anchor) {
        oh5.l lVar;
        View contentView;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!this.f124510i) {
            getContentView().measure(0, 0);
            this.f124510i = true;
        }
        int measuredWidth = getContentView().getMeasuredWidth();
        int measuredHeight = getContentView().getMeasuredHeight();
        setWidth(measuredWidth);
        setHeight(measuredHeight);
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        Context context = this.f124504c;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(context);
        boolean z16 = this.f124506e;
        View view = this.f124508g;
        int i16 = pgVarA.f196354a;
        if (z16) {
            int i17 = (iArr[1] - measuredHeight) - this.f124511j;
            int width = (iArr[0] + (anchor.getWidth() / 2)) - (measuredWidth / 2);
            int i18 = this.f124514m;
            if (width < i18) {
                width = i18;
            }
            int i19 = i16 - measuredWidth;
            if (width > i19) {
                width = i19;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(((iArr[0] + (anchor.getWidth() / 2)) - width) - (view.getMeasuredWidth() / 2));
            if (layoutParams2.getMarginStart() < 0) {
                layoutParams2.getMarginStart();
                dismiss();
                return;
            }
            lVar = new oh5.l(Integer.valueOf(width), Integer.valueOf(i17));
        } else {
            int i26 = (iArr[1] - measuredHeight) - this.f124511j;
            int i27 = i16 - measuredWidth;
            int i28 = i27 - this.f124512k;
            if (i28 < 0) {
                i28 = 0;
            }
            if (i28 <= i27) {
                i27 = i28;
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            layoutParams4.setMarginStart(((iArr[0] + (anchor.getWidth() / 2)) - i27) - (view.getMeasuredWidth() / 2));
            if (layoutParams4.getMarginStart() < 0) {
                layoutParams4.getMarginStart();
                dismiss();
                return;
            }
            lVar = new oh5.l(Integer.valueOf(i27), Integer.valueOf(i26));
        }
        int iIntValue = ((Number) lVar.f319907d).intValue();
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        setAnimationStyle(R.style.f50134rl);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if ((activity == null || activity.isFinishing()) ? false : true) {
            showAtLocation(anchor, 0, iIntValue, iIntValue2);
        }
        if (this.f124513l > 0 && (contentView = getContentView()) != null) {
            contentView.postDelayed(new jk(this.f124515n), this.f124513l);
        }
        kotlin.jvm.internal.o.f(String.format("popX:%s, popY:%s, sw:%s, sh:%s, pw:%s, ph:%s", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(i16), Integer.valueOf(pgVarA.f196355b), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)}, 6)), "format(...)");
    }

    public final void c(View anchor) {
        oh5.l lVar;
        View contentView;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!this.f124510i) {
            getContentView().measure(0, 0);
            this.f124510i = true;
        }
        int measuredWidth = getContentView().getMeasuredWidth();
        int measuredHeight = getContentView().getMeasuredHeight();
        int height = anchor.getHeight();
        int width = anchor.getWidth();
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(this.f124504c);
        boolean z16 = this.f124506e;
        int i16 = pgVarA.f196354a;
        if (z16) {
            int i17 = iArr[1] - this.f124511j;
            int width2 = (iArr[0] + (anchor.getWidth() / 2)) - (measuredWidth / 2);
            int i18 = this.f124514m;
            if (width2 < i18) {
                width2 = i18;
            }
            int i19 = i16 - measuredWidth;
            if (width2 > i19) {
                width2 = i19;
            }
            lVar = new oh5.l(Integer.valueOf(width2), Integer.valueOf(i17));
        } else {
            lVar = new oh5.l(Integer.valueOf(((i16 - measuredWidth) - this.f124512k) - width), Integer.valueOf(iArr[1] - this.f124511j));
        }
        int iIntValue = ((Number) lVar.f319907d).intValue();
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        setAnimationStyle(R.style.f50134rl);
        showAtLocation(anchor, 0, iIntValue, height + iIntValue2);
        if (this.f124513l > 0 && (contentView = getContentView()) != null) {
            contentView.postDelayed(new jk(this.f124515n), this.f124513l);
        }
        kotlin.jvm.internal.o.f(String.format("popX:%s, popY:%s, sw:%s, sh:%s, pw:%s, ph:%s", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(i16), Integer.valueOf(pgVarA.f196355b), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)}, 6)), "format(...)");
    }

    @Override // tw4.d5, android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        View contentView = getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(new jk(this.f124515n));
        }
        ArrayList arrayList = this.f124516o;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PopupWindow.OnDismissListener) it.next()).onDismiss();
        }
        arrayList.clear();
    }

    @Override // android.widget.PopupWindow
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        if (onDismissListener != null) {
            this.f124516o.add(onDismissListener);
        }
    }

    public /* synthetic */ kk(Context context, hk hkVar, int i16, kotlin.jvm.internal.i iVar) {
        this(context, (i16 & 2) != 0 ? null : hkVar);
    }
}
