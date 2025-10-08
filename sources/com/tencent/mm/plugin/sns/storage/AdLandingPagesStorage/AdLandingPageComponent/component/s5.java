package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.ad.AutoPlayViewPager;
import com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView;
import io.flutter.plugin.editing.SpellCheckPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class s5 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a {

    /* renamed from: s, reason: collision with root package name */
    public AutoPlayViewPager f155750s;

    /* renamed from: t, reason: collision with root package name */
    public r5 f155751t;

    /* renamed from: u, reason: collision with root package name */
    public ViewPagerControlView f155752u;

    /* renamed from: v, reason: collision with root package name */
    public int f155753v;

    /* renamed from: w, reason: collision with root package name */
    public int f155754w;

    /* renamed from: x, reason: collision with root package name */
    public nx3.r0 f155755x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f155756y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f155757z;

    static {
        new WeakHashMap();
    }

    public s5(Context context, nx3.r0 r0Var, ViewGroup viewGroup) {
        super(context, r0Var, viewGroup);
        this.f155753v = 1;
        this.f155754w = 0;
        this.f155756y = false;
        this.f155757z = true;
        this.f155752u = new ViewPagerControlView(context, null);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        if (super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void C(Map map) {
        SnsMethodCalculate.markStartTimeMs("setOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        super.C(map);
        try {
            if (map.containsKey(SpellCheckPlugin.START_INDEX_KEY)) {
                this.f155753v = ((Integer) map.get(SpellCheckPlugin.START_INDEX_KEY)).intValue() + 1;
            }
            AutoPlayViewPager autoPlayViewPager = this.f155750s;
            if (autoPlayViewPager != null) {
                autoPlayViewPager.setCurrentItem(this.f155753v, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageGroupListComponent", "when setOriginState, but viewPager is null", null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageGroupListComponent", e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        super.G();
        AutoPlayViewPager autoPlayViewPager = this.f155750s;
        if (autoPlayViewPager != null) {
            autoPlayViewPager.startAutoPlay();
        }
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        this.f155751t.d(this.f155754w);
        this.f155751t.c(this.f155754w);
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        this.f155751t.c(-1);
        super.K();
        AutoPlayViewPager autoPlayViewPager = this.f155750s;
        if (autoPlayViewPager != null) {
            autoPlayViewPager.pauseAutoPlay();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a
    public List L() {
        SnsMethodCalculate.markStartTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        ArrayList arrayList = new ArrayList();
        r5 r5Var = (r5) this.f155750s.getAdapter();
        r5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getAllComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = r5Var.f155726p.values().iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((q5) it.next()).f155692a);
        }
        SnsMethodCalculate.markEndTimeMs("getAllComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        arrayList.addAll(arrayList2);
        SnsMethodCalculate.markEndTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a
    public void N() {
        SnsMethodCalculate.markStartTimeMs("updateChildExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        this.f155751t.c(this.f155754w);
        SnsMethodCalculate.markEndTimeMs("updateChildExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }

    public final nx3.r0 O() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        nx3.r0 r0Var = (nx3.r0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        return r0Var;
    }

    public final nx3.r0 P(nx3.r0 r0Var) {
        SnsMethodCalculate.markStartTimeMs("initGalleryListInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        nx3.r0 r0Var2 = new nx3.r0();
        this.f155755x = r0Var2;
        if (r0Var == null) {
            SnsMethodCalculate.markEndTimeMs("initGalleryListInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
            return r0Var2;
        }
        r0Var2.f315124d = r0Var.f315124d;
        r0Var2.f315125e = r0Var.f315125e;
        r0Var2.f315126f = r0Var.f315126f;
        r0Var2.f315127g = r0Var.f315127g;
        r0Var2.f315128h = r0Var.f315128h;
        r0Var2.f315129i = r0Var.f315129i;
        r0Var2.f315130m = r0Var.f315130m;
        r0Var2.f315131n = r0Var.f315131n;
        r0Var2.f315132o = r0Var.f315132o;
        r0Var2.f315133p = r0Var.f315133p;
        r0Var2.f315134q = r0Var.f315134q;
        r0Var2.f315135r = r0Var.f315135r;
        r0Var2.f315136s = r0Var.f315136s;
        r0Var2.f315137t = r0Var.f315137t;
        r0Var2.f315138u = r0Var.f315138u;
        r0Var2.f315139v = r0Var.f315139v;
        r0Var2.f315140w = r0Var.f315140w;
        r0Var2.f315141x = r0Var.f315141x;
        r0Var2.G = r0Var.G;
        r0Var2.H = r0Var.H;
        LinkedList linkedList = r0Var2.F;
        LinkedList linkedList2 = r0Var.F;
        linkedList.add((nx3.v) linkedList2.getLast());
        this.f155755x.F.addAll(linkedList2);
        this.f155755x.F.add((nx3.v) linkedList2.getFirst());
        if (linkedList2.size() > 1) {
            this.f155755x.I = r0Var.I;
            this.f155757z = true;
        } else {
            this.f155757z = false;
            this.f155755x.I = false;
        }
        nx3.r0 r0Var3 = this.f155755x;
        SnsMethodCalculate.markEndTimeMs("initGalleryListInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        return r0Var3;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        View view = this.f155313n;
        this.f155750s = (AutoPlayViewPager) view.findViewById(R.id.f43214n50);
        this.f155752u = (ViewPagerControlView) view.findViewById(R.id.n4k);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01e5 A[PHI: r11
  0x01e5: PHI (r11v12 float) = (r11v11 float), (r11v10 float) binds: [B:44:0x01f0, B:39:0x01e3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s5.j():void");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        return R.layout.f45493cq2;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void z() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
        super.z();
        this.f155750s.setCurrentItem(this.f155753v, false);
        SnsMethodCalculate.markEndTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent");
    }
}
