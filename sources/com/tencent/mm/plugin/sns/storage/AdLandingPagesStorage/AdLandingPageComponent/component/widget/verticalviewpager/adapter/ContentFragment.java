package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatJumpCompHelper;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.e0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.t;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.bc;
import com.tencent.mm.plugin.sns.ui.kc;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView;
import com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout;
import com.tencent.mm.plugin.sns.ui.widget.ad.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import is4.a;
import j61.q0;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import mx3.g0;
import mx3.t0;
import nx3.d0;
import nx3.j0;
import nx3.z0;
import pw3.m0;
import tx3.b;
import tx3.c;
import tx3.d;
import tx3.e;
import tx3.f;
import tx3.i;
import tx3.j;
import tx3.k;
import tx3.n;
import tx3.o;
import tx3.p;
import tx3.q;

/* loaded from: classes4.dex */
public class ContentFragment extends HellAndroidXFragment {
    public static final /* synthetic */ int P = 0;
    public p A;
    public g0 B;
    public q C;
    public b D;
    public Map E;
    public boolean F;
    public int G;

    /* renamed from: e */
    public int f156009e;

    /* renamed from: f */
    public e0 f156010f;

    /* renamed from: h */
    public boolean f156012h;

    /* renamed from: i */
    public z0 f156013i;

    /* renamed from: m */
    public boolean f156014m;

    /* renamed from: n */
    public boolean f156015n;

    /* renamed from: o */
    public int f156016o;

    /* renamed from: p */
    public boolean f156017p;

    /* renamed from: q */
    public LinearLayoutManager f156018q;

    /* renamed from: r */
    public int f156019r;

    /* renamed from: s */
    public int f156020s;

    /* renamed from: u */
    public ValueAnimator f156022u;

    /* renamed from: v */
    public int f156023v;

    /* renamed from: w */
    public int f156024w;

    /* renamed from: x */
    public q3 f156025x;

    /* renamed from: y */
    public boolean f156026y;

    /* renamed from: z */
    public String f156027z;

    /* renamed from: d */
    public final Map f156008d = new WeakHashMap();

    /* renamed from: g */
    public final int f156011g = 1000;

    /* renamed from: t */
    public boolean f156021t = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public final BroadcastReceiver f156007J = new n(this);
    public final View.OnClickListener K = new o(this);
    public final View.OnClickListener L = new c(this);
    public boolean M = false;
    public final c1 N = new d(this);

    public static /* synthetic */ int N(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        int i16 = contentFragment.f156019r;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return i16;
    }

    public static /* synthetic */ b O(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        b bVar = contentFragment.D;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return bVar;
    }

    public static /* synthetic */ q P(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        q qVar = contentFragment.C;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return qVar;
    }

    public static /* synthetic */ int S(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        int i16 = contentFragment.f156020s;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return i16;
    }

