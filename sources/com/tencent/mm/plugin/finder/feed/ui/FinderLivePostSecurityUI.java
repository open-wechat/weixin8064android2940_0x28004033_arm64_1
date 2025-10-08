package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.HashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLivePostSecurityUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLivePostSecurityUI extends MMLiveFinderUI {
    public long B;
    public final IListener C;

    /* renamed from: s, reason: collision with root package name */
    public final String f103603s = "FinderLivePostSecurityUI";

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f103604t = oh5.h.a(new gb(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f103605u = oh5.h.a(new kb(this));

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f103606v = oh5.h.a(new fb(this));

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f103607w = oh5.h.a(new eb(this));

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f103608x = oh5.h.a(new db(this));

    /* renamed from: y, reason: collision with root package name */
    public final int f103609y = 10000;

    /* renamed from: z, reason: collision with root package name */
    public final int f103610z = 10001;
    public int A = -1;

    public FinderLivePostSecurityUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.C = new IListener<WebViewExWindowCloseEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSecurityUI$exWindowCloseEventIListener$1
            {
                this.__eventId = 1684674094;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewExWindowCloseEvent event = (WebViewExWindowCloseEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (!kotlin.jvm.internal.o.b(event.f52330g.f213809a, "next_continue_open_live")) {
                    return false;
                }
                FinderLivePostSecurityUI finderLivePostSecurityUI = this.f103611d;
                com.tencent.mm.sdk.platformtools.m2.j(finderLivePostSecurityUI.f103603s, "face verify success,and next", null);
                finderLivePostSecurityUI.setResult(-1);
                finderLivePostSecurityUI.finish();
                return false;
            }
        };
    }

    public static final void U6(FinderLivePostSecurityUI finderLivePostSecurityUI, String str) {
        finderLivePostSecurityUI.getClass();
        Intent intent = new Intent();
        if (md2.j4.f304079a.E()) {
            tw4.u7.makeText(finderLivePostSecurityUI.getContext(), "url: " + str, 0).show();
        }
        intent.putExtra("rawUrl", str);
        intent.putExtra("convertActivityFromTranslucent", true);
        intent.putExtra("forceHideShare", true);
        oq4.l.o(finderLivePostSecurityUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, finderLivePostSecurityUI.f103610z, true);
    }

    public static /* synthetic */ String X6(FinderLivePostSecurityUI finderLivePostSecurityUI, Boolean bool, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i16 & 2) != 0) {
            l16 = 0L;
        }
        return finderLivePostSecurityUI.V6(bool, l16);
    }

    public final String V6(Boolean bool, Long l16) {
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        int i16 = eVar != null ? ((LiveAnchorSlice) eVar.a(LiveAnchorSlice.class)).f110594h : 0;
        tb2.e eVar2 = qb2.nc.E;
        long j16 = eVar2 != null ? ((LiveAnchorSlice) eVar2.a(LiveAnchorSlice.class)).f110595i : 0L;
        try {
            lf0.g gVar = new lf0.g();
            gVar.h("finder_username", np2.c.e(this));
            gVar.o("entrance_type", i16);
            gVar.p("entrance_id", j16);
            if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                gVar.h("staytime", l16);
            }
            String string = gVar.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (Exception unused) {
            return "{}";
        }
    }

    public final HashMap W6(String str) {
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        int i16 = eVar != null ? ((LiveAnchorSlice) eVar.a(LiveAnchorSlice.class)).f110594h : 0;
        tb2.e eVar2 = qb2.nc.E;
        long j16 = eVar2 != null ? ((LiveAnchorSlice) eVar2.a(LiveAnchorSlice.class)).f110595i : 0L;
        HashMap map = new HashMap();
        map.put("page_id", str);
        map.put("fidner_username", np2.c.e(this));
        map.put("entrance_type", String.valueOf(i16));
        map.put("entrance_id", String.valueOf(j16));
        return map;
    }

    public final MMNeat7extView Y6() {
        return (MMNeat7extView) ((oh5.n) this.f103606v).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.axb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str = this.f103603s;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onActivityResult requestCode:" + i16 + " , resultCode:" + i17, null);
        if (i16 != this.f103609y) {
            if (i16 == this.f103610z) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).rf("161", V6(Boolean.TRUE, Long.valueOf(nt0.kc.c() - this.B)));
                return;
            }
            return;
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).rf("159", V6(Boolean.TRUE, Long.valueOf(nt0.kc.c() - this.B)));
        Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
        if (i17 != -1 || bundleExtra == null) {
            return;
        }
        String string = bundleExtra.getString("result_json");
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return;
        }
        int i18 = new lf0.g(string).getInt("code");
        com.tencent.mm.sdk.platformtools.m2.j(str, "onFaceVertifyResult, code:" + i18, null);
        if (i18 == 0) {
            setResult(-1);
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0200  */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r27) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSecurityUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        int i16 = this.A;
        if (i16 == 2) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).rf("157", V6(Boolean.TRUE, Long.valueOf(nt0.kc.c() - this.B)));
        } else if (i16 == 3) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).rf("158", V6(Boolean.TRUE, Long.valueOf(nt0.kc.c() - this.B)));
        } else if (i16 == 4) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).rf("160", V6(Boolean.TRUE, Long.valueOf(nt0.kc.c() - this.B)));
        }
        this.C.dead();
        super.onDestroy();
    }
}
