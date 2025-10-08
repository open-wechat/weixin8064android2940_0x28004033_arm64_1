package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\nB\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B%\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderGridGalleryView;", "Landroid/widget/LinearLayout;", "Lft2/l1;", "Lqt2/f2;", "", "columnNum", "Loh5/f0;", "setColumnNum", "selectLimit", "setMaxSelectLimit", "Lcom/tencent/mm/plugin/finder/view/u9;", "onItemSelectedListener", "setOnItemSelectListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderGridGalleryView extends LinearLayout implements ft2.l1, qt2.f2 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f123327t = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f123328d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f123329e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f123330f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f123331g;

    /* renamed from: h, reason: collision with root package name */
    public GridView f123332h;

    /* renamed from: i, reason: collision with root package name */
    public MMSwitchBtn f123333i;

    /* renamed from: m, reason: collision with root package name */
    public qt2.g2 f123334m;

    /* renamed from: n, reason: collision with root package name */
    public y10.m0 f123335n;

    /* renamed from: o, reason: collision with root package name */
    public o55.r f123336o;

    /* renamed from: p, reason: collision with root package name */
    public int f123337p;

    /* renamed from: q, reason: collision with root package name */
    public int f123338q;

    /* renamed from: r, reason: collision with root package name */
    public long f123339r;

    /* renamed from: s, reason: collision with root package name */
    public int f123340s;

    public FinderGridGalleryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123328d = "Finder.FinderGridGalleryView";
        this.f123329e = new int[]{R.string.cye, R.string.cyg, R.string.cyf};
        this.f123330f = new int[]{1, 2, 3};
        this.f123337p = 4;
        this.f123338q = 1;
        this.f123340s = 9;
        b();
    }

    @Override // qt2.f2
    public void a(int i16, int i17, int i18, int i19) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f123328d, "selected  " + i16 + " items", null);
    }

    public final void b() {
        View viewInflate = View.inflate(getContext(), R.layout.f44921ak5, this);
        View viewFindViewById = viewInflate.findViewById(R.id.jeg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123331g = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f42376jv1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123333i = (MMSwitchBtn) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.jds);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        GridView gridView = (GridView) viewFindViewById3;
        this.f123332h = gridView;
        gridView.setNumColumns(this.f123337p);
        TextView textView = this.f123331g;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mediaTypeTv");
            throw null;
        }
        textView.setText(this.f123329e[0]);
        ((x10.y) ((y10.k0) bv4.n0.c(y10.k0.class))).getClass();
        ft2.w1 w1Var = new ft2.w1();
        this.f123335n = w1Var;
        w1Var.g(this.f123330f[0]);
        y10.m0 m0Var = this.f123335n;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("queryService");
            throw null;
        }
        ((ft2.w1) m0Var).b(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f123339r = jCurrentTimeMillis;
        y10.m0 m0Var2 = this.f123335n;
        if (m0Var2 == null) {
            kotlin.jvm.internal.o.o("queryService");
            throw null;
        }
        ft2.w1 w1Var2 = (ft2.w1) m0Var2;
        w1Var2.e("", w1Var2.f233544g, jCurrentTimeMillis);
        y10.k0 k0Var = (y10.k0) bv4.n0.c(y10.k0.class);
        Context context = getContext();
        ((x10.y) k0Var).getClass();
        qt2.a aVar = new qt2.a(false, context, this);
        this.f123334m = aVar;
        y10.m0 m0Var3 = this.f123335n;
        if (m0Var3 == null) {
            kotlin.jvm.internal.o.o("queryService");
            throw null;
        }
        aVar.f339704m = ((ft2.w1) m0Var3).f233544g;
        aVar.f339698d = this.f123338q;
        MMSwitchBtn mMSwitchBtn = this.f123333i;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("multiSelect");
            throw null;
        }
        mMSwitchBtn.setSwitchListener(new v9(this));
        Context context2 = getContext();
        TextView textView2 = this.f123331g;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("mediaTypeTv");
            throw null;
        }
        o55.r rVar = new o55.r(context2, textView2);
        this.f123336o = rVar;
        rVar.f316747u = new w9(this);
        rVar.f316750x = new x9(this);
        TextView textView3 = this.f123331g;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("mediaTypeTv");
            throw null;
        }
        textView3.setOnClickListener(new y9(this));
        GridView gridView2 = this.f123332h;
        if (gridView2 != null) {
            gridView2.setOnItemClickListener(new z9(this));
        } else {
            kotlin.jvm.internal.o.o("gridView");
            throw null;
        }
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        StringBuilder sb6 = new StringBuilder("ticket ");
        sb6.append(j16);
        sb6.append(" query finished  ");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        sb6.append(" medias");
        com.tencent.mm.sdk.platformtools.m2.j(this.f123328d, sb6.toString(), null);
        if (this.f123339r != j16 || linkedList == null) {
            return;
        }
        post(new aa(this, linkedList));
    }

    public final void setColumnNum(int i16) {
        this.f123337p = i16;
        GridView gridView = this.f123332h;
        if (gridView != null) {
            gridView.setNumColumns(i16);
        } else {
            kotlin.jvm.internal.o.o("gridView");
            throw null;
        }
    }

    public final void setMaxSelectLimit(int i16) {
        this.f123340s = i16;
    }

    public final void setOnItemSelectListener(u9 onItemSelectedListener) {
        kotlin.jvm.internal.o.g(onItemSelectedListener, "onItemSelectedListener");
    }

    public FinderGridGalleryView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f123328d = "Finder.FinderGridGalleryView";
        this.f123329e = new int[]{R.string.cye, R.string.cyg, R.string.cyf};
        this.f123330f = new int[]{1, 2, 3};
        this.f123337p = 4;
        this.f123338q = 1;
        this.f123340s = 9;
        b();
    }
}
