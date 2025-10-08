package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.z2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class AppBrandTaskContainer extends AppBrandTaskView implements d1 {

    /* renamed from: w, reason: collision with root package name */
    public static final int f86630w = w.f86798e;

    /* renamed from: e, reason: collision with root package name */
    public AppBrandRecentTaskView f86631e;

    /* renamed from: f, reason: collision with root package name */
    public AppBrandCommonUsedTaskView f86632f;

    /* renamed from: g, reason: collision with root package name */
    public AppBrandCloseTaskView f86633g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f86634h;

    /* renamed from: i, reason: collision with root package name */
    public e1 f86635i;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f86636m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f86637n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f86638o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f86639p;

    /* renamed from: q, reason: collision with root package name */
    public q3 f86640q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentLinkedQueue f86641r;

    /* renamed from: s, reason: collision with root package name */
    public String f86642s;

    /* renamed from: t, reason: collision with root package name */
    public String f86643t;

    /* renamed from: u, reason: collision with root package name */
    public String f86644u;

    /* renamed from: v, reason: collision with root package name */
    public long f86645v;

    /* loaded from: classes4.dex */
    public static final class a implements com.tencent.mm.ipcinvoker.k0 {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.k0
        public Object invoke(Object obj) {
            Bundle bundle = (Bundle) obj;
            m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "invoke", null);
            int i16 = bundle.getInt("count");
            int i17 = bundle.getInt("versionType", Integer.MAX_VALUE);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeTypedList(((z2) h9.Ma(z2.class)).G0(i16, 0, i17));
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandTask.AppBrandTaskContainer", e16, "QueryRecentTask", new Object[0]);
                parcelObtain.setDataPosition(0);
                parcelObtain.writeTypedList(null);
            }
            return parcelObtain;
        }
    }

    public AppBrandTaskContainer(Context context) {
        super(context);
        this.f86636m = new Rect();
        this.f86637n = new Rect();
        this.f86638o = new Object();
        this.f86639p = false;
        this.f86640q = null;
        this.f86641r = new ConcurrentLinkedQueue();
        this.f86642s = "";
        this.f86643t = "";
        this.f86644u = "";
        this.f86645v = 0L;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView
    public void a() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        setScaleX(1.0f);
        setScaleY(1.0f);
        setAlpha(1.0f);
        viewPropertyAnimatorAnimate.scaleX(0.8f).scaleY(0.8f).alpha(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(250L).setListener(new t0(this, viewPropertyAnimatorAnimate)).start();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView
    public void b() {
        m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "refresh", null);
        if (this.f86640q == null) {
            this.f86640q = new q3("UpdateAppBrandTaskDataTask");
        }
        synchronized (this.f86638o) {
            if (this.f86639p) {
                m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "refresh is running and delay", null);
                if (this.f86641r.isEmpty()) {
                    m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "refresh add updateTask", null);
                    this.f86641r.add(new v0(this, true));
                }
            } else {
                this.f86639p = true;
                this.f86640q.postToWorker(new v0(this, true));
            }
        }
    }

    public void c() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44199dy4, (ViewGroup) null, false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        addView(viewInflate, layoutParams);
        setBackgroundColor(getResources().getColor(R.color.ahc));
        this.f86631e = (AppBrandRecentTaskView) viewInflate.findViewById(R.id.sd8);
        this.f86632f = (AppBrandCommonUsedTaskView) viewInflate.findViewById(R.id.f39833sd1);
        this.f86633g = (AppBrandCloseTaskView) viewInflate.findViewById(R.id.scz);
        this.f86634h = (LinearLayout) viewInflate.findViewById(R.id.sd_);
        setOnTouchListener(new r0(this));
        this.f86631e.setTaskContainer(this);
        this.f86632f.setTaskContainer(this);
        this.f86633g.setTaskContainer(this);
    }

    public void d(int i16, String str, String str2, String str3) {
        m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "reportAction action:%d, actionNode:%s", Integer.valueOf(i16), str);
        b1.a(this.f86643t, this.f86642s, i16, str, str2, str3);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView
    public int getRecentCount() {
        return this.f86631e.getCount();
    }

    public int getRecentLoadCount() {
        return f86630w;
    }

    public int getRecentShowCount() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_recent_use_new, 0) == 5 ? 8 : 6;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView
    public String getTaskSessionId() {
        return this.f86642s;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView
    public e1 getTaskViewListener() {
        return this.f86635i;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.f86634h.getGlobalVisibleRect(this.f86636m);
        this.f86633g.getGlobalVisibleRect(this.f86637n);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView
    public void setTaskViewListener(e1 e1Var) {
        this.f86635i = e1Var;
        this.f86631e.setTaskViewListener(e1Var);
        this.f86632f.setTaskViewListener(e1Var);
        this.f86633g.setTaskViewListener(e1Var);
    }

    public AppBrandTaskContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86636m = new Rect();
        this.f86637n = new Rect();
        this.f86638o = new Object();
        this.f86639p = false;
        this.f86640q = null;
        this.f86641r = new ConcurrentLinkedQueue();
        this.f86642s = "";
        this.f86643t = "";
        this.f86644u = "";
        this.f86645v = 0L;
        c();
    }

    public AppBrandTaskContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86636m = new Rect();
        this.f86637n = new Rect();
        this.f86638o = new Object();
        this.f86639p = false;
        this.f86640q = null;
        this.f86641r = new ConcurrentLinkedQueue();
        this.f86642s = "";
        this.f86643t = "";
        this.f86644u = "";
        this.f86645v = 0L;
        c();
    }
}
