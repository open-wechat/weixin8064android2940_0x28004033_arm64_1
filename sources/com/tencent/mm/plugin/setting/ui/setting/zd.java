package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public final class zd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f152267d;

    public zd(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f152267d = settingsHearingAidTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalStateException, IOException, IllegalArgumentException {
        View viewFindViewById;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f152267d;
        if (!settingsHearingAidTestUI.f151074z5) {
            AppCompatActivity context = settingsHearingAidTestUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (fp.b.a()) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            viewFindViewById = settingsHearingAidAudioCardView.findViewById(R.id.t82);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            viewFindViewById.setBackgroundResource(R.drawable.ckd);
        } else {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView2 = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView2 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            viewFindViewById = settingsHearingAidAudioCardView2.findViewById(R.id.t82);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (settingsHearingAidTestUI.C) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView3 = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView3 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            View viewFindViewById2 = settingsHearingAidAudioCardView3.findViewById(R.id.t82);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView4 = settingsHearingAidTestUI.f151058h;
        if (settingsHearingAidAudioCardView4 == null) {
            kotlin.jvm.internal.o.o("audioCardView1");
            throw null;
        }
        if (settingsHearingAidAudioCardView4.isPlaying) {
            if (settingsHearingAidAudioCardView4 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView4.b(true);
        } else {
            if (settingsHearingAidAudioCardView4 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView4.a(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView5 = settingsHearingAidTestUI.f151058h;
            if (settingsHearingAidAudioCardView5 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView5.setHasPlayed(true);
        }
        SettingsHearingAidTestUI.L6(settingsHearingAidTestUI, 1);
        if (settingsHearingAidTestUI.A) {
            settingsHearingAidTestUI.N6(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setClickReaction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
