package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.eu;
import com.tencent.mapsdk.internal.qt;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorLevel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class qs extends es implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener, qt.a {

    /* renamed from: k, reason: collision with root package name */
    private static final String f32464k = "VIEW_TAG_HEADER";

    /* renamed from: l, reason: collision with root package name */
    private static final String f32465l = "VIEW_TAG_FOOTER";

    /* renamed from: m, reason: collision with root package name */
    private static final float f32466m = 2.7f;

    /* renamed from: n, reason: collision with root package name */
    private static final float f32467n = 44.0f;

    /* renamed from: o, reason: collision with root package name */
    private static final float f32468o = 13.0f;

    /* renamed from: p, reason: collision with root package name */
    private static final float f32469p = 26.0f;

    /* renamed from: q, reason: collision with root package name */
    private static final float f32470q = 9.5f;

    /* renamed from: r, reason: collision with root package name */
    private static final float f32471r = 37.0f;

    /* renamed from: s, reason: collision with root package name */
    private static final float f32472s = 4.0f;

    /* renamed from: t, reason: collision with root package name */
    private static final float f32473t = 45.0f;

    /* renamed from: u, reason: collision with root package name */
    private static final float f32474u = 15.0f;

    /* renamed from: w, reason: collision with root package name */
    private static final int f32475w = -1;

    /* renamed from: y, reason: collision with root package name */
    private static final int f32477y = -1;
    private a A;
    private final Context B;
    private IndoorBuilding E;
    private String F;
    private boolean H;
    private qo I;

    /* renamed from: J, reason: collision with root package name */
    private qo f32479J;

    /* renamed from: a, reason: collision with root package name */
    public qq f32480a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f32481b;

    /* renamed from: d, reason: collision with root package name */
    public ac f32483d;

    /* renamed from: e, reason: collision with root package name */
    public final tr f32484e;

    /* renamed from: f, reason: collision with root package name */
    public int f32485f;

    /* renamed from: g, reason: collision with root package name */
    public int f32486g;

    /* renamed from: h, reason: collision with root package name */
    private qt f32487h;

    /* renamed from: i, reason: collision with root package name */
    private qp f32488i;

    /* renamed from: x, reason: collision with root package name */
    private static final int f32476x = Color.parseColor("#333333");

    /* renamed from: z, reason: collision with root package name */
    private static final int f32478z = Color.parseColor("#979797");

    /* renamed from: j, reason: collision with root package name */
    private float f32489j = 1.0f;

    /* renamed from: v, reason: collision with root package name */
    private int f32490v = 0;
    private int C = -1;
    private int D = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f32482c = false;
    private boolean G = false;
    private a.C0041a K = null;

    /* renamed from: com.tencent.mapsdk.internal.qs$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qs.this.f32480a.getLayoutParams();
            marginLayoutParams.bottomMargin = qs.this.f32485f;
            qs.this.f32480a.setLayoutParams(marginLayoutParams);
        }
    }

    public class a extends BaseAdapter {

        /* renamed from: b, reason: collision with root package name */
        private Context f32495b;

        /* renamed from: c, reason: collision with root package name */
        private List<IndoorLevel> f32496c;

        /* renamed from: com.tencent.mapsdk.internal.qs$a$a, reason: collision with other inner class name */
        public class C0041a {

            /* renamed from: a, reason: collision with root package name */
            public TextView f32497a;

            /* renamed from: b, reason: collision with root package name */
            public View f32498b;

            public C0041a(TextView textView, View view) {
                this.f32497a = textView;
                this.f32498b = view;
            }
        }

        public a(Context context, List<IndoorLevel> list) {
            this.f32495b = context;
            this.f32496c = list;
        }

        public final void a(List<IndoorLevel> list) {
            this.f32496c = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            List<IndoorLevel> list = this.f32496c;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i16) {
            List<IndoorLevel> list = this.f32496c;
            if (list == null) {
                return null;
            }
            return list.get(i16);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i16) {
            return i16;
        }

        @Override // android.widget.Adapter
        public final View getView(int i16, View view, ViewGroup viewGroup) {
            View view2;
            TextView textView;
            View view3;
            List<IndoorLevel> list = this.f32496c;
            if (list == null || list.size() == 0) {
                return null;
            }
            if (view != null) {
                C0041a c0041a = (C0041a) view.getTag();
                textView = c0041a.f32497a;
                view2 = c0041a.f32498b;
                view3 = view;
            } else {
                FrameLayout frameLayout = new FrameLayout(this.f32495b);
                view2 = new View(this.f32495b);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (qs.this.f32489j * 26.5d), (int) (qs.this.f32489j * 26.5d));
                if (qs.this.f32488i == null) {
                    qs.this.f32488i = new qp();
                    qs.this.f32488i.setBounds(0, 0, layoutParams.width, layoutParams.height);
                }
                view2.setBackground(qs.this.f32488i);
                layoutParams.gravity = 17;
                frameLayout.addView(view2, layoutParams);
                textView = new TextView(this.f32495b);
                textView.setIncludeFontPadding(false);
                textView.setSingleLine();
                textView.setGravity(17);
                textView.setTextSize(2, qs.f32468o);
                int i17 = (int) (qs.this.f32489j * 10.0d);
                textView.setPadding(0, i17, 0, i17);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (int) (qs.this.f32489j * 37.5f));
                layoutParams2.gravity = 17;
                frameLayout.addView(textView, layoutParams2);
                frameLayout.setTag(new C0041a(textView, view2));
                view3 = frameLayout;
            }
            textView.setText(this.f32496c.get(i16).getName());
            if (i16 != qs.this.C) {
                textView.setTextColor(qs.this.H ? qs.f32478z : qs.f32476x);
                view2.setVisibility(4);
            } else {
                boolean unused = qs.this.H;
                textView.setTextColor(-1);
                view2.setVisibility(0);
            }
            return view3;
        }
    }

    public qs(bd bdVar) {
        this.f32481b = false;
        this.f32484e = (tr) bdVar.d();
        this.H = bdVar.o();
        this.B = bdVar.getContext().getApplicationContext();
        this.f32481b = true;
    }

    private boolean j() {
        return this.f32481b;
    }

    private void k() {
        boolean zO = this.f32484e.f33689as.o();
        LogUtil.b(kx.f31644g, "updateIndoorStyle isDark: cur[" + zO + "]|old[" + this.H + "]");
        if (zO != this.H) {
            this.f32480a.setDarkStyle(zO);
            this.I.setDarkStyle(zO);
            this.f32479J.setDarkStyle(zO);
            this.A.notifyDataSetChanged();
            this.H = zO;
        }
    }

    private void l() {
        IndoorBuilding indoorBuilding = this.E;
        if (indoorBuilding == null) {
            return;
        }
        int activeLevelIndex = indoorBuilding.getActiveLevelIndex();
        List<IndoorLevel> levels = this.E.getLevels();
        if (levels == null || activeLevelIndex >= levels.size() || activeLevelIndex == -1 || levels.get(activeLevelIndex) == null) {
            return;
        }
        String str = this.F;
        if (str != null && this.f32482c && str.equals(this.E.getBuidlingId())) {
            this.f32487h.setItemChecked(activeLevelIndex, true);
            this.f32482c = false;
        } else {
            this.f32487h.setSelectionFromTop(activeLevelIndex, ((int) ((this.f32489j * f32471r) + 0.5d)) * 2);
        }
        this.C = activeLevelIndex;
        this.F = this.E.getBuidlingId();
    }

    private void m() {
        qt qtVar = this.f32487h;
        if (qtVar != null) {
            qtVar.getLayoutParams().width = a(this.A);
            this.f32487h.requestLayout();
        }
    }

    private void n() {
        ViewGroup viewGroupAc = this.f32484e.ac();
        if (viewGroupAc == null || this.f32480a == null) {
            return;
        }
        int i16 = (this.f32485f * 2) + ((int) (this.f32489j * 16.700000762939453d));
        if (tf.f33002c.equals("wechat") && viewGroupAc.getMeasuredHeight() > this.f32486g) {
            int measuredHeight = viewGroupAc.getMeasuredHeight() - this.f32486g;
            int i17 = this.f32485f;
            i16 = ((int) (this.f32489j * 16.700000762939453d)) + i17 + (measuredHeight - i17);
        }
        if (this.D >= 4.0f) {
            this.f32490v = (int) (this.f32489j * 148.5d);
            if (viewGroupAc.getMeasuredHeight() > this.f32490v + i16) {
                this.G = false;
                return;
            }
            this.f32490v = (int) (this.f32489j * 111.5d);
            if (viewGroupAc.getMeasuredHeight() > i16 + this.f32490v) {
                this.G = false;
                return;
            }
        } else {
            this.f32490v = (int) (((r2 * f32471r) + 0.5d) * this.f32489j);
            if (viewGroupAc.getMeasuredHeight() > i16 + this.f32490v) {
                this.G = false;
                return;
            }
        }
        this.G = true;
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void a(eu.b bVar) {
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void c() {
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final eu.b d() {
        return null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i16, long j16) {
        M m16 = this.f32484e.e_;
        if (m16 == 0) {
            return;
        }
        a.C0041a c0041a = this.K;
        if (c0041a != null) {
            c0041a.f32497a.setTextColor(-16777216);
            this.K.f32498b.setVisibility(4);
        }
        a.C0041a c0041a2 = (a.C0041a) view.getTag();
        c0041a2.f32497a.setTextColor(-1);
        c0041a2.f32498b.setVisibility(0);
        this.K = c0041a2;
        this.C = i16;
        this.f32482c = true;
        m16.setIndoorFloor(i16);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        qq qqVar = this.f32480a;
        if (qqVar == null) {
            return;
        }
        qo qoVar = (qo) qqVar.findViewWithTag(f32464k);
        qo qoVar2 = (qo) this.f32480a.findViewWithTag(f32465l);
        if (qoVar == null || qoVar2 == null) {
            return;
        }
        if (i17 == i18) {
            qoVar.setActivate(false);
        } else {
            if (i16 == 0) {
                qoVar.setActivate(false);
            } else {
                qoVar.setActivate(true);
            }
            if (i16 + i17 < i18) {
                qoVar2.setActivate(true);
                return;
            }
        }
        qoVar2.setActivate(false);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i16) {
    }

    private void b(Context context) {
        this.f32480a = new qq(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = (int) (this.f32489j * f32474u);
        layoutParams.bottomMargin = this.f32485f;
        this.f32480a.setDarkStyle(this.H);
        this.f32480a.setLayoutParams(layoutParams);
        this.f32480a.setWillNotDraw(false);
        this.f32480a.setOrientation(1);
        this.f32480a.setGravity(1);
        this.f32480a.setVisibility(8);
    }

    public final void e() {
        if (this.f32480a == null) {
            this.A = new a(this.B, new ArrayList());
            a(this.B);
            this.f32485f = (int) (this.f32489j * f32473t);
            a(this.B, this.A);
            tr trVar = this.f32484e;
            if (trVar != null) {
                this.f32483d = trVar.f33615n;
            }
        }
    }

    public final void f() {
        n();
        qq qqVar = this.f32480a;
        if (qqVar == null || this.f32487h == null) {
            return;
        }
        if (!this.f32481b || this.G || this.D <= 0) {
            qqVar.post(new Runnable() { // from class: com.tencent.mapsdk.internal.qs.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (qs.this.f32480a == null || qs.this.f32480a.getVisibility() != 0) {
                        return;
                    }
                    qs.this.f32480a.setVisibility(8);
                }
            });
        } else {
            qqVar.post(new Runnable() { // from class: com.tencent.mapsdk.internal.qs.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (qs.this.f32480a == null || qs.this.f32487h == null) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = qs.this.f32487h.getLayoutParams();
                    if (layoutParams.height != qs.this.f32490v) {
                        layoutParams.height = qs.this.f32490v;
                        qs.this.f32487h.setLayoutParams(layoutParams);
                    }
                    if (qs.this.f32480a.getVisibility() != 0) {
                        qs.this.f32480a.setVisibility(0);
                    }
                }
            });
        }
    }

    @Override // com.tencent.mapsdk.internal.qt.a
    public final void g() {
        m();
        IndoorBuilding indoorBuilding = this.E;
        if (indoorBuilding != null) {
            int activeLevelIndex = indoorBuilding.getActiveLevelIndex();
            List<IndoorLevel> levels = this.E.getLevels();
            if (levels == null || activeLevelIndex >= levels.size() || activeLevelIndex == -1 || levels.get(activeLevelIndex) == null) {
                return;
            }
            String str = this.F;
            if (str != null && this.f32482c && str.equals(this.E.getBuidlingId())) {
                this.f32487h.setItemChecked(activeLevelIndex, true);
                this.f32482c = false;
            } else {
                this.f32487h.setSelectionFromTop(activeLevelIndex, ((int) ((this.f32489j * f32471r) + 0.5d)) * 2);
            }
            this.C = activeLevelIndex;
            this.F = this.E.getBuidlingId();
        }
    }

    private void c(Context context) {
        qo qoVar = new qo(context);
        this.I = qoVar;
        qoVar.setDarkStyle(this.H);
        this.I.setTag(f32464k);
        int i16 = (int) (this.f32489j * 5.900000095367432d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i16, (int) (this.f32489j * 3.200000047683716d));
        layoutParams.setMargins(0, i16, 0, i16);
        this.I.setLayoutParams(layoutParams);
        this.f32480a.addView(this.I);
    }

    private void d(Context context) {
        qo qoVar = new qo(context);
        this.f32479J = qoVar;
        qoVar.setDarkStyle(this.H);
        this.f32479J.setTag(f32465l);
        this.f32479J.setRotation(180.0f);
        int i16 = (int) (this.f32489j * 5.900000095367432d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i16, (int) (this.f32489j * 3.200000047683716d));
        layoutParams.setMargins(0, i16, 0, i16);
        this.f32479J.setLayoutParams(layoutParams);
        this.f32480a.addView(this.f32479J);
    }

    private void a(Context context) {
        this.f32489j = context.getApplicationContext().getResources().getDisplayMetrics().density;
    }

    private void a(boolean z16) {
        ac acVar;
        tr trVar = this.f32484e;
        if (trVar == null) {
            return;
        }
        if (z16) {
            this.f32481b = true;
        } else {
            this.f32481b = false;
        }
        boolean z17 = this.f32481b;
        if (trVar != null) {
            if (this.f32480a == null) {
                if (!z17) {
                    return;
                } else {
                    e();
                }
            }
            VectorMap vectorMap = (VectorMap) this.f32484e.e_;
            if (this.f32481b && z17 && (acVar = this.f32483d) != null && acVar.f30216f) {
                a(vectorMap.f33930q.u());
                return;
            }
            a((IndoorBuilding) null);
            if (this.f32480a.getVisibility() != 8) {
                this.f32480a.setVisibility(8);
            }
        }
    }

    private void b(Context context, a aVar) {
        this.f32487h = new qt(context);
        this.f32487h.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f32487h.setChoiceMode(1);
        this.f32487h.setAdapter((ListAdapter) aVar);
        this.f32487h.setOnItemClickListener(this);
        this.f32487h.setVerticalScrollBarEnabled(false);
        this.f32487h.setHorizontalScrollBarEnabled(false);
        this.f32487h.setOverScrollMode(2);
        this.f32487h.setDivider(null);
        this.f32487h.setDividerHeight(0);
        this.f32487h.setOnDataChangedListener(this);
        this.f32480a.addView(this.f32487h);
        this.f32487h.setOnScrollListener(this);
    }

    public final void a(IndoorBuilding indoorBuilding) {
        if (indoorBuilding == null) {
            this.E = indoorBuilding;
            this.D = 0;
            f();
            return;
        }
        if (this.f32480a == null) {
            e();
        }
        IndoorBuilding indoorBuilding2 = this.E;
        if (indoorBuilding2 != null && indoorBuilding2.getBuidlingId().equals(indoorBuilding.getBuidlingId()) && this.E.getActiveLevelIndex() == indoorBuilding.getActiveLevelIndex()) {
            return;
        }
        this.E = indoorBuilding;
        this.D = indoorBuilding.getLevels().size();
        a(indoorBuilding.getLevels());
    }

    @Override // com.tencent.mapsdk.internal.fn
    public final void b(int i16, int i17) {
        if (this.f32480a == null || this.f32487h == null) {
            return;
        }
        f();
    }

    @Override // com.tencent.mapsdk.internal.es
    public final View[] b() {
        return new View[]{this.f32480a};
    }

    private void b(boolean z16) {
        ac acVar;
        if (this.f32484e == null) {
            return;
        }
        if (this.f32480a == null) {
            if (!z16) {
                return;
            } else {
                e();
            }
        }
        VectorMap vectorMap = (VectorMap) this.f32484e.e_;
        if (this.f32481b && z16 && (acVar = this.f32483d) != null && acVar.f30216f) {
            a(vectorMap.f33930q.u());
            return;
        }
        a((IndoorBuilding) null);
        if (this.f32480a.getVisibility() != 8) {
            this.f32480a.setVisibility(8);
        }
    }

    private void a(Context context, a aVar) {
        b(context);
        c(context);
        b(context, aVar);
        d(context);
        a(this.f32484e.ac(), (Bundle) null);
        this.f32480a.setVisibility(8);
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final boolean a(ViewGroup viewGroup, Bundle bundle) {
        qq qqVar = this.f32480a;
        if (qqVar == null || viewGroup == null) {
            return false;
        }
        if (viewGroup.indexOfChild(qqVar) < 0) {
            viewGroup.addView(this.f32480a);
        }
        k();
        m();
        return true;
    }

    private void a(int i16) {
        this.f32485f = i16;
        qq qqVar = this.f32480a;
        if (qqVar != null) {
            qqVar.post(new AnonymousClass1());
        }
        ViewGroup viewGroupAc = this.f32484e.ac();
        if (viewGroupAc != null) {
            this.f32486g = viewGroupAc.getMeasuredHeight();
        }
        M m16 = this.f32484e.e_;
        if (m16 == 0 || ((VectorMap) m16).f33928o.f31961w == null || ((VectorMap) m16).f33928o.f31961w.f33840q == null) {
            return;
        }
        this.f32486g = (((int) ((VectorMap) m16).f33928o.f31961w.f33840q.f30906b) - i16) * 2;
        f();
    }

    private void a(List<IndoorLevel> list) {
        if (this.f32484e.ac() == null) {
            return;
        }
        f();
        a aVar = this.A;
        if (aVar != null) {
            aVar.a(list);
        }
    }

    private int a(Adapter adapter) {
        int i16 = (int) (this.f32489j * 44.5d);
        int count = adapter.getCount();
        View view = null;
        for (int i17 = 0; i17 < count; i17++) {
            view = adapter.getView(i17, view, this.f32487h);
            view.measure(0, 0);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth > i16) {
                i16 = measuredWidth;
            }
        }
        return i16;
    }
}
