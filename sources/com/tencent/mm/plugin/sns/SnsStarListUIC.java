package com.tencent.mm.plugin.sns;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.mmdata.rpt.SnsUserBehaviourInfoStruct;
import com.tencent.mm.plugin.sns.data.SnsCmdList;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.LoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import dl.hk;
import fy3.w;
import gx3.y0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.g;
import oh5.h;
import oh5.n;
import oy1.e;
import pq3.e4;
import pq3.f4;
import pq3.h4;
import pq3.i4;
import tw4.u7;

/* loaded from: classes4.dex */
public final class SnsStarListUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final g f152789d;

    /* renamed from: e, reason: collision with root package name */
    public final LoadingMoreView f152790e;

    /* renamed from: f, reason: collision with root package name */
    public w f152791f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f152792g;

    /* renamed from: h, reason: collision with root package name */
    public String f152793h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f152794i;

    /* renamed from: m, reason: collision with root package name */
    public int f152795m;

    /* renamed from: n, reason: collision with root package name */
    public int f152796n;

    /* renamed from: o, reason: collision with root package name */
    public d6 f152797o;

    /* renamed from: p, reason: collision with root package name */
    public String f152798p;

    /* renamed from: q, reason: collision with root package name */
    public final SnsCmdList f152799q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f152800r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f152801s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f152802t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsStarListUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f152789d = h.a(new i4(this));
        this.f152790e = new LoadingMoreView(activity);
        this.f152793h = "";
        this.f152798p = "";
        this.f152799q = new SnsCmdList();
        final b0 b0Var = b0.f50648d;
        this.f152801s = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.SnsStarListUIC$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.SnsStarListUIC$musicPlayerListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.MusicPlayerEvent r6 = (com.tencent.mm.autogen.events.MusicPlayerEvent) r6
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r6, r2)
                    dl.ik r6 = r6.f51857g
                    int r6 = r6.f213155a
                    com.tencent.mm.plugin.sns.SnsStarListUIC r2 = r5.f152805d
                    if (r6 == 0) goto L4d
                    r3 = 1
                    if (r6 == r3) goto L4d
                    r3 = 2
                    if (r6 == r3) goto L4d
                    r3 = 3
                    if (r6 == r3) goto L4d
                    r3 = 4
                    if (r6 == r3) goto L29
                    r3 = 7
                    if (r6 == r3) goto L4d
                    goto L56
                L29:
                    java.lang.String r6 = "MicroMsg.SnsStarListUIC"
                    java.lang.String r3 = "musicPlayerListener error"
                    r4 = 0
                    com.tencent.mm.sdk.platformtools.m2.j(r6, r3, r4)
                    fy3.w r6 = com.tencent.mm.plugin.sns.SnsStarListUIC.D3(r2)
                    if (r6 == 0) goto L3b
                    r6.notifyDataSetChanged()
                L3b:
                    androidx.appcompat.app.AppCompatActivity r6 = r2
                    r3 = 2131772256(0x7f104360, float:1.9175866E38)
                    java.lang.String r6 = r6.getString(r3)
                    java.lang.String r3 = "getString(...)"
                    kotlin.jvm.internal.o.f(r6, r3)
                    com.tencent.mm.plugin.sns.SnsStarListUIC.F3(r2, r6)
                    goto L56
                L4d:
                    fy3.w r6 = com.tencent.mm.plugin.sns.SnsStarListUIC.D3(r2)
                    if (r6 == 0) goto L56
                    r6.notifyDataSetChanged()
                L56:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r6 = 0
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.SnsStarListUIC$musicPlayerListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f152802t = new IListener<MusicCheckErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.SnsStarListUIC$musicCheckErrorListener$1
            {
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListUIC$musicCheckErrorListener$1");
                MusicCheckErrorEvent event = (MusicCheckErrorEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListUIC$musicCheckErrorListener$1");
                o.g(event, "event");
                m2.j("MicroMsg.SnsStarListUIC", "musicCheckErrorListener check error", null);
                hk hkVar = event.f51856g;
                if (hkVar.f213042a == 0) {
                    m2.e("MicroMsg.SnsStarListUIC", "musicCheckErrorListener, must has error.", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListUIC$musicCheckErrorListener$1");
                } else {
                    String string = !x8.K0(hkVar.f213043b) ? hkVar.f213043b : activity.getString(R.string.h4e);
                    o.d(string);
                    SnsStarListUIC.F3(this, string);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListUIC$musicCheckErrorListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListUIC$musicCheckErrorListener$1");
                return false;
            }
        };
    }

    public static final /* synthetic */ String B3(SnsStarListUIC snsStarListUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getAlbumSessionId$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        String str = snsStarListUIC.f152798p;
        SnsMethodCalculate.markEndTimeMs("access$getAlbumSessionId$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        return str;
    }

    public static final /* synthetic */ ListView C3(SnsStarListUIC snsStarListUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getSnsSlotLv", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        ListView listViewG3 = snsStarListUIC.G3();
        SnsMethodCalculate.markEndTimeMs("access$getSnsSlotLv", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        return listViewG3;
    }

    public static final /* synthetic */ w D3(SnsStarListUIC snsStarListUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getStarListAdapter$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        w wVar = snsStarListUIC.f152791f;
        SnsMethodCalculate.markEndTimeMs("access$getStarListAdapter$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        return wVar;
    }

    public static final /* synthetic */ String E3(SnsStarListUIC snsStarListUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getUserName$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        String str = snsStarListUIC.f152793h;
        SnsMethodCalculate.markEndTimeMs("access$getUserName$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        return str;
    }

    public static final void F3(SnsStarListUIC snsStarListUIC, String str) {
        SnsMethodCalculate.markStartTimeMs("access$processPlayError", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        snsStarListUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("processPlayError", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        u7.g(snsStarListUIC.getActivity(), str);
        SnsMethodCalculate.markEndTimeMs("processPlayError", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markEndTimeMs("access$processPlayError", "com.tencent.mm.plugin.sns.SnsStarListUIC");
    }

    public final ListView G3() {
        SnsMethodCalculate.markStartTimeMs("getSnsSlotLv", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        Object value = ((n) this.f152789d).getValue();
        o.f(value, "getValue(...)");
        ListView listView = (ListView) value;
        SnsMethodCalculate.markEndTimeMs("getSnsSlotLv", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        return listView;
    }

    public final Object I3(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("showEndFooterView", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        o0 o0Var = p1.f293214a;
        Object objG = l.g(kotlinx.coroutines.internal.b0.f293133a, new h4(this, null), continuation);
        SnsMethodCalculate.markEndTimeMs("showEndFooterView", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        return objG;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 1) {
            m2.j("MicroMsg.SnsStarListUIC", "from gallery return in list UI", null);
            SnsCmdList snsCmdList = intent != null ? (SnsCmdList) intent.getParcelableExtra("sns_cmd_list") : null;
            SnsMethodCalculate.markStartTimeMs("updateCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            if (snsCmdList == null) {
                SnsMethodCalculate.markEndTimeMs("updateCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            } else {
                List<Integer> listC = snsCmdList.c();
                o.d(listC);
                boolean z16 = !listC.isEmpty();
                SnsCmdList snsCmdList2 = this.f152799q;
                if (z16) {
                    List listC2 = snsCmdList2.c();
                    for (Integer num : listC) {
                        LinkedList linkedList = (LinkedList) listC2;
                        if (!linkedList.contains(num)) {
                            linkedList.add(num);
                        }
                    }
                }
                List<Integer> listB = snsCmdList.b();
                o.d(listB);
                if (true ^ listB.isEmpty()) {
                    List listB2 = snsCmdList2.b();
                    for (Integer num2 : listB) {
                        LinkedList linkedList2 = (LinkedList) listB2;
                        if (!linkedList2.contains(num2)) {
                            linkedList2.add(num2);
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("updateCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.SnsStarListUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        String stringExtra = getIntent().getStringExtra("KEY_USER_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f152793h = stringExtra;
        this.f152794i = getIntent().getBooleanExtra("KEY_IS_SELF", false);
        String stringExtra2 = getIntent().getStringExtra("INTENT_ALBUM_COMMENT_SESSION_ID");
        this.f152798p = stringExtra2 != null ? stringExtra2 : "";
        this.f152795m = getIntent().getIntExtra("KEY_SNS_SOURCE", 0);
        this.f152797o = l4.Jc();
        this.f152792g = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_moments_interaction_enabled_v2, true);
        this.f152791f = new w(this.f152792g, new e4(this), getActivity(), this.f152793h);
        G3().setAdapter((ListAdapter) this.f152791f);
        G3().addFooterView(this.f152790e);
        G3().setOnScrollListener(new f4(this));
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.SnsStarListUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        l4.Jc().b(this.f152793h);
        y0 y0Var = y0.f256936a;
        String albumSessionId = this.f152798p;
        SnsMethodCalculate.markStartTimeMs("doReport", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        o.g(albumSessionId, "albumSessionId");
        y0.f256939d.f57851e = l0.f155111l0.B().f57851e;
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct = y0.f256939d;
        snsUserBehaviourInfoStruct.f57872z = 2L;
        snsUserBehaviourInfoStruct.A = snsUserBehaviourInfoStruct.b("albumSessionid", albumSessionId, true);
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct2 = y0.f256939d;
        ArrayList arrayList = y0.f256937b;
        snsUserBehaviourInfoStruct2.f57854h = arrayList.size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct3 = y0.f256939d;
        ArrayList arrayList2 = y0.f256938c;
        snsUserBehaviourInfoStruct3.f57855i = arrayList2.size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct4 = y0.f256939d;
        snsUserBehaviourInfoStruct4.f57866t = snsUserBehaviourInfoStruct4.b("AlbumClickFeedListStr", x8.c1(arrayList2, "|"), true);
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct5 = y0.f256939d;
        snsUserBehaviourInfoStruct5.f57856j = y0.f256945j;
        ArrayList arrayList3 = y0.f256940e;
        snsUserBehaviourInfoStruct5.f57859m = arrayList3.size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct6 = y0.f256939d;
        ArrayList arrayList4 = y0.f256941f;
        snsUserBehaviourInfoStruct6.f57860n = arrayList4.size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct7 = y0.f256939d;
        snsUserBehaviourInfoStruct7.f57861o = y0.f256947l;
        ArrayList arrayList5 = y0.f256942g;
        snsUserBehaviourInfoStruct7.f57862p = arrayList5.size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct8 = y0.f256939d;
        ArrayList arrayList6 = y0.f256943h;
        snsUserBehaviourInfoStruct8.f57863q = arrayList6.size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct9 = y0.f256939d;
        long j16 = y0.f256949n;
        snsUserBehaviourInfoStruct9.f57864r = j16;
        snsUserBehaviourInfoStruct9.f57865s = y0.f256945j + y0.f256947l + j16;
        snsUserBehaviourInfoStruct9.k();
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
        arrayList4.clear();
        arrayList5.clear();
        arrayList6.clear();
        y0.f256944i = 0L;
        y0.f256945j = 0L;
        y0.f256946k = 0L;
        y0.f256947l = 0L;
        y0.f256948m = 0L;
        y0.f256949n = 0L;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        y0.f256939d = new SnsUserBehaviourInfoStruct();
        SnsMethodCalculate.markEndTimeMs("doReport", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.SnsStarListUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        super.onPause();
        this.f152802t.dead();
        this.f152801s.dead();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.SnsStarListUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        this.f152801s.alive();
        this.f152802t.alive();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.SnsStarListUIC");
    }
}
