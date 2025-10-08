package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SelectPreference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI28;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OccupyFinderUI28 extends MMPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f103863i = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f103864e = "Finder.FinderSelectInteractUI";

    /* renamed from: f, reason: collision with root package name */
    public SelectPreference f103865f;

    /* renamed from: g, reason: collision with root package name */
    public SelectPreference f103866g;

    /* renamed from: h, reason: collision with root package name */
    public SelectPreference f103867h;

    public final void M6() {
        SelectPreference selectPreference = this.f103865f;
        if (selectPreference == null) {
            kotlin.jvm.internal.o.o("selectEveryBody");
            throw null;
        }
        if (!selectPreference.N) {
            SelectPreference selectPreference2 = this.f103866g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            if (!selectPreference2.N) {
                SelectPreference selectPreference3 = this.f103867h;
                if (selectPreference3 == null) {
                    kotlin.jvm.internal.o.o("selectNobody");
                    throw null;
                }
                if (!selectPreference3.N) {
                    enableOptionMenu(0, false);
                    return;
                }
            }
        }
        enableOptionMenu(0, true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getFooterResourceId() {
        return R.layout.b8p;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50400d8;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.mrb);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("select_everyBody");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.SelectPreference");
        this.f103865f = (SelectPreference) preferenceH;
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("select_needFollow");
        kotlin.jvm.internal.o.e(preferenceH2, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.SelectPreference");
        this.f103866g = (SelectPreference) preferenceH2;
        Preference preferenceH3 = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("select_nobody");
        kotlin.jvm.internal.o.e(preferenceH3, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.SelectPreference");
        this.f103867h = (SelectPreference) preferenceH3;
        int intExtra = getIntent().getIntExtra("key_input_interact", 2);
        vc5.g.c(this.f103864e, "inputInteract = " + intExtra);
        if (intExtra == 1) {
            SelectPreference selectPreference = this.f103865f;
            if (selectPreference == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference.N = false;
            SelectPreference selectPreference2 = this.f103866g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference2.N = false;
            SelectPreference selectPreference3 = this.f103867h;
            if (selectPreference3 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference3.N = true;
        } else if (intExtra == 2) {
            SelectPreference selectPreference4 = this.f103865f;
            if (selectPreference4 == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference4.N = true;
            SelectPreference selectPreference5 = this.f103866g;
            if (selectPreference5 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference5.N = false;
            SelectPreference selectPreference6 = this.f103867h;
            if (selectPreference6 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference6.N = false;
        } else if (intExtra != 3) {
            SelectPreference selectPreference7 = this.f103865f;
            if (selectPreference7 == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference7.N = false;
            SelectPreference selectPreference8 = this.f103866g;
            if (selectPreference8 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference8.N = false;
            SelectPreference selectPreference9 = this.f103867h;
            if (selectPreference9 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference9.N = false;
        } else {
            SelectPreference selectPreference10 = this.f103865f;
            if (selectPreference10 == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference10.N = false;
            SelectPreference selectPreference11 = this.f103866g;
            if (selectPreference11 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference11.N = true;
            SelectPreference selectPreference12 = this.f103867h;
            if (selectPreference12 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference12.N = false;
        }
        addTextOptionMenu(0, getString(R.string.f46412v5), new lm(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new mm(this));
        M6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference != null ? preference.f186190q : null;
        if (str == null) {
            str = "";
        }
        if (kotlin.jvm.internal.o.b(str, "select_everyBody")) {
            SelectPreference selectPreference = this.f103865f;
            if (selectPreference == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference.N = true;
            SelectPreference selectPreference2 = this.f103866g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference2.N = false;
            SelectPreference selectPreference3 = this.f103867h;
            if (selectPreference3 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference3.N = false;
            if (rVar != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
            }
        } else if (kotlin.jvm.internal.o.b(str, "select_needFollow")) {
            SelectPreference selectPreference4 = this.f103865f;
            if (selectPreference4 == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference4.N = false;
            SelectPreference selectPreference5 = this.f103866g;
            if (selectPreference5 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference5.N = true;
            SelectPreference selectPreference6 = this.f103867h;
            if (selectPreference6 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference6.N = false;
        } else {
            SelectPreference selectPreference7 = this.f103865f;
            if (selectPreference7 == null) {
                kotlin.jvm.internal.o.o("selectEveryBody");
                throw null;
            }
            selectPreference7.N = false;
            SelectPreference selectPreference8 = this.f103866g;
            if (selectPreference8 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            selectPreference8.N = false;
            SelectPreference selectPreference9 = this.f103867h;
            if (selectPreference9 == null) {
                kotlin.jvm.internal.o.o("selectNobody");
                throw null;
            }
            selectPreference9.N = true;
        }
        M6();
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
        return false;
    }
}
