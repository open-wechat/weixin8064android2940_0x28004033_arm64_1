package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAccountManagent;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderAccountManagent extends MMPreference {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f103333h = 0;

    /* renamed from: f, reason: collision with root package name */
    public wq4.d1 f103335f;

    /* renamed from: e, reason: collision with root package name */
    public boolean f103334e = true;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f103336g = oh5.h.a(new d(this));

    public final void M6(boolean z16) {
        LinkedList<wq4.g1> list;
        LinkedList<wq4.h1> list2;
        LinkedList list3;
        if (z16) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).t();
        }
        wq4.d1 d1Var = this.f103335f;
        if ((d1Var == null || (list3 = d1Var.getList(1)) == null || !(list3.isEmpty() ^ true)) ? false : true) {
            wq4.d1 d1Var2 = this.f103335f;
            if (d1Var2 != null && (list2 = d1Var2.getList(1)) != null) {
                for (wq4.h1 h1Var : list2) {
                    kotlin.jvm.internal.o.d(h1Var);
                    if (!h1Var.getList(1).isEmpty()) {
                        PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(this, null);
                        preferenceTitleCategory.S(h1Var.getString(0));
                        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).d(preferenceTitleCategory, -1);
                        LinkedList<wq4.g1> list4 = h1Var.getList(1);
                        kotlin.jvm.internal.o.f(list4, "getConfigs(...)");
                        for (wq4.g1 g1Var : list4) {
                            com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
                            kotlin.jvm.internal.o.d(g1Var);
                            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).d(new ip2.a(g1Var, this), -1);
                        }
                    }
                }
            }
        } else {
            wq4.d1 d1Var3 = this.f103335f;
            if (d1Var3 != null && (list = d1Var3.getList(0)) != null) {
                for (wq4.g1 g1Var2 : list) {
                    com.tencent.mm.ui.base.preference.r preferenceScreen2 = getPreferenceScreen();
                    kotlin.jvm.internal.o.d(g1Var2);
                    ((com.tencent.mm.ui.base.preference.h0) preferenceScreen2).d(new ip2.a(g1Var2, this), -1);
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50395ah;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        M6(false);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        wq4.d1 d1Var;
        super.onCreate(bundle);
        setMMTitle(R.string.f47177mg0);
        setBackBtn(new e(this));
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("ACCOUNT_EXTRA_CONFIG");
        if (byteArrayExtra != null) {
            d1Var = new wq4.d1();
            d1Var.parseFrom(byteArrayExtra);
        } else {
            d1Var = null;
        }
        this.f103335f = d1Var;
        if (d1Var == null) {
            finish();
        } else {
            initView();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String string;
        String string2;
        kotlin.jvm.internal.o.e(preference, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.widget.pref.FinderAccountManagementPref");
        ip2.a aVar = (ip2.a) preference;
        wq4.g1 g1Var = aVar.K;
        Integer numValueOf = g1Var != null ? Integer.valueOf(g1Var.getInteger(3)) : null;
        Context context = aVar.f186180d;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            Intent intent = new Intent();
            l00.e eVar = (l00.e) bv4.n0.c(l00.e.class);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String strE = np2.c.e(context);
            wq4.g1 g1Var2 = aVar.K;
            intent.putExtra("rawUrl", ((k00.f) eVar).da(strE, g1Var2 != null ? g1Var2.getString(4) : null));
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            j11.w0 w0Var = new j11.w0();
            wq4.g1 g1Var3 = aVar.K;
            String str = "";
            if (g1Var3 == null || (string = g1Var3.getString(0)) == null) {
                string = "";
            }
            w0Var.f275950a = string;
            wq4.g1 g1Var4 = aVar.K;
            if (g1Var4 != null && (string2 = g1Var4.getString(1)) != null) {
                str = string2;
            }
            w0Var.f275960f = str;
            wq4.g1 g1Var5 = aVar.K;
            w0Var.f275967k = g1Var5 != null ? g1Var5.getInteger(5) : 1000;
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f103334e) {
            this.f103334e = false;
        } else {
            kotlinx.coroutines.l.d(getLifecycleAsyncScope(), null, null, new g(this, null), 3, null);
        }
    }
}
