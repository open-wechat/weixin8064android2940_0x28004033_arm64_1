package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public final class wd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f152159d;

    public wd(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f152159d = settingsHearingAidTestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f152159d;
        pd pdVar = settingsHearingAidTestUI.f151054J;
        pd pdVar2 = pd.f151905d;
        if (pdVar == pdVar2) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView.b(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView2 = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView2 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView2.b(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView3 = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView3 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView3.setHasPlayed(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView4 = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView4 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView4.setHasPlayed(false);
        } else {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView5 = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView5 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView5.b(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView6 = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView6 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView6.b(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView7 = settingsHearingAidTestUI.f151060m;
            if (settingsHearingAidAudioCardView7 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            settingsHearingAidAudioCardView7.b(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView8 = settingsHearingAidTestUI.f151061n;
            if (settingsHearingAidAudioCardView8 == null) {
                kotlin.jvm.internal.o.o("audioCardView4");
                throw null;
            }
            settingsHearingAidAudioCardView8.b(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView9 = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView9 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView9.setHasPlayed(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView10 = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView10 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView10.setHasPlayed(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView11 = settingsHearingAidTestUI.f151060m;
            if (settingsHearingAidAudioCardView11 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            settingsHearingAidAudioCardView11.setHasPlayed(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView12 = settingsHearingAidTestUI.f151061n;
            if (settingsHearingAidAudioCardView12 == null) {
                kotlin.jvm.internal.o.o("audioCardView4");
                throw null;
            }
            settingsHearingAidAudioCardView12.setHasPlayed(false);
        }
        SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = settingsHearingAidTestUI.f151057g;
        if (settingsHearingAidAudioCardViewManager == null) {
            kotlin.jvm.internal.o.o("audioCardManager");
            throw null;
        }
        if (settingsHearingAidAudioCardViewManager.f151013g == 0) {
            settingsHearingAidTestUI.setResult(0);
            settingsHearingAidTestUI.f151054J = pdVar2;
            settingsHearingAidTestUI.finish();
        } else {
            settingsHearingAidAudioCardViewManager.d(false);
            if (settingsHearingAidTestUI.f151054J == pdVar2) {
                WeButton weButton = settingsHearingAidTestUI.f151063p;
                if (weButton == null) {
                    kotlin.jvm.internal.o.o("positiveBtn");
                    throw null;
                }
                weButton.setOnClickListener(new je(settingsHearingAidTestUI));
                WeButton weButton2 = settingsHearingAidTestUI.f151062o;
                if (weButton2 == null) {
                    kotlin.jvm.internal.o.o("negativeBtn");
                    throw null;
                }
                weButton2.setOnClickListener(new ge(settingsHearingAidTestUI));
            } else {
                WeButton weButton3 = settingsHearingAidTestUI.f151064q;
                if (weButton3 == null) {
                    kotlin.jvm.internal.o.o("continueBtn");
                    throw null;
                }
                weButton3.setOnClickListener(new de(settingsHearingAidTestUI));
                SettingsHearingAidTestUI.L6(settingsHearingAidTestUI, 0);
                SettingsHearingAidAudioCardView settingsHearingAidAudioCardView13 = settingsHearingAidTestUI.f151061n;
                if (settingsHearingAidAudioCardView13 == null) {
                    kotlin.jvm.internal.o.o("audioCardView4");
                    throw null;
                }
                View viewFindViewById = settingsHearingAidAudioCardView13.findViewById(R.id.t82);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SettingsHearingAidAudioCardView settingsHearingAidAudioCardView14 = settingsHearingAidTestUI.f151060m;
                if (settingsHearingAidAudioCardView14 == null) {
                    kotlin.jvm.internal.o.o("audioCardView3");
                    throw null;
                }
                View viewFindViewById2 = settingsHearingAidAudioCardView14.findViewById(R.id.t82);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SettingsHearingAidAudioCardView settingsHearingAidAudioCardView15 = settingsHearingAidTestUI.f151059i;
                if (settingsHearingAidAudioCardView15 == null) {
                    kotlin.jvm.internal.o.o("audioCardView2");
                    throw null;
                }
                View viewFindViewById3 = settingsHearingAidAudioCardView15.findViewById(R.id.t82);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SettingsHearingAidAudioCardView settingsHearingAidAudioCardView16 = settingsHearingAidTestUI.f151058h;
                if (settingsHearingAidAudioCardView16 == null) {
                    kotlin.jvm.internal.o.o("audioCardView1");
                    throw null;
                }
                View viewFindViewById4 = settingsHearingAidAudioCardView16.findViewById(R.id.t82);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "updateAudioCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return false;
    }
}
