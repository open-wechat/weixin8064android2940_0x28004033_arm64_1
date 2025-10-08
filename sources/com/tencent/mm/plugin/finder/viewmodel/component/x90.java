package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.component.UIComponentFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes8.dex */
public final class x90 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public TextView f128272d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f128273e;

    /* renamed from: f, reason: collision with root package name */
    public List f128274f;

    /* renamed from: g, reason: collision with root package name */
    public String f128275g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f128276h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f128277i;

    /* renamed from: m, reason: collision with root package name */
    public final c63.e f128278m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x90(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128273e = new r90(this);
        this.f128278m = new t90(this);
    }

    public final void B3() {
        if (!com.tencent.mm.sdk.platformtools.w4.t(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderWifiHintUIC", "[checkShowNotWifiHint]: is not mobile data", null);
            return;
        }
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118997dc).getValue()).p()).booleanValue()) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new q90(this, null), 2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderWifiHintUIC", "[checkShowNotWifiHint]: not show free flow", null);
            F3(R.string.ers, 3000L);
        }
    }

    public final void C3() {
        TextView textView = this.f128272d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        E3(false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderWifiHintUIC", "[hideHint]", null);
    }

    public final String D3(TreeMap treeMap) {
        if (treeMap.isEmpty()) {
            return "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getValue();
            if (!(str == null || str.length() == 0)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(((String) entry2.getKey()) + '=' + ((String) entry2.getValue()));
        }
        return ph5.n0.e0(arrayList, "&", null, null, 0, null, null, 62, null);
    }

    public final void E3(boolean z16) throws Resources.NotFoundException {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout;
        float f16 = 0.0f;
        float dimension = z16 ? getActivity().getResources().getDimension(R.dimen.f36506cn) : 0.0f;
        float dimension2 = getActivity().getResources().getDimension(R.dimen.f36511cs);
        float measuredHeight = this.f128272d != null ? r3.getMeasuredHeight() : 0.0f;
        if (z16) {
            if (measuredHeight <= 0.0f || measuredHeight <= dimension2) {
                f16 = dimension2;
            } else {
                dimension += measuredHeight - dimension2;
                f16 = measuredHeight;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderWifiHintUIC", "[setLoadingOffsetExtra] isShow:" + z16 + " hintHeight:" + f16 + " minHintHeight:" + dimension2 + " measuredHeight:" + measuredHeight, null);
        List<Fragment> list = this.f128274f;
        if (list != null) {
            for (Fragment fragment : list) {
                UIComponentFragment uIComponentFragment = fragment instanceof UIComponentFragment ? (UIComponentFragment) fragment : null;
                if ((uIComponentFragment != null ? uIComponentFragment.f193371h : null) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderWifiHintUIC", "[setLoadingOffsetExtra] fragment:" + fragment.getClass().getSimpleName() + " rootView is null", null);
                } else {
                    View view = ((UIComponentFragment) fragment).getView();
                    if (view != null && (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) != null && (stickTopLoadingLayout = refreshLoadMoreLayout.getStickTopLoadingLayout()) != null) {
                        stickTopLoadingLayout.offsetExtra = dimension;
                        stickTopLoadingLayout.hintHeight = f16;
                        if (stickTopLoadingLayout.progressBar.getVisibility() == 0) {
                            stickTopLoadingLayout.setTranslationY(stickTopLoadingLayout.getTranslationY() + dimension);
                        } else {
                            stickTopLoadingLayout.onScrollCallback.invoke(Float.valueOf(dimension + f16));
                        }
                    }
                }
            }
        }
    }

    public final void F3(int i16, long j16) {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new w90(this, i16, j16, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).ma(8, this.f128278m);
        this.f128272d = (TextView) getActivity().findViewById(R.id.pmj);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).Ba(8, this.f128278m);
    }
}
