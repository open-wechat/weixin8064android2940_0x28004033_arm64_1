package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.media.SoundPool;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RingtoneResUpdateEvent;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Metadata;

@tw4.a(1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingMessageRingtoneUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "Lcom/tencent/mm/plugin/setting/ui/setting/i3;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class SettingMessageRingtoneUI extends BaseMvvmActivity implements i3 {

    /* renamed from: e, reason: collision with root package name */
    public Future f150850e;

    /* renamed from: f, reason: collision with root package name */
    public SoundPool f150851f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f150852g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f150853h = oh5.h.a(new p5(this));

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f150854i;

    /* renamed from: m, reason: collision with root package name */
    public Integer f150855m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f150856n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f150857o;

    /* renamed from: p, reason: collision with root package name */
    public final SettingMessageRingtoneUI$ringtoneResUpdateListener$1 f150858p;

    /* renamed from: q, reason: collision with root package name */
    public Ringtone f150859q;

    /* renamed from: r, reason: collision with root package name */
    public ho.k f150860r;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.setting.ui.setting.SettingMessageRingtoneUI$ringtoneResUpdateListener$1] */
    public SettingMessageRingtoneUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f150858p = new IListener<RingtoneResUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingMessageRingtoneUI$ringtoneResUpdateListener$1
            {
                this.__eventId = 1941428483;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RingtoneResUpdateEvent event = (RingtoneResUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingMessageRingtoneUI", "ringtone update res", null);
                ((rd5.t0) rd5.t0.f344539d).B(new o5(this.f150861d));
                return true;
            }
        };
    }

    public static final void L6(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        StringBuilder sb6 = new StringBuilder("finish ");
        ho.k kVar = settingMessageRingtoneUI.f150860r;
        sb6.append(kVar != null ? Integer.valueOf(kVar.f263486a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingMessageRingtoneUI", sb6.toString(), null);
        ho.k kVar2 = settingMessageRingtoneUI.f150860r;
        if (kVar2 != null) {
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("setting_notification");
            int i16 = kVar2.f263486a;
            if (r4VarH != null) {
                r4VarH.putInt("settings.ringtone.wechat", i16);
            }
            ed3.e.a(ho.b.k(i16));
        }
        settingMessageRingtoneUI.O6();
        settingMessageRingtoneUI.finish();
    }

    public final void M6() {
        if (kotlin.jvm.internal.o.b(this.f150857o, this.f150856n)) {
            finish();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        r1Var.g(getString(R.string.inc));
        r1Var.n(getString(R.string.f46433vq));
        r1Var.j(getString(R.string.f46319sg));
        r1Var.b(new h5(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i3
    public boolean N1(ho.k composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        Integer num = this.f150857o;
        return num != null && num.intValue() == composition.f263486a;
    }

    public final RecyclerView N6() {
        Object value = ((oh5.n) this.f150853h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void O6() {
        Integer num = this.f150857o;
        if (num == null || num.intValue() <= 0) {
            return;
        }
        int iIntValue = num.intValue();
        ArrayList arrayList = this.f150852g;
        if (iIntValue < arrayList.size()) {
            Object obj = arrayList.get(num.intValue());
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ho.k kVar = (ho.k) obj;
            List list = MMReportPreference.f151978e;
            ft4.f stateCenter = getStateCenter();
            if (stateCenter != null) {
                stateCenter.v(new tp3.y("select_view_ringtone_sound", kVar.f263487b));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clo;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iuj);
        setBackBtn(new i5(this));
        addTextOptionMenu(0, getContext().getString(R.string.f46412v5), new j5(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(0, false);
        hideActionbarLine();
        N6().setAdapter(new h3(this.f150852g, this));
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(getContext());
        wxLinearLayoutManager.Q(1);
        N6().setLayoutManager(wxLinearLayoutManager);
        RecyclerView recyclerViewN6 = N6();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c75.t0 t0Var = new c75.t0(context);
        t0Var.f20439c = c75.q.f20423d;
        t0Var.c(R.color.f36136vn);
        t0Var.b(R.color.a9e);
        t0Var.f20440d = t0Var.f20438b.getDimensionPixelSize(R.dimen.f36453bd);
        Resources resources = t0Var.f20438b;
        t0Var.f20442f = resources.getDimensionPixelSize(R.dimen.f36506cn);
        t0Var.f20441e = resources.getDimensionPixelSize(R.dimen.f36506cn);
        recyclerViewN6.N(t0Var.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingMessageRingtoneUI", "current ringtone:" + ho.b.l(), null);
        if (!com.tencent.mm.vfs.w6.k(ho.b.k(1))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingMessageRingtoneUI", "file no exits", null);
            alive();
            ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(96);
            this.f150854i = com.tencent.mm.ui.widget.dialog.r3.g(getContext(), getContext().getString(R.string.ggd), true, 3, new k5(this));
            rd5.u0 u0Var = rd5.t0.f344539d;
            l5 l5Var = new l5(this);
            rd5.t0 t0Var2 = (rd5.t0) u0Var;
            t0Var2.getClass();
            this.f150850e = t0Var2.z(l5Var, 15000L, false);
            ((rd5.t0) rd5.t0.f344539d).g(m5.f151802d);
        }
        O6();
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i3
    public void n6(ho.k composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        Integer num = this.f150856n;
        int i16 = composition.f263486a;
        if (num == null || num.intValue() != i16) {
            enableOptionMenu(0, true);
        }
        String strK = ho.b.k(i16);
        this.f150860r = composition;
        this.f150857o = Integer.valueOf(i16);
        Ringtone ringtone = this.f150859q;
        if (ringtone != null) {
            ringtone.stop();
        }
        Integer num2 = this.f150855m;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            SoundPool soundPool = this.f150851f;
            if (soundPool != null) {
                soundPool.stop(iIntValue);
            }
        }
        if (i16 == 0) {
            Ringtone ringtone2 = RingtoneManager.getRingtone(getContext(), RingtoneManager.getDefaultUri(2));
            this.f150859q = ringtone2;
            if (ringtone2 != null) {
                ringtone2.play();
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.d(strK);
        if (this.f150851f == null) {
            this.f150851f = new SoundPool.Builder().setMaxStreams(10).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(5).build()).build();
        }
        SoundPool soundPool2 = this.f150851f;
        if (soundPool2 != null) {
            soundPool2.load(com.tencent.mm.vfs.w6.i(strK, true), 1);
        }
        SoundPool soundPool3 = this.f150851f;
        if (soundPool3 != null) {
            soundPool3.setOnLoadCompleteListener(new n5(this, strK));
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i3
    public void notifyDataSetChanged() {
        androidx.recyclerview.widget.c2 adapter = N6().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        M6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ArrayList arrayList = this.f150852g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ho.k(0, getString(R.string.f46435vs)));
        arrayList2.add(new ho.k(1, getString(R.string.f48778ik2)));
        arrayList2.add(new ho.k(2, getString(R.string.ik8)));
        arrayList2.add(new ho.k(3, getString(R.string.ik7)));
        arrayList2.add(new ho.k(4, getString(R.string.f48781ik5)));
        arrayList2.add(new ho.k(5, getString(R.string.f48779ik3)));
        arrayList2.add(new ho.k(6, getString(R.string.f48780ik4)));
        arrayList2.add(new ho.k(7, getString(R.string.ik6)));
        arrayList.addAll(arrayList2);
        Integer numValueOf = Integer.valueOf(ho.b.l());
        this.f150856n = numValueOf;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            this.f150856n = 0;
        }
        this.f150857o = this.f150856n;
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Ringtone ringtone = this.f150859q;
        if (ringtone != null) {
            ringtone.stop();
        }
        SoundPool soundPool = this.f150851f;
        if (soundPool != null) {
            soundPool.release();
        }
        super.onDestroy();
        dead();
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        List list = MMReportPreference.f151978e;
        set.addAll(MMReportPreference.f151978e);
    }
}
