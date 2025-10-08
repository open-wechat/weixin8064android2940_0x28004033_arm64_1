package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SelectPreference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSelectSexUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderSelectSexUI extends MMPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f121054i = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f121055e = "Finder.FinderSelectSexUI";

    /* renamed from: f, reason: collision with root package name */
    public SelectPreference f121056f;

    /* renamed from: g, reason: collision with root package name */
    public SelectPreference f121057g;

    /* renamed from: h, reason: collision with root package name */
    public SelectPreference f121058h;

    public final void M6() {
        SelectPreference selectPreference = this.f121058h;
        if (selectPreference == null) {
            kotlin.jvm.internal.o.o("selectUnshow");
            throw null;
        }
        if (!selectPreference.N) {
            SelectPreference selectPreference2 = this.f121057g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectFeMale");
                throw null;
            }
            if (!selectPreference2.N) {
                SelectPreference selectPreference3 = this.f121056f;
                if (selectPreference3 == null) {
                    kotlin.jvm.internal.o.o("selectMale");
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
        return R.xml.f50401ak;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSelectSexUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference != null ? preference.f186190q : null;
        if (str == null) {
            str = "";
        }
        if (kotlin.jvm.internal.o.b(str, "select_male")) {
            SelectPreference selectPreference = this.f121056f;
            if (selectPreference == null) {
                kotlin.jvm.internal.o.o("selectMale");
                throw null;
            }
            selectPreference.N = true;
            SelectPreference selectPreference2 = this.f121057g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectFeMale");
                throw null;
            }
            selectPreference2.N = false;
            SelectPreference selectPreference3 = this.f121058h;
            if (selectPreference3 == null) {
                kotlin.jvm.internal.o.o("selectUnshow");
                throw null;
            }
            selectPreference3.N = false;
            if (rVar != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
            }
        } else if (kotlin.jvm.internal.o.b(str, "select_female")) {
            SelectPreference selectPreference4 = this.f121056f;
            if (selectPreference4 == null) {
                kotlin.jvm.internal.o.o("selectMale");
                throw null;
            }
            selectPreference4.N = false;
            SelectPreference selectPreference5 = this.f121057g;
            if (selectPreference5 == null) {
                kotlin.jvm.internal.o.o("selectFeMale");
                throw null;
            }
            selectPreference5.N = true;
            SelectPreference selectPreference6 = this.f121058h;
            if (selectPreference6 == null) {
                kotlin.jvm.internal.o.o("selectUnshow");
                throw null;
            }
            selectPreference6.N = false;
        } else {
            SelectPreference selectPreference7 = this.f121056f;
            if (selectPreference7 == null) {
                kotlin.jvm.internal.o.o("selectMale");
                throw null;
            }
            selectPreference7.N = false;
            SelectPreference selectPreference8 = this.f121057g;
            if (selectPreference8 == null) {
                kotlin.jvm.internal.o.o("selectFeMale");
                throw null;
            }
            selectPreference8.N = false;
            SelectPreference selectPreference9 = this.f121058h;
            if (selectPreference9 == null) {
                kotlin.jvm.internal.o.o("selectUnshow");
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
