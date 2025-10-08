package com.tencent.mm.plugin.finder.activity.music.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b22.e;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import i22.d;
import i22.k0;
import i22.m0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;
import pp2.h8;
import wq4.vr2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/music/ui/FinderMusicTopicUI;", "Lcom/tencent/mm/plugin/finder/activity/base/ui/BaseProfileUI;", "Lwq4/vr2;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderMusicTopicUI extends BaseProfileUI<vr2> {

    /* renamed from: r */
    public final e f96047r = new e();

    /* renamed from: s */
    public boolean f96048s = true;

    /* renamed from: t */
    public int f96049t = 1;

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.b
    public int H2() {
        return R.layout.b48;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 138;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.a
    /* renamed from: i6, reason: from getter */
    public e getF96032q() {
        return this.f96047r;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{k0.class, d.class, FinderMusicTopicHeaderUIC.class, i22.e.class, m0.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((gu) ((h8) d05.z.f207384a.a(this).c(h8.class))).f126493i = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f96048s) {
            this.f96048s = false;
        } else {
            this.f96049t++;
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            gu guVar = (gu) d05.z.f207384a.a(context).a(gu.class);
            AppCompatActivity activity = guVar.getActivity();
            FinderMusicTopicUI finderMusicTopicUI = activity instanceof FinderMusicTopicUI ? (FinderMusicTopicUI) activity : null;
            guVar.B3("expose_count", finderMusicTopicUI != null ? finderMusicTopicUI.f96049t : 0);
        }
        super.onResume();
    }
}
