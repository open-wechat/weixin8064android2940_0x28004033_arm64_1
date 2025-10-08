package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class e0 {

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayoutManager f155908b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f155909c;

    /* renamed from: a, reason: collision with root package name */
    public final Map f155907a = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public boolean f155910d = true;

    public e0(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            throw new IllegalArgumentException("set LinearLayoutManger to RecyclerView first");
        }
        if (recyclerView.getAdapter() == null || !(recyclerView.getAdapter() instanceof b0)) {
            throw new IllegalArgumentException("set Adapter which implemented ExposureListener to RecyclerView first");
        }
        this.f155909c = (b0) recyclerView.getAdapter();
        this.f155908b = (LinearLayoutManager) recyclerView.getLayoutManager();
        recyclerView.f(new d0(this, recyclerView, (LinearLayoutManager) recyclerView.getLayoutManager()));
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
        if (!this.f155910d) {
            SnsMethodCalculate.markEndTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
            return;
        }
        LinearLayoutManager linearLayoutManager = this.f155908b;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            if (iW == iY && iW == -1) {
                m2.j("RecyclerViewExposureMgr", "no exposuring child", null);
                SnsMethodCalculate.markEndTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                return;
            }
            d(iW, iY);
        }
        SnsMethodCalculate.markEndTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("notifyChildrenDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
        LinearLayoutManager linearLayoutManager = this.f155908b;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            if (iW == iY && iW == -1) {
                m2.j("RecyclerViewExposureMgr", "no exposuring child", null);
                SnsMethodCalculate.markEndTimeMs("notifyChildrenDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                return;
            }
            while (iW <= iY) {
                a0 a0Var = (a0) ((HashMap) this.f155907a).get(Integer.valueOf(iW));
                if (a0Var != null && a0Var.f155895a) {
                    ((tx3.b) this.f155909c).v(iW);
                    a0Var.b();
                }
                iW++;
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyChildrenDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
    }

    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setForeground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
        this.f155910d = z16;
        SnsMethodCalculate.markEndTimeMs("setForeground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
    }

    public final void d(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("startItmesExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
        while (i16 <= i17) {
            Map map = this.f155907a;
            a0 a0Var = (a0) ((HashMap) map).get(Integer.valueOf(i16));
            if (a0Var == null) {
                a0Var = new a0(this, null);
                ((HashMap) map).put(Integer.valueOf(i16), a0Var);
            }
            b0 b0Var = this.f155909c;
            if (((tx3.b) b0Var).F(i16)) {
                if (!a0Var.f155895a) {
                    ((tx3.b) b0Var).w(i16, this);
                    a0Var.a();
                } else if (((tx3.b) b0Var).C(i16)) {
                    ((tx3.b) b0Var).G(i16);
                }
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("startItmesExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateChildrenExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
        if (!this.f155910d) {
            SnsMethodCalculate.markEndTimeMs("updateChildrenExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
            return;
        }
        a();
        LinearLayoutManager linearLayoutManager = this.f155908b;
        int iW = linearLayoutManager.w();
        int iY = linearLayoutManager.y();
        for (Map.Entry entry : ((HashMap) this.f155907a).entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            b0 b0Var = this.f155909c;
            if (iIntValue < iW || ((Integer) entry.getKey()).intValue() > iY) {
                if (((a0) entry.getValue()).f155895a) {
                    ((tx3.b) b0Var).v(((Integer) entry.getKey()).intValue());
                    ((a0) entry.getValue()).b();
                }
            } else if (((a0) entry.getValue()).f155895a) {
                if (((tx3.b) b0Var).F(((Integer) entry.getKey()).intValue())) {
                    if (((tx3.b) b0Var).C(((Integer) entry.getKey()).intValue())) {
                        ((tx3.b) b0Var).G(((Integer) entry.getKey()).intValue());
                    }
                } else {
                    ((tx3.b) b0Var).v(((Integer) entry.getKey()).intValue());
                    ((a0) entry.getValue()).b();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateChildrenExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
    }
}
