package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusCardFeedItemScrollEvent;
import com.tencent.mm.autogen.events.StatusExpandMiniCardEvent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusStrengthenHistory;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.qg;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/dd", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextStatusOtherTopicFriendsActivity extends MMSecDataActivity {

    /* renamed from: y, reason: collision with root package name */
    public static final dd f163719y = new dd(null);

    /* renamed from: g, reason: collision with root package name */
    public int f163722g;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f163727o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f163728p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f163729q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f163730r;

    /* renamed from: s, reason: collision with root package name */
    public MvvmList f163731s;

    /* renamed from: t, reason: collision with root package name */
    public long f163732t;

    /* renamed from: u, reason: collision with root package name */
    public final TextStatusOtherTopicFriendsActivity$cardFeedScrollListener$1 f163733u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f163734v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f163735w;

    /* renamed from: x, reason: collision with root package name */
    public final di5.a f163736x;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f163720e = oh5.h.a(new yd(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f163721f = oh5.h.a(new xd(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f163723h = oh5.h.a(new zd(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f163724i = oh5.h.a(new wd(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f163725m = oh5.h.a(new gd(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f163726n = oh5.h.a(new kd(this));

    /* JADX WARN: Type inference failed for: r1v7, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity$cardFeedScrollListener$1] */
    public TextStatusOtherTopicFriendsActivity() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f163727o = new IListener<StatusExpandMiniCardEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity$expandCallback$1
            {
                this.__eventId = -786997033;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ArrayList arrayList;
                StatusExpandMiniCardEvent event = (StatusExpandMiniCardEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = event.f52204g.f214130a;
                TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity = this.f163738d;
                MvvmList mvvmList = textStatusOtherTopicFriendsActivity.f163731s;
                if (mvvmList != null && (arrayList = mvvmList.f143239o) != null) {
                    kotlin.jvm.internal.o.d(str);
                    try {
                        if (!wk5.n0.K(str)) {
                            new jd(textStatusOtherTopicFriendsActivity, str, arrayList).run();
                        }
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.TextStatusOtherTopicFriendsActivity", th6, "handleMiniCardExpand Error", new Object[0]);
                    }
                }
                return false;
            }
        };
        this.f163728p = oh5.h.a(new md(this));
        this.f163729q = oh5.h.a(new ae(this));
        this.f163730r = oh5.h.a(new ld(this));
        this.f163733u = new IListener<StatusCardFeedItemScrollEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity$cardFeedScrollListener$1
            {
                this.__eventId = 484873098;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusCardFeedItemScrollEvent event = (StatusCardFeedItemScrollEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = event.f52203g.f214024a;
                TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity = this.f163737d;
                id idVar = new id(textStatusOtherTopicFriendsActivity, str);
                dd ddVar = TextStatusOtherTopicFriendsActivity.f163719y;
                textStatusOtherTopicFriendsActivity.getClass();
                idVar.run();
                return false;
            }
        };
        this.f163734v = true;
        this.f163736x = new nd(this);
    }

    public static final void L6(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity, long j16) {
        textStatusOtherTopicFriendsActivity.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusOtherTopicFriendsActivity", "goToSetTextStatus: ", null);
        s44.d1 d1Var = new s44.d1();
        d1Var.f218985i = j16;
        s44.k1.f351836a.c(textStatusOtherTopicFriendsActivity.getContext(), d1Var, 1001);
    }

    public final WxRecyclerView M6() {
        Object value = ((oh5.n) this.f163720e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final int N6() {
        return ((Number) ((oh5.n) this.f163723h).getValue()).intValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.czy;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1) {
            if (i16 == 1001) {
                if (!s44.r1.k()) {
                    finish();
                }
                this.f163735w = true;
            } else if (i16 == 1002 && s44.r1.h()) {
                if (intent != null ? intent.getBooleanExtra("VALUE_EXIT_HAS_GO_EDIT", false) : false) {
                    this.f163735w = true;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.tencent.mm.plugin.mvvmlist.MvvmList, com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity$onCreate$dataList$1] */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        IListener iListener;
        super.onCreate(bundle);
        alive();
        if (s44.r1.h() && (iListener = this.f163727o) != null) {
            iListener.alive();
        }
        this.f163732t = nt0.kc.c();
        setBackBtn(new od(this));
        setActionbarColor(getResources().getColor(R.color.aaw));
        setNavigationbarColor(getResources().getColor(R.color.aaw));
        setMMTitle(R.string.f49120jx1);
        u44.d dVar = u44.d.f369898a;
        if (dVar.a()) {
            setActionbarColor(is4.a.d(getContext(), R.color.f35331b));
            addIconOptionMenu(0, R.raw.icons_outlined_more, new pd(this));
        } else {
            addTextOptionMenu(0, getResources().getString(R.string.f49119jx0), new qd(this), null, com.tencent.mm.ui.xa.BLUE_TEXT_MEDIUM);
        }
        String stringExtra = getIntent().getStringExtra("exclude_topic_id");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(this).a(cb.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        cb cbVar = (cb) c1VarA;
        M6().setLayoutManager(new LinearLayoutManager(this, 1, false));
        final x54.n nVar = new x54.n(this, stringExtra, N6(), ((Number) ((oh5.n) this.f163724i).getValue()).longValue(), ((Number) ((oh5.n) this.f163725m).getValue()).intValue(), ((Boolean) ((oh5.n) this.f163726n).getValue()).booleanValue());
        final pb3.n0 n0Var = new pb3.n0();
        ?? r16 = new MvvmList<c64.g>(nVar, this, n0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity$onCreate$dataList$1
            {
                us4.i iVar = null;
                List list = null;
                int i16 = 24;
                kotlin.jvm.internal.i iVar2 = null;
            }
        };
        this.f163731s = r16;
        r16.f143245u.observe(this, new sd(r16, this));
        final int iN6 = N6();
        td tdVar = new td(r16, new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type != -3 ? type != -2 ? type != 2 ? type != 3 ? s44.r1.h() ? new com.tencent.mm.plugin.textstatus.convert.topic.q(iN6, this.this$0) : new com.tencent.mm.plugin.textstatus.convert.topic.p0(iN6) : new com.tencent.mm.plugin.textstatus.convert.topic.b0() : new com.tencent.mm.plugin.textstatus.convert.topic.e0() : new com.tencent.mm.plugin.textstatus.convert.topic.c(this.this$0.f163736x) : new g54.a();
            }
        });
        cbVar.f163853f = tdVar;
        tdVar.setHasStableIds(true);
        M6().setAdapter(cbVar.f163853f);
        M6().setAnimation(null);
        androidx.recyclerview.widget.k2 itemAnimator = M6().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        M6().setItemAnimator(null);
        boolean zA = dVar.a();
        oh5.g gVar = this.f163721f;
        if (zA) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((RelativeLayout) value).setBackgroundColor(getResources().getColor(R.color.f35331b));
        } else {
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((RelativeLayout) value2).setBackgroundColor(getResources().getColor(R.color.aaw));
        }
        M6().setBackgroundColor(getResources().getColor(R.color.aaw));
        if (s44.r1.h()) {
            boolean z16 = qy1.d.g().c(new RepairerConfigTextStatusStrengthenHistory()) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopicExptConfig", "getTopicStrengthHistoryEntrance >> " + z16, null);
            int i16 = z16 ? 2 : 0;
            com.tencent.mm.plugin.textstatus.convert.topic.y yVar = new com.tencent.mm.plugin.textstatus.convert.topic.y(i16, 4);
            yVar.f163463g = new ed(this);
            yVar.f163464h = new fd(this);
            M6().N(yVar);
            M6().P(new com.tencent.mm.plugin.textstatus.convert.topic.a0(this, M6(), i16));
        }
        int iB = (((qg.a(this).f196354a - (is4.a.b(this, 24) * 2)) - is4.a.b(this, 32)) - is4.a.b(this, 24)) / (is4.a.b(this, 8) + is4.a.b(this, 32));
        ((zc) zVar.a(this).a(zc.class)).getClass();
        jf jfVar = (jf) component(jf.class);
        WxRecyclerView wxRecyclerViewM6 = M6();
        jfVar.getClass();
        jfVar.f164097e = wxRecyclerViewM6;
        wxRecyclerViewM6.setOnTouchListener(new Cif(jfVar));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.TextStatusOtherTopicFriendsActivity)).sd(this, qq1.a.TextState);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        IListener iListener;
        f64.o.h(f64.o.f226133a, 9L, null, 0, null, null, null, 0, nt0.kc.c() - this.f163732t, 0L, null, null, null, null, null, 16254, null);
        super.onDestroy();
        dead();
        if (s44.r1.h() && (iListener = this.f163727o) != null) {
            iListener.dead();
        }
        l3 l3Var = TextStatusCardFeedsActivity.f163539p;
        TextStatusCardFeedsActivity.f163540q.clear();
        t54.d0 d0Var = t54.e0.f361620c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopicSelfItemHelper", "clearCache", null);
        t54.e0.f361623f.clear();
        t54.e0.f361622e.clear();
        t54.e0.f361624g = "";
        if (s44.r1.h()) {
            HashSet hashSet = (HashSet) ((pc) d05.z.f207384a.a(this).a(pc.class)).f164245d;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((s44.n0) it.next()).d();
            }
            hashSet.clear();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (s44.r1.h()) {
            if (this.f163735w) {
                ah0.v.N("MicroMsg.TextStatus.TextStatusOtherTopicFriendsActivity", new vd(this));
                this.f163735w = false;
                return;
            }
            return;
        }
        if (!this.f163734v) {
            ah0.v.N("MicroMsg.TextStatus.TextStatusOtherTopicFriendsActivity", new ud(this));
        }
        if (this.f163734v) {
            this.f163734v = false;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(zc.class);
        set.add(cb.class);
        set.add(z1.class);
        set.add(f64.p.class);
        set.add(jf.class);
        set.add(lc.class);
        set.add(pc.class);
    }
}
