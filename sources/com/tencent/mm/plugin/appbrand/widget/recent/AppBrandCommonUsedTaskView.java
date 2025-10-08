package com.tencent.mm.plugin.appbrand.widget.recent;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandCommUseInfo;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.j3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.aj3;
import wq4.d17;
import wq4.db5;
import wq4.e17;
import wq4.l07;
import wq4.v20;
import wq4.w20;

/* loaded from: classes8.dex */
public class AppBrandCommonUsedTaskView extends AppBrandBaseTaskView {

    /* renamed from: u */
    public static final wt0.r f86608u = new wt0.n0();

    /* renamed from: g */
    public final ArrayList f86609g;

    /* renamed from: h */
    public AppBrandTaskRecyclerView f86610h;

    /* renamed from: i */
    public r f86611i;

    /* renamed from: m */
    public FrameLayout f86612m;

    /* renamed from: n */
    public WeImageView f86613n;

    /* renamed from: o */
    public ObjectAnimator f86614o;

    /* renamed from: p */
    public LocalUsageInfo f86615p;

    /* renamed from: q */
    public String f86616q;

    /* renamed from: r */
    public boolean f86617r;

    /* renamed from: s */
    public w20 f86618s;

    /* renamed from: t */
    public final Object f86619t;

    public AppBrandCommonUsedTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86609g = new ArrayList();
        this.f86614o = null;
        this.f86615p = null;
        this.f86616q = "";
        this.f86617r = false;
        this.f86619t = new Object();
        e();
    }

    public static void a(AppBrandCommonUsedTaskView appBrandCommonUsedTaskView, List list, boolean z16) {
        appBrandCommonUsedTaskView.getClass();
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "setData list size:%s, exposeCommonUsed:%b", Integer.valueOf(list.size()), Boolean.valueOf(z16));
        ArrayList arrayList = appBrandCommonUsedTaskView.f86609g;
        arrayList.clear();
        if (list.isEmpty()) {
            appBrandCommonUsedTaskView.setVisibility(8);
        } else {
            arrayList.addAll(list);
            appBrandCommonUsedTaskView.f86610h.setVisibility(0);
            appBrandCommonUsedTaskView.f86611i.notifyDataSetChanged();
            if (z16) {
                appBrandCommonUsedTaskView.c();
            }
        }
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "stopLoading", null);
        appBrandCommonUsedTaskView.f86614o.cancel();
        appBrandCommonUsedTaskView.f86612m.setVisibility(8);
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "setData size:%d", Integer.valueOf(list.size()));
        appBrandCommonUsedTaskView.f86606e.d(2, "" + list.size(), "", Uri.encode(appBrandCommonUsedTaskView.getExtraData()));
    }

    public static void b(final AppBrandCommonUsedTaskView appBrandCommonUsedTaskView, aj3 aj3Var, final boolean z16) {
        v20 v20Var;
        LinkedList linkedList;
        appBrandCommonUsedTaskView.getClass();
        if (!((aj3Var == null || (v20Var = aj3Var.f394832e) == null || (linkedList = v20Var.f412165d) == null || linkedList.isEmpty()) ? false : true)) {
            m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "common_use is empty", null);
            appBrandCommonUsedTaskView.post(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.widget.recent.AppBrandCommonUsedTaskView$$b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f86623d.setVisibility(8);
                }
            });
            return;
        }
        appBrandCommonUsedTaskView.f86618s = aj3Var.f394832e.f412166e;
        final ArrayList arrayList = new ArrayList();
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "common_use list:%d", Integer.valueOf(aj3Var.f394832e.f412165d.size()));
        Iterator it = aj3Var.f394832e.f412165d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            l07 l07Var = (l07) it.next();
            d17 d17Var = l07Var.f403646m;
            String str = "";
            String str2 = d17Var != null ? d17Var.f396972g : "";
            String str3 = d17Var != null ? d17Var.f396973h : "";
            String str4 = d17Var != null ? d17Var.f396974i : "";
            int i17 = d17Var != null ? d17Var.f396969d : 0;
            String str5 = str3;
            LocalUsageInfo localUsageInfo = new LocalUsageInfo(l07Var.f403640d, str2, l07Var.f403642f, 0, str5, str5, str4, false, 0L, 0L, false, "");
            String str6 = d17Var != null ? d17Var.f396971f : "";
            w20 w20Var = appBrandCommonUsedTaskView.f86618s;
            if (w20Var != null) {
                LinkedList linkedList2 = w20Var.f413084d;
                if (!x8.L0(linkedList2)) {
                    Iterator it5 = linkedList2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        db5 db5Var = (db5) it5.next();
                        if (db5Var.f397269d == i17) {
                            str = db5Var.f397270e;
                            break;
                        }
                    }
                }
            }
            localUsageInfo.f71967t = str;
            AppBrandCommUseInfo appBrandCommUseInfo = new AppBrandCommUseInfo();
            appBrandCommUseInfo.f71932f = str6;
            localUsageInfo.f71968u = appBrandCommUseInfo;
            w0 w0Var = new w0(localUsageInfo, 2);
            m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "common used appId:%s, nickName:%s, username:%s, commUseReferLabel:%s", str2, str5, l07Var.f403640d, str);
            i16++;
            if (i16 > 8) {
                break;
            } else {
                arrayList.add(w0Var);
            }
        }
        appBrandCommonUsedTaskView.post(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.widget.recent.AppBrandCommonUsedTaskView$$a
            @Override // java.lang.Runnable
            public final void run() {
                AppBrandCommonUsedTaskView.a(this.f86620d, arrayList, z16);
            }
        });
    }

    private String getExtraData() {
        w20 w20Var = this.f86618s;
        return w20Var != null ? w20Var.f413094q : "";
    }

    public void c() {
        Iterator it = this.f86609g.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            w0 w0Var = (w0) it.next();
            this.f86606e.d(5, w0Var.f86803a.f71954d, "" + i16, Uri.encode(w0Var.f86803a.f71968u.f71932f));
            i16++;
        }
    }

    public void d() {
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "fetchCommonUsedDataFromServer", null);
        synchronized (this.f86619t) {
            if (this.f86617r) {
                m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "is fetching data from server", null);
                return;
            }
            this.f86617r = true;
            e17 e17Var = new e17();
            LocalUsageInfo localUsageInfo = this.f86615p;
            if (localUsageInfo != null) {
                e17Var.f397849e = this.f86616q;
                e17Var.f397848d = localUsageInfo.f71955e;
            }
            j3 j3Var = new j3(103, "", e17Var);
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(j3Var.f66557f, new q(this));
        }
    }

    public void e() {
        LinearLayout linearLayout = (LinearLayout) ad.b(getContext()).inflate(R.layout.dy3, (ViewGroup) null);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        this.f86610h = (AppBrandTaskRecyclerView) linearLayout.findViewById(R.id.sd0);
        this.f86612m = (FrameLayout) linearLayout.findViewById(R.id.im7);
        this.f86613n = (WeImageView) linearLayout.findViewById(R.id.im4);
        f();
        this.f86610h.setLayoutManager(new n(this, getContext(), 4, 1, false));
        r rVar = new r(this);
        this.f86611i = rVar;
        this.f86610h.setAdapter(rVar);
        this.f86610h.f1(getContext(), is4.a.B(getContext()));
        this.f86610h.setLineGap(is4.a.f(getContext(), R.dimen.dv));
    }

    public void f() {
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "startLoading", null);
        this.f86612m.setVisibility(0);
        if (this.f86614o == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f86613n, "rotation", 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(2000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.f86614o = objectAnimatorOfFloat;
        }
        this.f86614o.start();
    }

    public AppBrandCommonUsedTaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86609g = new ArrayList();
        this.f86614o = null;
        this.f86615p = null;
        this.f86616q = "";
        this.f86617r = false;
        this.f86619t = new Object();
        e();
    }
}