    public final boolean T() {
        boolean zY;
        SnsMethodCalculate.markStartTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        if (!this.f156017p) {
            SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return false;
        }
        if (this.f156023v != 0) {
            SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return false;
        }
        if (this.f156024w != 0) {
            SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isShowSphereImageCompNextPageBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        boolean z16 = this.H;
        SnsMethodCalculate.markEndTimeMs("isShowSphereImageCompNextPageBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return false;
        }
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIZ = Z();
        if (snsAdNativeLandingPagesUIZ != null) {
            SnsMethodCalculate.markStartTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            y yVar = snsAdNativeLandingPagesUIZ.V1;
            if (yVar != null) {
                zY = yVar.Y();
                SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            } else {
                SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                zY = false;
            }
            if (zY || snsAdNativeLandingPagesUIZ.M7()) {
                SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                return false;
            }
        }
        int iW = this.f156018q.w();
        if (iW == this.f156018q.y() && iW == -1) {
            SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return false;
        }
        boolean z17 = true;
        if (this.f156014m) {
            z17 = this.f156018q.y() != this.D.getItemCount() - 1;
        }
        SnsMethodCalculate.markEndTimeMs("canShowDirection", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return z17;
    }

    public void U(g0 g0Var) {
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("checkSphereImageComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        this.H = false;
        this.I = false;
        if (g0Var != null && (linkedList = g0Var.f307531c) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d0 d0Var = (d0) it.next();
                if (d0Var instanceof nx3.y) {
                    nx3.y yVar = (nx3.y) d0Var;
                    yVar.getClass();
                    if (yVar.f315136s == 0.0f || yVar.f315137t == 0.0f) {
                        this.I = true;
                    }
                    this.H = true;
                }
            }
        }
        m2.j("ContentFragmentSphereImageView", "checkSphereImageComp, isSphereImageViewCompPage=" + this.H + ", isFullScreen=" + this.I, null);
        SnsMethodCalculate.markEndTimeMs("checkSphereImageComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    public int V() {
        SnsMethodCalculate.markStartTimeMs("floatJumpBtnMaxOffset", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        FragmentActivity activity = getActivity();
        int i16 = -1;
        if (!(activity instanceof SnsAdNativeLandingPagesUI)) {
            SnsMethodCalculate.markEndTimeMs("floatJumpBtnMaxOffset", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return -1;
        }
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) activity;
        snsAdNativeLandingPagesUI.getClass();
        SnsMethodCalculate.markStartTimeMs("bonusMaxFloatJumpOffset", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        FloatJumpCompHelper floatJumpCompHelper = snsAdNativeLandingPagesUI.f156972h3;
        if (floatJumpCompHelper != null) {
            SnsMethodCalculate.markStartTimeMs("getMaxJumpOffset", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatJumpCompHelper");
            int i17 = floatJumpCompHelper.f153433h;
            SnsMethodCalculate.markEndTimeMs("getMaxJumpOffset", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatJumpCompHelper");
            SnsMethodCalculate.markEndTimeMs("bonusMaxFloatJumpOffset", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            i16 = i17;
        } else {
            SnsMethodCalculate.markEndTimeMs("bonusMaxFloatJumpOffset", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("floatJumpBtnMaxOffset", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return i16;
    }

    public Collection W() {
        Collection collectionValues;
        SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        b bVar = this.D;
        if (bVar == null) {
            collectionValues = Collections.EMPTY_LIST;
        } else {
            SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            LinkedHashMap linkedHashMap = bVar.f368008g;
            collectionValues = linkedHashMap == null ? Collections.EMPTY_LIST : linkedHashMap.values();
            SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return collectionValues;
    }

    public j0 X() {
        SnsMethodCalculate.markStartTimeMs("getFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIZ = Z();
        if (snsAdNativeLandingPagesUIZ == null) {
            SnsMethodCalculate.markEndTimeMs("getFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getFloatBarInfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        j0 j0Var = snsAdNativeLandingPagesUIZ.f156973i;
        SnsMethodCalculate.markEndTimeMs("getFloatBarInfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("getFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return j0Var;
    }

    public RecyclerView Y() {
        SnsMethodCalculate.markStartTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        q qVar = this.C;
        if (qVar == null) {
            SnsMethodCalculate.markEndTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return null;
        }
        RecyclerView recyclerView = qVar.f368035g;
        SnsMethodCalculate.markEndTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return recyclerView;
    }

    public SnsAdNativeLandingPagesUI Z() {
        SnsMethodCalculate.markStartTimeMs("getSnsAdNativeLandingPagesUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        FragmentActivity activity = getActivity();
        if (!(activity instanceof SnsAdNativeLandingPagesUI)) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdNativeLandingPagesUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return null;
        }
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) activity;
        SnsMethodCalculate.markEndTimeMs("getSnsAdNativeLandingPagesUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return snsAdNativeLandingPagesUI;
    }

    public final void b0() {
        SnsMethodCalculate.markStartTimeMs("render", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        if (this.C == null) {
            SnsMethodCalculate.markEndTimeMs("render", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            return;
        }
        SnsMethodCalculate.markStartTimeMs(q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        d0();
        SnsMethodCalculate.markEndTimeMs(q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        String str = this.B.backgroundCoverUrl;
        if (str == null || str.length() <= 0) {
            SnsMethodCalculate.markStartTimeMs(q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            d0();
            SnsMethodCalculate.markEndTimeMs(q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        } else {
            g0 g0Var = this.B;
            String str2 = g0Var.backgroundCoverUrl;
            m2.j("ContentFragment", "bg need blur %b, url %s", Boolean.valueOf(g0Var.f307530b), str2);
            WeakHashMap weakHashMap = (WeakHashMap) this.f156008d;
            if (weakHashMap.containsKey(str2)) {
                m2.j("ContentFragment", "bg has cache bitmap", null);
                c0((Bitmap) weakHashMap.get(str2));
            } else {
                t0.b("adId", str2, false, 1000000001, 0, new f(this, str2));
            }
        }
        if (this.D != null) {
            String str3 = this.B.backgroundCoverUrl;
            if (str3 == null || str3.length() <= 0) {
                b bVar = this.D;
                int i16 = this.f156009e;
                bVar.getClass();
                SnsMethodCalculate.markStartTimeMs("setBgColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
                bVar.f368007f = i16;
                SnsMethodCalculate.markEndTimeMs("setBgColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            } else {
                b bVar2 = this.D;
                bVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("setBgColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
                bVar2.f368007f = 0;
                SnsMethodCalculate.markEndTimeMs("setBgColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            }
            b bVar3 = this.D;
            g0 g0Var2 = this.B;
            bVar3.getClass();
            SnsMethodCalculate.markStartTimeMs("setPageInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            if (bVar3.f368005d != g0Var2) {
                bVar3.f368005d = g0Var2;
                bVar3.notifyDataSetChanged();
            }
            SnsMethodCalculate.markEndTimeMs("setPageInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("render", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    public final void c0(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setBgBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        if (bitmap != null) {
            this.C.f368029a.setBackgroundColor(0);
            this.C.f368030b.setBackgroundColor(0);
            this.C.f368031c.setBackgroundColor(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.f368030b.getLayoutParams();
            int i16 = layoutParams.height;
            int i17 = this.f156020s;
            if (i16 < i17) {
                i16 = i17;
            }
            layoutParams.height = i16;
            this.C.f368030b.setLayoutParams(layoutParams);
            this.C.f368030b.setImageBitmap(bitmap);
        } else {
            d0();
        }
        SnsMethodCalculate.markEndTimeMs("setBgBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    public final void d0() {
        SnsMethodCalculate.markStartTimeMs("setPageBackgroundColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        String str = this.B.f307529a;
        if (str != null && str.length() > 0) {
            m2.j("ContentFragment", "setting bg color %s", this.B.f307529a);
            try {
                this.f156009e = m0.e(this.B.f307529a, 0);
            } catch (Exception unused) {
                m2.e("ContentFragment", "the color is error : " + this.B.f307529a, null);
            }
            this.C.f368029a.setBackgroundColor(this.f156009e);
            this.C.f368030b.setBackgroundColor(this.f156009e);
            this.C.f368031c.setBackgroundColor(this.f156009e);
        }
        SnsMethodCalculate.markEndTimeMs("setPageBackgroundColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    public void e0() {
        SnsMethodCalculate.markStartTimeMs("startDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        try {
        } catch (Exception e16) {
            m2.e("ContentFragment", "startDownAnimation, exp=" + e16.toString(), null);
        }
        if (T() && !this.f156021t) {
            q qVar = this.C;
            if (!qVar.f368034f) {
                qVar.f368032d.setVisibility(0);
                this.C.f368032d.setTranslationY(-a.b(getContext(), 20));
                this.f156022u.setRepeatMode(2);
                this.f156022u.setRepeatCount(-1);
                this.f156022u.start();
                SnsMethodCalculate.markEndTimeMs("startDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("startDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    public void f0() {
        SnsMethodCalculate.markStartTimeMs("stopDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        try {
            this.C.f368032d.setVisibility(4);
            this.C.f368032d.setTranslationY(-a.b(getContext(), 20));
            this.f156022u.setRepeatMode(2);
            this.f156022u.setRepeatCount(0);
            this.f156022u.end();
        } catch (Exception e16) {
            m2.e("ContentFragment", "stopDownAnimation, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("stopDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        super.onCreate(bundle);
        Map map = this.E;
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        int[] iArrC = ka.c(getContext());
        this.f156019r = iArrC[0];
        this.f156020s = iArrC[1];
        if (this.B == null) {
            g0 g0Var = (g0) map.get(WxaLiteAppInfo.KEY_PAGE_INFO);
            this.B = g0Var;
            U(g0Var);
        }
        this.f156013i = (z0) map.get("pageDownIconInfo");
        this.f156015n = x8.n1((Boolean) map.get("is_first_show_page"));
        this.f156014m = x8.n1((Boolean) map.get("is_last_shown_page"));
        x8.n1((Boolean) map.get("needEnterAnimation"));
        this.f156017p = x8.n1((Boolean) map.get("needDirectionAnimation"));
        this.f156016o = x8.o1(map.get("groupListCompShowIndex"), 0);
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreateView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        View viewInflate = layoutInflater.inflate(R.layout.ct, viewGroup, false);
        q qVar = new q(null);
        this.C = qVar;
        qVar.f368029a = viewInflate;
        qVar.f368030b = (ImageView) viewInflate.findViewById(R.id.n4l);
        this.C.f368031c = (OverScrollLinearout) viewInflate.findViewById(R.id.n57);
        if (this.f156014m) {
            this.C.f368031c.setOnScrollActionListener(this.N);
        }
        this.C.f368032d = (ImageView) viewInflate.findViewById(R.id.n_i);
        this.C.f368033e = viewInflate.findViewById(R.id.n_j);
        this.C.f368033e.setOnClickListener(this.K);
        this.C.f368032d.setOnClickListener(this.L);
        this.C.f368035g = (RecyclerView) viewInflate.findViewById(R.id.chi);
        q qVar2 = this.C;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.dpj);
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$ViewHolder");
        qVar2.f368036h = linearLayout;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$ViewHolder");
        RecyclerView recyclerView = this.C.f368035g;
        SnsMethodCalculate.markStartTimeMs("initRecyclerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        recyclerView.setOverScrollMode(0);
        if (x8.o1(this.E.get("pageCount"), 0) > 1) {
            recyclerView.setOnTouchListener(new t((DummyViewPager) this.E.get("viewPager")));
        } else {
            recyclerView.setOnTouchListener(null);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f156018q = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        b bVar = new b(this.B, this.f156009e, getActivity(), this.f156018q);
        this.D = bVar;
        if (this.f156015n) {
            int i16 = this.f156016o;
            SnsMethodCalculate.markStartTimeMs("setGroupListCompShowIndex", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            bVar.f368010i = i16;
            SnsMethodCalculate.markEndTimeMs("setGroupListCompShowIndex", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        }
        recyclerView.setAdapter(this.D);
        recyclerView.setDescendantFocusability(131072);
        this.f156010f = new e0(recyclerView);
        recyclerView.f(new e(this));
        SnsMethodCalculate.markEndTimeMs("initRecyclerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        viewInflate.setTag(this.C);
        b0();
        SnsMethodCalculate.markStartTimeMs("initDownArrowAnimator", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f156022u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f156011g);
        this.f156022u.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f156022u.addUpdateListener(new i(this));
        this.f156022u.addListener(new j(this));
        this.f156022u.setRepeatCount(-1);
        this.f156022u.setRepeatMode(2);
        z0 z0Var = this.f156013i;
        if (z0Var != null && !z0Var.equals(this.C.f368032d.getTag())) {
            this.C.f368032d.setTag(this.f156013i);
            this.C.f368032d.setVisibility(8);
            t0.c(this.f156013i.f315247a, false, 1000000001, 0, new k(this));
        }
        SnsMethodCalculate.markEndTimeMs("initDownArrowAnimator", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        p pVar = this.A;
        if (pVar != null) {
            kc kcVar = (kc) pVar;
            SnsMethodCalculate.markStartTimeMs("afterOnCreateView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$3");
            List list = SnsAdNativeLandingPagesUI.f156951k3;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = kcVar.f159652d;
            String str = snsAdNativeLandingPagesUI.f156964f;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            ss3.f fVar = snsAdNativeLandingPagesUI.f157005u2;
            fVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onContentFragmentCreateView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
            if (fVar.f358777g == 0) {
                fVar.f358777g = System.currentTimeMillis();
            }
            SnsMethodCalculate.markEndTimeMs("onContentFragmentCreateView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
            RecyclerView recyclerViewY = Y();
            if (recyclerViewY != null) {
                recyclerViewY.getViewTreeObserver().addOnPreDrawListener(new bc(kcVar, this, recyclerViewY));
            }
            SnsMethodCalculate.markEndTimeMs("afterOnCreateView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$3");
        }
        SnsMethodCalculate.markEndTimeMs("onCreateView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        super.onDestroy();
        e0 e0Var = this.f156010f;
        if (e0Var != null) {
            e0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
            b bVar = (b) e0Var.f155909c;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            Iterator it = bVar.f368008g.entrySet().iterator();
            while (it.hasNext()) {
                ((a2) ((Map.Entry) it.next()).getValue()).I();
            }
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
        }
        SnsMethodCalculate.markStartTimeMs("destroyDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        try {
            f0();
            this.f156022u.removeAllListeners();
        } catch (Exception e16) {
            m2.e("ContentFragment", "destroyDownAnimation, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("destroyDownAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        super.onPause();
        m2.j("ContentFragment", this + " onPause " + getUserVisibleHint(), null);
        this.f156012h = false;
        this.f156010f.c(false);
        if (this.f156010f != null && getUserVisibleHint()) {
            this.f156010f.b();
        }
        SnsMethodCalculate.markStartTimeMs("unRegisterSphereImageCompEventReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markStartTimeMs("isShowSphereImageCompNextPageBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        boolean z16 = this.H;
        SnsMethodCalculate.markEndTimeMs("isShowSphereImageCompNextPageBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        if (z16) {
            try {
                hashCode();
                u4.d.a(getContext()).d(this.f156007J);
            } catch (Exception e16) {
                m2.e("ContentFragmentSphereImageView", "unRegisterSphereImageCompEventReceiver, exp:" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("unRegisterSphereImageCompEventReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        View view;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        super.onResume();
        m2.j("ContentFragment", this + " onResume " + getUserVisibleHint(), null);
        this.f156012h = true;
        q qVar = this.C;
        if (qVar != null && (view = qVar.f368029a) != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            while (viewGroup != null && viewGroup.getId() != R.id.m7g) {
                viewGroup = (ViewGroup) viewGroup.getParent();
            }
            if (viewGroup instanceof FrameLayout) {
                int childCount = viewGroup.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    if (viewGroup.getChildAt(i16) instanceof SnsAdLandingPageFloatView) {
                        this.f156012h = false;
                    }
                }
            }
        }
        if (this.f156026y && !x8.K0(this.f156027z)) {
            this.f156012h = false;
            if (this.f156010f != null && getUserVisibleHint()) {
                e0 e0Var = this.f156010f;
                g0 g0Var = this.B;
                String str = this.f156027z;
                e0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("notifyFullScreenCompAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                LinearLayoutManager linearLayoutManager = e0Var.f155908b;
                if (linearLayoutManager == null) {
                    SnsMethodCalculate.markEndTimeMs("notifyFullScreenCompAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                } else {
                    int iW = linearLayoutManager.w();
                    int iY = linearLayoutManager.y();
                    if (iW == iY && iW == -1) {
                        m2.j("RecyclerViewExposureMgr", "no exposuring child", null);
                        SnsMethodCalculate.markEndTimeMs("notifyFullScreenCompAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                    } else {
                        SnsMethodCalculate.markStartTimeMs("startFullScreenCompExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                        while (true) {
                            if (iW > iY) {
                                break;
                            }
                            if (((d0) g0Var.f307531c.get(iW)).f315124d.equals(str)) {
                                HashMap map = (HashMap) e0Var.f155907a;
                                a0 a0Var = (a0) map.get(Integer.valueOf(iW));
                                if (a0Var == null) {
                                    a0Var = new a0(e0Var, null);
                                    map.put(Integer.valueOf(iW), a0Var);
                                }
                                b bVar = (b) e0Var.f155909c;
                                if (bVar.F(iW) && !a0Var.f155895a) {
                                    bVar.w(iW, e0Var);
                                    a0Var.a();
                                }
                            } else {
                                iW++;
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("startFullScreenCompExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                        SnsMethodCalculate.markEndTimeMs("notifyFullScreenCompAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                    }
                }
            }
        }
        this.f156010f.c(this.f156012h);
        if (this.f156010f != null && getUserVisibleHint()) {
            this.f156010f.a();
        }
        SnsMethodCalculate.markStartTimeMs("registerSphereImageCompEventReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markStartTimeMs("isShowSphereImageCompNextPageBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        boolean z16 = this.H;
        SnsMethodCalculate.markEndTimeMs("isShowSphereImageCompNextPageBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        if (z16) {
            try {
                hashCode();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.tencent.mm.adlanding.sphereimage.next_page_view_show");
                intentFilter.addAction("com.tencent.mm.adlanding.sphereimage.next_page_view_alpha_none");
                intentFilter.addAction("com.tencent.mm.adlanding.sphereimage.next_page_view_alpha_half");
                intentFilter.addAction("com.tencent.mm.adlanding.sphereimage.next_page_view_hide");
                u4.d.a(getContext()).b(this.f156007J, intentFilter);
            } catch (Exception e16) {
                m2.e("ContentFragmentSphereImageView", "registerSphereImageCompEventReceiver, exp:" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("registerSphereImageCompEventReceiver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setUserVisibleHint", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        super.setUserVisibleHint(z16);
        if (z16) {
            e0 e0Var = this.f156010f;
            if (e0Var != null) {
                e0Var.a();
            }
        } else {
            e0 e0Var2 = this.f156010f;
            if (e0Var2 != null) {
                e0Var2.b();
            }
        }
        SnsMethodCalculate.markEndTimeMs("setUserVisibleHint", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
    }
}
