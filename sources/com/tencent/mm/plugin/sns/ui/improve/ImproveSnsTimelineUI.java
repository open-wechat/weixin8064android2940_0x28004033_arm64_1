package com.tencent.mm.plugin.sns.ui.improve;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.l;
import com.tencent.mm.plugin.sns.ui.improve.component.m;
import com.tencent.mm.plugin.sns.ui.improve.component.n;
import com.tencent.mm.plugin.sns.ui.improve.component.n1;
import com.tencent.mm.plugin.sns.ui.improve.component.q1;
import com.tencent.mm.plugin.sns.ui.improve.component.r;
import com.tencent.mm.plugin.sns.ui.improve.component.r1;
import com.tencent.mm.plugin.sns.ui.improve.component.s1;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.w1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.t3;
import dz0.w6;
import dz3.d0;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m42.g1;
import m42.v1;
import mq1.c;
import p55.d;
import ph5.z;
import pp2.f5;
import rg0.a2;
import rj2.p;
import tr3.f;
import tw4.a;
import w00.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/ImproveSnsTimelineUI;", "Lcom/tencent/mm/plugin/sns/ui/improve/ImproveSnsJankUI;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@a2
@a(32)
@d(0)
@c(scene = 1)
/* loaded from: classes4.dex */
public final class ImproveSnsTimelineUI extends ImproveSnsJankUI {

    /* renamed from: u */
    public static final /* synthetic */ int f158852u = 0;

    /* renamed from: t */
    public View f158853t;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        return R.layout.bl3;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        SnsMethodCalculate.markStartTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        Set setY0 = z.y0(new Class[]{ImproveHeaderUIC.class, ImproveMainUIC.class, ImproveUnreadUIC.class, r.class, m.class, q1.class, ImproveDataUIC.class, d0.class, ImproveInputUIC.class, n1.class, r1.class, n.class, s1.class, wy3.a.class, ImproveEventUIC.class, w1.class, f.class, fx3.a.class, l.class, ImproveObserverUIC.class});
        SnsMethodCalculate.markEndTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        return setY0;
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onCreate", null);
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("setupStatusBarTransparent", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        getWindow().getDecorView().setSystemUiVisibility(1280);
        SnsMethodCalculate.markEndTimeMs("setupStatusBarTransparent", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        SnsMethodCalculate.markStartTimeMs("fixActionBarStuff", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        this.f158853t = findViewById(R.id.ei);
        int i16 = nk.i(getContext(), -1);
        View view = this.f158853t;
        if (view != null) {
            view.setPadding(0, i16, 0, 0);
        }
        if (s35.m.f351716g) {
            s35.m.b(this).d(new vy3.d(this));
            getWindow().getDecorView().requestApplyInsets();
            s35.n.e(getWindow());
            SnsMethodCalculate.markEndTimeMs("fixActionBarStuff", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("fixActionBarStuff", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        }
        t3.f196665a.b(this);
        hideActionbarLine();
        setMMTitle(R.string.jg9);
        setActionbarColor(getContext().getResources().getColor(R.color.a9e));
        setNavigationbarColor(getContext().getResources().getColor(R.color.c));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        SnsMethodCalculate.markStartTimeMs("onCreateOptionsMenu", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        o.g(menu, "menu");
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        ((d0) d05.z.f207384a.a(this).a(d0.class)).G3();
        SnsMethodCalculate.markEndTimeMs("onCreateOptionsMenu", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        return zOnCreateOptionsMenu;
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        super.onDestroy();
        jx3.z zVar = jx3.z.f284578a;
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionManager");
        ((LinkedHashMap) jx3.z.f284579b).clear();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionManager");
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onDestroy", null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onNewIntent", null);
        super.onNewIntent(intent);
        if (intent == null) {
            SnsMethodCalculate.markEndTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("key_finder_bundle_info");
        if (bundleExtra != null) {
            Intent intent2 = new Intent();
            String string = bundleExtra.getString("key_context_id");
            intent2.putExtra("key_finder_post_local_id", bundleExtra.getLong("key_finder_post_local_id"));
            ((p) ((e) n0.c(e.class))).Db(intent);
            intent2.putExtra("KEY_POST_DIRECTLY_FROM_SNS", true);
            intent2.putExtra("key_finder_sns_post_within_30s", bundleExtra.getBoolean("key_finder_sns_post_within_30s", false));
            if (!x8.K0(string)) {
                intent2.putExtra("key_context_id", string);
            }
            ((f5) n0.c(f5.class)).getClass();
            a1 a1Var = a1.f11528a;
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            a1Var.y(context, intent2);
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        super.onPause();
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onPause", null);
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        super.onResume();
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onResume", null);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        super.onStart();
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onStart", null);
        g1 g1VarX0 = ((f2) ((w6) ((f5) n0.c(f5.class))).ke()).X0();
        if (g1VarX0 != null) {
            g1VarX0.n();
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        v1 v1VarN;
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        g1 g1VarX0 = ((f2) ((w6) ((f5) n0.c(f5.class))).ke()).X0();
        if (g1VarX0 != null && (v1VarN = g1VarX0.n()) != null) {
            v1VarN.f302403b.post(new m42.s1(v1VarN));
        }
        m2.j("MicroMsg.Improve.SnsTimelineUI", "hash:" + hashCode() + " onStop", null);
        super.onStop();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
        super.setActionbarColor(i16);
        View view = this.f158853t;
        if (view != null) {
            view.setBackgroundColor(getWindow().getStatusBarColor());
        }
        s35.n.e(getWindow());
        SnsMethodCalculate.markEndTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    }
}
