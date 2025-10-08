package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.a6;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public abstract class BaseAppBrandRecentView extends AppBrandRecentView implements ht4.o0 {
    public Context W1;
    public h0 X1;
    public List Y1;
    public j1 Z1;

    /* renamed from: a2, reason: collision with root package name */
    public i2 f86649a2;

    /* renamed from: b2, reason: collision with root package name */
    public boolean f86650b2;

    /* renamed from: c2, reason: collision with root package name */
    public final List f86651c2;

    /* renamed from: d2, reason: collision with root package name */
    public l0 f86652d2;

    /* renamed from: e2, reason: collision with root package name */
    public final Object f86653e2;

    /* renamed from: f2, reason: collision with root package name */
    public boolean f86654f2;

    /* renamed from: g2, reason: collision with root package name */
    public q3 f86655g2;

    /* renamed from: h2, reason: collision with root package name */
    public final ConcurrentLinkedQueue f86656h2;

    /* renamed from: i2, reason: collision with root package name */
    public i0 f86657i2;

    /* renamed from: j2, reason: collision with root package name */
    public float f86658j2;

    /* renamed from: k2, reason: collision with root package name */
    public float f86659k2;

    /* renamed from: l2, reason: collision with root package name */
    public boolean f86660l2;

    public BaseAppBrandRecentView(Context context) throws Resources.NotFoundException {
        super(context);
        this.Y1 = new ArrayList();
        this.f86649a2 = null;
        this.f86650b2 = false;
        this.f86651c2 = new ArrayList();
        this.f86653e2 = new Object();
        this.f86654f2 = false;
        this.f86655g2 = null;
        this.f86656h2 = new ConcurrentLinkedQueue();
        this.f86657i2 = new h1(this);
        this.f86660l2 = false;
        h1(context);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f86658j2 = motionEvent.getRawX();
            this.f86659k2 = motionEvent.getRawY();
        } else if (motionEvent.getAction() == 2 && this.f86660l2) {
            return true;
        }
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.f86660l2 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView
    public void f1() {
        if (this.f86655g2 == null) {
            this.f86655g2 = new q3("UpdateAppBrandList_" + this.f86652d2);
        }
        synchronized (this.f86653e2) {
            if (this.f86654f2) {
                m2.j("MicroMsg.BaseAppBrandRecentView", "refresh is running and delay mType: %s", this.f86652d2);
                if (this.f86656h2.size() <= 0) {
                    m2.j("MicroMsg.BaseAppBrandRecentView", "refresh add updateTask", null);
                    this.f86656h2.add(new o1(this, true));
                }
            } else {
                this.f86654f2 = true;
                this.f86655g2.postToWorker(new o1(this, true));
            }
        }
    }

    public final String g1(String str) {
        if (str != null) {
            try {
                if (com.tencent.mm.ui.tools.q3.f(str) <= 11) {
                    return str;
                }
                int iF = 0;
                int i16 = 0;
                for (char c16 : str.toCharArray()) {
                    iF += com.tencent.mm.ui.tools.q3.f(c16 + "");
                    if (iF >= 11) {
                        return str.substring(0, i16) + '\u2026';
                    }
                    i16++;
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView, androidx.recyclerview.widget.RecyclerView
    public androidx.recyclerview.widget.c2 getAdapter() {
        return this.Z1;
    }

    public int getCompletelyCountPerPage() {
        return 4;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView
    public int getCount() {
        return this.Y1.size();
    }

    public int getCurrentPage() {
        i2 i2Var = this.f86649a2;
        if (i2Var != null) {
            return i2Var.f86716m;
        }
        return 0;
    }

    public int getCustomItemCount() {
        return 0;
    }

    public int getDataCount() {
        List list = this.Y1;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public int getItemWidth() {
        return 0;
    }

    public abstract int getLayoutId();

    public abstract int getLoadCount();

    public j0 getOnDataChangedListener() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView
    public h0 getOnItemClickListener() {
        return this.X1;
    }

    public List<x> getPreviewItemList() {
        if (this.Y1 == null) {
            this.Y1 = new ArrayList();
        }
        return this.Y1;
    }

    public abstract int getShowCount();

    public float getShowCountPerPage() {
        return 4.0f;
    }

    public abstract String getType();

    public void h1(Context context) throws Resources.NotFoundException {
        this.W1 = context;
        context.getResources().getDimension(R.dimen.f36444b4);
        i1 i1Var = new i1(this, this.W1);
        i1Var.Q(0);
        setLayoutManager(i1Var);
        setHasFixedSize(true);
        j1 j1Var = new j1(this, null);
        this.Z1 = j1Var;
        setAdapter(j1Var);
        i2 i2Var = new i2(getCustomItemCount());
        this.f86649a2 = i2Var;
        Context context2 = getContext();
        int completelyCountPerPage = getCompletelyCountPerPage();
        i2Var.f86710d = context2;
        i2Var.f86711e = this;
        i2Var.f86717n = completelyCountPerPage;
        U0(i2Var);
        i2Var.f86711e.f(i2Var);
        i2Var.f86721r = (LinearLayoutManager) i2Var.f86711e.getLayoutManager();
        i2Var.f86714h = new f2(i2Var, i2Var.f86711e.getContext());
        i2Var.f86715i = new g2(i2Var, i2Var.f86711e.getContext());
    }

    public void i1(m1 m1Var, x xVar, int i16) {
        LocalUsageInfo localUsageInfo;
        int itemWidth = getItemWidth();
        float showCountPerPage = getShowCountPerPage();
        if (itemWidth <= 0) {
            itemWidth = (int) (getWidth() / showCountPerPage);
        }
        if (itemWidth <= 0) {
            itemWidth = (int) (getResources().getDisplayMetrics().widthPixels / showCountPerPage);
        }
        if (i16 == this.Z1.getItemCount() - 1) {
            double d16 = itemWidth;
            double d17 = showCountPerPage;
            itemWidth = (int) (d16 * (1.0d - (Math.ceil(d17) - d17)));
            m2.j("MicroMsg.BaseAppBrandRecentView", "lastPosition %d set width %d", Integer.valueOf(i16), Integer.valueOf(itemWidth));
        }
        m1Var.f86740g.getLayoutParams().width = itemWidth;
        View view = m1Var.f86740g;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        if (xVar == null || xVar.f86807b != 1 || (localUsageInfo = xVar.f86806a) == null) {
            return;
        }
        boolean zK0 = x8.K0(localUsageInfo.f71960m);
        TextView textView = m1Var.f86739f;
        if (!zK0) {
            textView.setText(g1(localUsageInfo.f71960m));
            textView.setVisibility(0);
        } else if (!x8.K0(localUsageInfo.f71958h)) {
            textView.setText(g1(localUsageInfo.f71958h));
            textView.setVisibility(0);
        } else if (x8.K0(localUsageInfo.f71954d)) {
            m2.s("MicroMsg.BaseAppBrandRecentView", "[onBindCustomViewHolder] nickname is null! username:%s appId:%s", localUsageInfo.f71954d, localUsageInfo.f71955e);
            textView.setText("");
            textView.setVisibility(4);
        } else {
            textView.setText(localUsageInfo.f71954d);
            textView.setVisibility(0);
        }
        m1Var.f86738e.setVisibility(0);
        boolean zK02 = x8.K0(localUsageInfo.f71961n);
        ImageView imageView = m1Var.f86737d;
        if (zK02) {
            imageView.setImageDrawable(wt0.a.h());
        } else {
            wt0.d0.f417016a.b(imageView, localUsageInfo.f71961n, wt0.a.h(), wt0.q0.f417042d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        getMeasuredWidth();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        m2.j("MicroMsg.BaseAppBrandRecentView", "[onNotifyChange] process:%s eventId:%s, mType: %s", ((vg0.c) rg0.j1.p().a()).toString(), Integer.valueOf(u0Var.f264843b), this.f86652d2);
        int i16 = u0Var.f264843b;
        f1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean q0(int i16, int i17) {
        i2 i2Var = this.f86649a2;
        int iB = i2Var.b(i2Var.f86712f + i16);
        BaseAppBrandRecentView baseAppBrandRecentView = i2Var.f86711e;
        if (baseAppBrandRecentView != null && i2Var.f86726w) {
            i2Var.f86715i.f7684a = iB;
            i2Var.f86727x = true;
            baseAppBrandRecentView.getLayoutManager().startSmoothScroll(i2Var.f86715i);
        }
        return super.q0(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView
    public void setDataQuery(i0 i0Var) {
        this.f86657i2 = i0Var;
    }

    public void setEnableDataCache(boolean z16) {
        this.f86650b2 = z16;
    }

    public void setOnDataChangedListener(j0 j0Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView
    public void setOnItemClickListener(h0 h0Var) {
        this.X1 = h0Var;
    }

    public void setOnScrollPageListener(h2 h2Var) {
        i2 i2Var = this.f86649a2;
        if (i2Var != null) {
            i2Var.getClass();
        }
    }

    public void setType(l0 l0Var) {
        this.f86652d2 = l0Var;
        if (l0Var == l0.MY_APP_BRAND) {
            if (bv4.n0.c(y5.class) != null) {
                ((y5) bv4.n0.c(y5.class)).add(this);
            }
        } else {
            if (l0Var != l0.RECENT_APP_BRAND || bv4.n0.c(a6.class) == null) {
                return;
            }
            ((a6) bv4.n0.c(a6.class)).add(this);
        }
    }

    public BaseAppBrandRecentView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.Y1 = new ArrayList();
        this.f86649a2 = null;
        this.f86650b2 = false;
        this.f86651c2 = new ArrayList();
        this.f86653e2 = new Object();
        this.f86654f2 = false;
        this.f86655g2 = null;
        this.f86656h2 = new ConcurrentLinkedQueue();
        this.f86657i2 = new h1(this);
        this.f86660l2 = false;
        h1(context);
    }
}
