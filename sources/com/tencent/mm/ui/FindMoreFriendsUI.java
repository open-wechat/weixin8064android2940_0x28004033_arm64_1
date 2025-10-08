package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.autogen.events.FindMoreFriendEntryRedDotEvent;
import com.tencent.mm.autogen.events.GameLifeStorageNotifyEvent;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import com.tencent.mm.autogen.events.GetEntranceStateEvent;
import com.tencent.mm.autogen.events.JDSysMsgNotifyEvent;
import com.tencent.mm.autogen.events.LbsroomLogicEvent;
import com.tencent.mm.autogen.events.NotifyPreferenceBindViewEvent;
import com.tencent.mm.autogen.events.OnSearchSearchBoxCtrlInfoChangedEvent;
import com.tencent.mm.autogen.events.QueryGameMessageEvent;
import com.tencent.mm.autogen.events.SearchSysMsgNotifyEvent;
import com.tencent.mm.autogen.events.SendEntranceStateEvent;
import com.tencent.mm.autogen.events.ShakeCardMsgNotifyEvent;
import com.tencent.mm.autogen.events.ShakeMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.StatusNotifyFunctionEvent;
import com.tencent.mm.autogen.events.UnreadChangeEvent;
import com.tencent.mm.autogen.events.UpdateFindEntryEvent;
import com.tencent.mm.autogen.events.UpdateTopStoryReportSessionIdEvent;
import com.tencent.mm.autogen.events.WebSearchConfigEvent;
import com.tencent.mm.autogen.mmdata.rpt.DiscoverFinderClickStruct;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI;
import com.tencent.mm.plugin.finder.storage.FinderConfigXLabData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.g80;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.r70;
import com.tencent.mm.plugin.finder.ui.FinderKitUI;
import com.tencent.mm.plugin.finder.ui.FinderSelfUI;
import com.tencent.mm.plugin.game.ui.GameDebugView;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.sns.ui.SnsSettingUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.event.IListenerMStorage;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.websearch.WebSearchTipPreference;
import dl.e00;
import dl.fp;
import dl.wl;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a46;
import wq4.f96;
import wq4.jp1;
import wq4.kq2;
import wq4.kr2;
import wq4.kz1;
import wq4.lk2;
import wq4.m70;
import wq4.n50;
import wq4.nk2;
import wq4.ps;
import wq4.rz3;
import wq4.tz3;
import wq4.uu5;
import wq4.uz3;
import wq4.z43;
import x52.nl;

/* loaded from: classes9.dex */
public class FindMoreFriendsUI extends AbstractTabChildPreference implements ht4.o0, ht4.x0, nt0.h8, nt0.i8 {
    public static final List K1 = Arrays.asList("jd_market_entrance", "find_friends_by_finder", "find_friends_by_finder_live", "find_friends_by_ting", "find_friends_by_ting_play_state", "find_friends_by_finder_live_above_look", "find_friends_by_look", "find_friends_by_near_v3", "find_live_friends_by_near", "find_friends_by_shake", "more_tab_game_recommend");
    public b15.k A1;
    public androidx.lifecycle.k0 B1;
    public androidx.lifecycle.k0 C1;
    public androidx.lifecycle.k0 D1;
    public boolean E1;
    public b15.h F1;
    public final String G1;
    public final Random H1;
    public boolean I1;
    public boolean J1;
    public int N;
    public long P;
    public int Q;
    public long R;
    public int S;
    public View T;
    public final IListener V;
    public final ht4.o0 W;
    public final IListener X;
    public final IListener Y;
    public final IListener Z;

    /* renamed from: l1 */
    public final IListener f185053l1;

    /* renamed from: p0 */
    public final IListenerMStorage f185054p0;

    /* renamed from: p1 */
    public String f185055p1;

    /* renamed from: q1 */
    public v5 f185056q1;

    /* renamed from: r1 */
    public final r53.o3 f185057r1;

    /* renamed from: s */
    public long f185058s;

    /* renamed from: s1 */
    public final v55.d1 f185059s1;

    /* renamed from: t1 */
    public final IListener f185061t1;

    /* renamed from: u1 */
    public final IListener f185063u1;

    /* renamed from: v1 */
    public final d30.l0 f185065v1;

    /* renamed from: w */
    public com.tencent.mm.ui.base.preference.h0 f185066w;

    /* renamed from: w1 */
    public long f185067w1;

    /* renamed from: x0 */
    public final IListenerMStorage f185069x0;

    /* renamed from: x1 */
    public boolean f185070x1;

    /* renamed from: y0 */
    public final IListenerMStorage f185072y0;

    /* renamed from: y1 */
    public boolean f185073y1;

    /* renamed from: z1 */
    public b15.q f185075z1;

    /* renamed from: t */
    public final eh0.e f185060t = new eh0.e();

    /* renamed from: u */
    public final b6 f185062u = new b6(this);

    /* renamed from: v */
    public final x5 f185064v = new x5(this);

    /* renamed from: x */
    public String f185068x = "";

    /* renamed from: y */
    public int f185071y = 0;

    /* renamed from: z */
    public String f185074z = null;
    public String A = null;
    public String B = null;
    public String C = null;
    public boolean D = false;
    public boolean E = true;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public int f185052J = 0;
    public long K = 0;
    public boolean L = false;
    public AbsListView.OnScrollListener M = null;
    public final com.tencent.mm.sdk.platformtools.q3 U = new q4(this, Looper.getMainLooper());

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$10 */
    public class AnonymousClass10 extends IListener<ShakeCardMsgNotifyEvent> {
        public AnonymousClass10(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -994942154;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (!(((ShakeCardMsgNotifyEvent) iEvent) instanceof ShakeCardMsgNotifyEvent)) {
                return false;
            }
            List list = FindMoreFriendsUI.K1;
            FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
            findMoreFriendsUI.e1();
            findMoreFriendsUI.f185066w.notifyDataSetChanged();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$17 */
    public class AnonymousClass17 extends IListener<WebSearchConfigEvent> {
        public AnonymousClass17(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1764466964;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            FindMoreFriendsUI.this.getContentView().post(new o4(this));
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$18 */
    /* loaded from: classes6.dex */
    public class AnonymousClass18 extends IListener<GetEntranceStateEvent> {
        public AnonymousClass18(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1188553307;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ((GetEntranceStateEvent) iEvent).f51739g.f214241a = FindMoreFriendsUI.this.F;
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$2 */
    public class AnonymousClass2 extends IListener<SearchSysMsgNotifyEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1507664325;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            List list = FindMoreFriendsUI.K1;
            FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
            findMoreFriendsUI.d1();
            findMoreFriendsUI.f0();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$4 */
    /* loaded from: classes7.dex */
    public class AnonymousClass4 extends IListener<StatusNotifyFunctionEvent> {
        public AnonymousClass4(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1510396759;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            StatusNotifyFunctionEvent statusNotifyFunctionEvent = (StatusNotifyFunctionEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "mark sns read %d", Integer.valueOf(statusNotifyFunctionEvent.f52208g.f214507a));
            if (statusNotifyFunctionEvent.f52208g.f214507a != 9) {
                return true;
            }
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new n5(this));
            return true;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$5 */
    public class AnonymousClass5 extends IListener<JDSysMsgNotifyEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1450669203;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            qp4.q qVarA = qp4.r.a();
            FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
            if (qVarA != null) {
                String strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ba().f162234a;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strYa)) {
                    strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().ya();
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                String str = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca().f162238b;
                List list = FindMoreFriendsUI.K1;
                g0Var.c(11178, strYa, str, Integer.valueOf(findMoreFriendsUI.n0()));
            }
            List list2 = FindMoreFriendsUI.K1;
            findMoreFriendsUI.f1(true);
            findMoreFriendsUI.f185066w.notifyDataSetChanged();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$6 */
    public class AnonymousClass6 extends IListener<DynamicConfigUpdatedEvent> {
        public AnonymousClass6(androidx.lifecycle.y yVar, int i16) {
            super(yVar, i16);
            this.__eventId = -443124368;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "dynamic config file change", null);
            FindMoreFriendsUI.this.U.sendEmptyMessage(1);
            return true;
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$7 */
    public class AnonymousClass7 extends IListenerMStorage {
        public AnonymousClass7() {
        }

        @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
        public void d(IEvent iEvent) {
            if (iEvent instanceof GameMessageStorageNotifyEvent) {
                FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                if (findMoreFriendsUI.f185064v.a()) {
                    return;
                }
                FindMoreFriendsUI.b0(findMoreFriendsUI, true, false);
                findMoreFriendsUI.f185066w.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$8 */
    public class AnonymousClass8 extends IListenerMStorage {
        public AnonymousClass8() {
        }

        @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
        public void d(IEvent iEvent) {
            if (iEvent instanceof GameLifeStorageNotifyEvent) {
                FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                if (findMoreFriendsUI.f185064v.b()) {
                    return;
                }
                FindMoreFriendsUI.b0(findMoreFriendsUI, true, true);
                findMoreFriendsUI.f185066w.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.FindMoreFriendsUI$9 */
    public class AnonymousClass9 extends IListenerMStorage {
        public AnonymousClass9() {
        }

        @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
        public void d(IEvent iEvent) {
            if (iEvent instanceof ShakeMessageStorageNotifyEvent) {
                List list = FindMoreFriendsUI.K1;
                FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                findMoreFriendsUI.e1();
                findMoreFriendsUI.f185066w.notifyDataSetChanged();
            }
        }
    }

    public FindMoreFriendsUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.V = new IListener<SearchSysMsgNotifyEvent>(b0Var) { // from class: com.tencent.mm.ui.FindMoreFriendsUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1507664325;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                List list = FindMoreFriendsUI.K1;
                FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                findMoreFriendsUI.d1();
                findMoreFriendsUI.f0();
                return false;
            }
        };
        this.W = new m5(this);
        this.X = new AnonymousClass4(b0Var2);
        this.Y = new IListener<JDSysMsgNotifyEvent>(b0Var2) { // from class: com.tencent.mm.ui.FindMoreFriendsUI.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1450669203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                qp4.q qVarA = qp4.r.a();
                FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                if (qVarA != null) {
                    String strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ba().f162234a;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strYa)) {
                        strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().ya();
                    }
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    String str = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca().f162238b;
                    List list = FindMoreFriendsUI.K1;
                    g0Var.c(11178, strYa, str, Integer.valueOf(findMoreFriendsUI.n0()));
                }
                List list2 = FindMoreFriendsUI.K1;
                findMoreFriendsUI.f1(true);
                findMoreFriendsUI.f185066w.notifyDataSetChanged();
                return true;
            }
        };
        this.Z = new IListener<DynamicConfigUpdatedEvent>(b0Var2, 1) { // from class: com.tencent.mm.ui.FindMoreFriendsUI.6
            public AnonymousClass6(androidx.lifecycle.y b0Var2, int i16) {
                super(b0Var2, i16);
                this.__eventId = -443124368;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "dynamic config file change", null);
                FindMoreFriendsUI.this.U.sendEmptyMessage(1);
                return true;
            }
        };
        this.f185054p0 = new IListenerMStorage() { // from class: com.tencent.mm.ui.FindMoreFriendsUI.7
            public AnonymousClass7() {
            }

            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof GameMessageStorageNotifyEvent) {
                    FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                    if (findMoreFriendsUI.f185064v.a()) {
                        return;
                    }
                    FindMoreFriendsUI.b0(findMoreFriendsUI, true, false);
                    findMoreFriendsUI.f185066w.notifyDataSetChanged();
                }
            }
        };
        this.f185069x0 = new IListenerMStorage() { // from class: com.tencent.mm.ui.FindMoreFriendsUI.8
            public AnonymousClass8() {
            }

            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof GameLifeStorageNotifyEvent) {
                    FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                    if (findMoreFriendsUI.f185064v.b()) {
                        return;
                    }
                    FindMoreFriendsUI.b0(findMoreFriendsUI, true, true);
                    findMoreFriendsUI.f185066w.notifyDataSetChanged();
                }
            }
        };
        this.f185072y0 = new IListenerMStorage() { // from class: com.tencent.mm.ui.FindMoreFriendsUI.9
            public AnonymousClass9() {
            }

            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof ShakeMessageStorageNotifyEvent) {
                    List list = FindMoreFriendsUI.K1;
                    FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                    findMoreFriendsUI.e1();
                    findMoreFriendsUI.f185066w.notifyDataSetChanged();
                }
            }
        };
        this.f185053l1 = new IListener<ShakeCardMsgNotifyEvent>(b0Var2) { // from class: com.tencent.mm.ui.FindMoreFriendsUI.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -994942154;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!(((ShakeCardMsgNotifyEvent) iEvent) instanceof ShakeCardMsgNotifyEvent)) {
                    return false;
                }
                List list = FindMoreFriendsUI.K1;
                FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
                findMoreFriendsUI.e1();
                findMoreFriendsUI.f185066w.notifyDataSetChanged();
                return false;
            }
        };
        this.f185056q1 = v5.TYPE_NONE;
        this.f185057r1 = new j4(this);
        this.f185059s1 = new l4(this);
        this.f185061t1 = new AnonymousClass17(b0Var2);
        this.f185063u1 = new IListener<GetEntranceStateEvent>(b0Var2) { // from class: com.tencent.mm.ui.FindMoreFriendsUI.18
            public AnonymousClass18(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1188553307;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ((GetEntranceStateEvent) iEvent).f51739g.f214241a = FindMoreFriendsUI.this.F;
                return false;
            }
        };
        this.f185065v1 = new u4(this);
        this.f185067w1 = 0L;
        this.f185070x1 = false;
        this.f185073y1 = false;
        this.f185075z1 = null;
        this.A1 = null;
        this.B1 = null;
        this.C1 = null;
        this.D1 = null;
        this.E1 = false;
        this.F1 = null;
        this.G1 = "find_friends_by_finder";
        this.H1 = new Random();
        this.I1 = false;
        this.J1 = false;
    }

    public static void b0(FindMoreFriendsUI findMoreFriendsUI, boolean z16, boolean z17) {
        boolean z18;
        findMoreFriendsUI.getClass();
        if (!z17) {
            z18 = true;
        } else if (System.currentTimeMillis() - findMoreFriendsUI.K > 1000) {
            findMoreFriendsUI.K = System.currentTimeMillis();
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            findMoreFriendsUI.a1();
            if (z16) {
                findMoreFriendsUI.f185066w.notifyDataSetChanged();
            }
        }
    }

    public void A0() throws JSONException {
        pp2.h9 h9Var = new pp2.h9();
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        if (h0Var != null) {
            h9Var = l0((FinderIconViewTipPreference) h0Var.h(this.F1.b()));
        }
        Intent intent = new Intent();
        String strZb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Zb(com.tencent.mm.ui.report.z.a(), intent);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.b(strZb, 1, h9Var);
        d0(intent, "FinderLiveEntrance");
        ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).da(getContext(), intent);
        sr.a aVar = sr.b.f357998a;
        sr.b.f357998a = sr.a.f357989g;
    }

    public void B0() throws JSONException {
        boolean z16;
        Class cls;
        String str;
        Object[] objArr;
        long j16;
        Intent intent;
        oh5.f0 f0Var;
        kr2 kr2VarP0;
        kz1 kz1Var;
        kz1 kz1Var2;
        Object next;
        bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
        Activity currActivity = getContext();
        ((v00.s) nVar).getClass();
        kotlin.jvm.internal.o.g(currActivity, "currActivity");
        if (((Number) ((o32.g) ((oh5.n) nl.f420570v).getValue()).p()).intValue() != 1) {
            z16 = true;
        } else {
            Set enterFinderActivity = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).f118686s;
            kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
            Iterator it = enterFinderActivity.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((Activity) next) instanceof FinderLiveSquareNewEntranceUI) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FinderLiveSquareNewEntranceUI finderLiveSquareNewEntranceUI = next instanceof FinderLiveSquareNewEntranceUI ? (FinderLiveSquareNewEntranceUI) next : null;
            if (finderLiveSquareNewEntranceUI == null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkEnableEnterSquare: do not exist old square activity", null);
                z16 = true;
            } else {
                boolean z17 = finderLiveSquareNewEntranceUI.getTaskId() == currActivity.getTaskId();
                boolean zIsStopped = finderLiveSquareNewEntranceUI.isStopped();
                z16 = !z17 || zIsStopped;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkEnableEnterSquare: isEnableEnter=" + z16 + ", isSameTask=" + z17 + ", hasStopped=" + zIsStopped + ", existTaskId=" + finderLiveSquareNewEntranceUI.getTaskId() + ", currTaskId=" + currActivity.getTaskId(), null);
                if (!z16) {
                    ah0.z.a(np2.b.f313277b, "disableEnterSquareRepeat", false, null, null, false, false, null, 124, null);
                }
            }
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "jumpFinderLiveEntrance: disable enter live square", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        pp2.h9 h9Var = new pp2.h9();
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        if (h0Var != null) {
            h9Var = l0((FinderIconViewTipPreference) h0Var.h(this.F1.b()));
        }
        Intent intent2 = new Intent();
        String strZb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Zb(com.tencent.mm.ui.report.z.a(), intent2);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.b(strZb, 1, h9Var);
        d0(intent2, "FinderLiveEntrance");
        ((rh2.g) ((fc5.f) bv4.n0.c(fc5.f.class))).getClass();
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("FinderLiveEntrance");
        nk2 nk2Var = raVarI0 != null ? raVarI0.N : null;
        tr.f fVar = (tr.f) bv4.n0.c(tr.f.class);
        boolean z18 = raVarI0 != null;
        String str2 = raVarI0 != null ? raVarI0.field_tipsId : null;
        Boolean boolValueOf = Boolean.valueOf((nk2Var == null || (kz1Var2 = (kz1) nk2Var.getCustom(31)) == null || kz1Var2.getInteger(0) != 1) ? false : true);
        Float fValueOf = (nk2Var == null || (kz1Var = (kz1) nk2Var.getCustom(31)) == null) ? null : Float.valueOf((float) kz1Var.getDouble(1));
        String string = nk2Var != null ? nk2Var.getString(1) : null;
        String str3 = (raVarI0 == null || (kr2VarP0 = raVarI0.P0("FinderLiveEntrance")) == null) ? null : kr2VarP0.f403374f;
        zf0.l lVar = (zf0.l) fVar;
        lVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).q(new zf0.g(lVar, z18, str2, boolValueOf, fValueOf, string, str3), "KaraEvent");
        wp2.c.a("live");
        intent2.putExtra("KEY_ENTER_LIVE_PARAM_CLICK_TIMESTAMP", SystemClock.elapsedRealtime());
        bc.n nVar2 = (bc.n) bv4.n0.c(bc.n.class);
        Activity context = getContext();
        ((v00.s) nVar2).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent2.getParcelableExtra("KEY_ENTER_LIVE_PARAM_INTENT_DATA") != null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: do not enter live room when enter square", null);
        } else {
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.N0).getValue()).p()).intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: switch off", null);
            } else {
                pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
                if (z8VarKe.A()) {
                    com.tencent.mm.plugin.finder.extension.reddot.ra raVarI02 = z8VarKe.I0("FinderLiveEntrance");
                    if (raVarI02 != null) {
                        if (raVarI02.P0("FinderLiveEntrance") == null || raVarI02.field_ctrInfo.f404135e != 16) {
                            cls = bc.n.class;
                            str = "MicroMsg.FindMoreFriendsUI";
                            objArr = null;
                            j16 = jCurrentTimeMillis;
                            intent = intent2;
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: return for tipShowInfo type = " + raVarI02.field_ctrInfo.f404135e, null);
                        } else {
                            nk2 nk2Var2 = raVarI02.N;
                            int integer = nk2Var2.getInteger(13);
                            long j17 = nk2Var2.getLong(3);
                            String string2 = nk2Var2.getString(8);
                            if (string2 == null) {
                                string2 = "";
                            }
                            if (integer != 1 || j17 == 0) {
                                cls = bc.n.class;
                                str = "MicroMsg.FindMoreFriendsUI";
                                j16 = jCurrentTimeMillis;
                                intent = intent2;
                                objArr = null;
                                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: return for enterAction=" + integer + ", targetObjectId=" + ah0.v.t(j17), null);
                            } else if (gp.b.p()) {
                                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkJumpToTargetLiveRoom: return for checkFinderLiveStatePlaying targetObjectId=".concat(ah0.v.t(j17)), null);
                            } else {
                                cg2.e eVar = cg2.e.f23654a;
                                FinderItem finderItemH = cl2.k.f24702a.h(j17);
                                FinderObject feedObject = finderItemH != null ? finderItemH.getFeedObject() : null;
                                String strF = eVar.f(j17, string2);
                                if (feedObject == null) {
                                    feedObject = (FinderObject) cg2.e.f23656c.get(strF);
                                }
                                if (feedObject == null) {
                                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: cache feed is null, targetObjectId=" + ah0.v.t(j17) + ", targetNonceId=" + string2, null);
                                } else {
                                    jp1 liveInfo = feedObject.getLiveInfo();
                                    if (liveInfo != null && liveInfo.getInteger(2) == 1) {
                                        LiveConfig liveConfigB = md2.g.b(md2.g.f304041a, feedObject, 0, false, 6, null);
                                        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                                        long j18 = liveConfigB.f64540e;
                                        String str4 = liveConfigB.f64548p;
                                        kotlin.jvm.internal.o.f(str4, "getStreamUrl(...)");
                                        int i16 = liveConfigB.f64549q;
                                        byte[] bArr = liveConfigB.M;
                                        long id6 = feedObject.getId();
                                        yc2.m1 m1Var = yc2.m1.f434097d;
                                        jp1 liveInfo2 = feedObject.getLiveInfo();
                                        com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) x0Var;
                                        v4Var.getClass();
                                        if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || i16 != 1 || j18 == 0) {
                                            cls = bc.n.class;
                                            str = "MicroMsg.FindMoreFriendsUI";
                                            j16 = jCurrentTimeMillis;
                                            intent = intent2;
                                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveFeatureService", "enterPreloadPlayer: preload core fail, streamUrl = " + str4 + ", audienceMode = " + i16 + ", liveId = " + j18, null);
                                        } else {
                                            cls = bc.n.class;
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "enterPreloadPlayer: start preload core liveId = " + j18, null);
                                            fk2.e5 e5Var = fk2.f5.f230326b;
                                            if (e5Var != null) {
                                                e5Var.f230305g = true;
                                            }
                                            vh0.g gVar = new vh0.g(null, j18, 0, null, 0L, 0L, null, 0, 0, 0, null, 0, 0L, 0, null, null, 0L, 0L, 262141, null);
                                            intent = intent2;
                                            str = "MicroMsg.FindMoreFriendsUI";
                                            j16 = jCurrentTimeMillis;
                                            gVar.f381691k.put(0, new vh0.r(str4, 0, "", ""));
                                            gVar.f381683c = i16;
                                            if (bArr != null) {
                                                if (!qb2.nc.P) {
                                                    bArr = null;
                                                }
                                                if (bArr != null) {
                                                    try {
                                                        tz3 tz3Var = new tz3();
                                                        tz3Var.parseFrom(bArr);
                                                        uz3 uz3Var = new uz3();
                                                        uz3Var.parseFrom(tz3Var.f411177m.f181696a);
                                                        rz3 rz3Var = uz3Var.f412116f;
                                                        int i17 = rz3Var.f409437q;
                                                        ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
                                                        boolean zGa = mu0.r.ga(5);
                                                        qb2.aa.f334160a.c(true, zGa);
                                                        if (!zGa) {
                                                            sh0.a[] aVarArr = sh0.a.f356094d;
                                                            if (i17 == 5) {
                                                                i17 = rz3Var.f409439r;
                                                            }
                                                        }
                                                        gVar.f381690j = v4Var.ld().G0(j18);
                                                        gVar.f381689i = rz3Var.f409439r;
                                                        if (i17 < 100) {
                                                            gVar.f381687g = vh0.a.f381640d;
                                                            gVar.f381688h = i17;
                                                        } else {
                                                            sh0.a[] aVarArr2 = sh0.a.f356094d;
                                                            if (i17 == 101) {
                                                                gVar.f381687g = vh0.a.f381641e;
                                                            } else if (i17 == 102) {
                                                                gVar.f381687g = vh0.a.f381642f;
                                                            }
                                                        }
                                                        LinkedList<ps> linkedList = rz3Var.f409431m;
                                                        if (linkedList != null) {
                                                            for (ps psVar : linkedList) {
                                                                HashMap map = gVar.f381691k;
                                                                Integer numValueOf = Integer.valueOf(psVar.f407594f);
                                                                String str5 = psVar.f407593e;
                                                                if (str5 == null) {
                                                                    str5 = "";
                                                                }
                                                                int i18 = psVar.f407598m;
                                                                String str6 = psVar.f407599n;
                                                                String str7 = psVar.f407601p;
                                                                if (str7 == null) {
                                                                    str7 = "";
                                                                }
                                                                map.put(numValueOf, new vh0.r(str5, i18, str6, str7));
                                                            }
                                                        }
                                                    } catch (Throwable unused) {
                                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveFeatureService", "enterPreloadPlayer: parse fail", null);
                                                    }
                                                }
                                            }
                                            bc.m.f14142a = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new com.tencent.mm.feature.finder.live.i3(gVar, id6, "temp_18", liveInfo2, null), 3, null);
                                        }
                                        f0Var = oh5.f0.f319900a;
                                        objArr = null;
                                    } else {
                                        StringBuilder sb6 = new StringBuilder("checkPreloadLiveRoomPlayer: live is end, liveStatus=");
                                        jp1 liveInfo3 = feedObject.getLiveInfo();
                                        sb6.append(liveInfo3 != null ? Integer.valueOf(liveInfo3.getInteger(2)) : null);
                                        sb6.append(", targetObjectId=");
                                        sb6.append(ah0.v.t(j17));
                                        sb6.append(", liveId=");
                                        jp1 liveInfo4 = feedObject.getLiveInfo();
                                        sb6.append(liveInfo4 != null ? Long.valueOf(liveInfo4.getLong(0)) : "");
                                        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveSquareService", sb6.toString(), null);
                                    }
                                }
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(str, "jumpFinderLiveEntrance: before start activity, cost=" + (System.currentTimeMillis() - j16), objArr);
                        dc5.j[] jVarArr = dc5.j.f210113d;
                        Intent intent3 = intent;
                        intent3.putExtra("nearby_live_enter_source_params_key", 1);
                        ((v00.s) ((bc.n) bv4.n0.c(cls))).aa(getContext(), intent3);
                    }
                    cls = bc.n.class;
                    str = "MicroMsg.FindMoreFriendsUI";
                    objArr = null;
                    j16 = jCurrentTimeMillis;
                    intent = intent2;
                    f0Var = null;
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: without live entrance red dot", objArr);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str, "jumpFinderLiveEntrance: before start activity, cost=" + (System.currentTimeMillis() - j16), objArr);
                    dc5.j[] jVarArr2 = dc5.j.f210113d;
                    Intent intent32 = intent;
                    intent32.putExtra("nearby_live_enter_source_params_key", 1);
                    ((v00.s) ((bc.n) bv4.n0.c(cls))).aa(getContext(), intent32);
                }
                com.tencent.mm.sdk.platformtools.m2.s("FinderLiveSquareService", "checkPreloadLiveRoomPlayer: disable show nearby entrance red dot", null);
            }
        }
        cls = bc.n.class;
        str = "MicroMsg.FindMoreFriendsUI";
        objArr = null;
        j16 = jCurrentTimeMillis;
        intent = intent2;
        com.tencent.mm.sdk.platformtools.m2.j(str, "jumpFinderLiveEntrance: before start activity, cost=" + (System.currentTimeMillis() - j16), objArr);
        dc5.j[] jVarArr22 = dc5.j.f210113d;
        Intent intent322 = intent;
        intent322.putExtra("nearby_live_enter_source_params_key", 1);
        ((v00.s) ((bc.n) bv4.n0.c(cls))).aa(getContext(), intent322);
    }

    public final void C0(FinderIconViewTipPreference finderIconViewTipPreference, int i16, boolean z16, long j16) {
        this.U.postDelayed(new s5(this, i16, finderIconViewTipPreference, z16, false), j16);
    }

    public final void D0(f96 f96Var) {
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119017f2).getValue()).p()).intValue();
        Random random = new Random();
        if (iIntValue <= 0 || f96Var == null) {
            return;
        }
        f96Var.f398898h = "8.6\u4e07\u4eba";
        f96Var.f398899i = "#FA9D3B";
        f96Var.f398901n = "#56FA9D3B";
        if (iIntValue == 2 || iIntValue == 4) {
            if (random.nextInt(10) % 2 == 0) {
                f96Var.f398900m = "http://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_fire_v1_3e6119848137473b86dd83e917afe31b.png";
            } else {
                f96Var.f398900m = "http://dldir1v6.qq.com/weixin/checkresupdate/heart_d0713c51c1cb4a18b62d562fafefac53.png";
            }
        }
        if (iIntValue == 3 || iIntValue == 4) {
            f96Var.f398902o = true;
        }
    }

    @Override // com.tencent.mm.ui.p7
    public void F() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab recreate ui", null);
    }

    public void F0(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "note entry red dot [%s] entry [%b]", str, Boolean.valueOf(z16));
        FindMoreFriendEntryRedDotEvent findMoreFriendEntryRedDotEvent = new FindMoreFriendEntryRedDotEvent();
        dl.na naVar = findMoreFriendEntryRedDotEvent.f51603g;
        naVar.f213655a = str;
        naVar.f213656b = z16;
        findMoreFriendEntryRedDotEvent.e();
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        if (h0Var != null) {
            Preference preferenceH = h0Var.h(str);
            if (preferenceH instanceof IconPreference) {
                H0((IconPreference) preferenceH);
            }
        }
    }

    public void G0() {
        if (this.f185066w != null) {
            UpdateFindEntryEvent updateFindEntryEvent = new UpdateFindEntryEvent();
            updateFindEntryEvent.f52256g.f214189a = this.f185066w.f186219h;
            updateFindEntryEvent.e();
        }
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        if (h0Var != null) {
            ArrayList arrayList = (ArrayList) h0Var.j();
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Preference preference = (Preference) it.next();
                if (preference instanceof IconPreference) {
                    H0((IconPreference) preference);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.p7
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "turn to fg", null);
    }

    public final void H0(IconPreference iconPreference) {
        String str;
        if (iconPreference == null || (str = iconPreference.f186190q) == null || str.equals("")) {
            return;
        }
        View view = iconPreference.O1;
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "entryKey = [%s] get root view is null", str);
            return;
        }
        NotifyPreferenceBindViewEvent notifyPreferenceBindViewEvent = new NotifyPreferenceBindViewEvent();
        wl wlVar = notifyPreferenceBindViewEvent.f51897g;
        wlVar.f214471a = view;
        wlVar.f214472b = str;
        wlVar.f214473c = iconPreference.N1;
        notifyPreferenceBindViewEvent.e();
    }

    public final boolean I0(Preference preference) {
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(11);
        mq4.f0.f306261a = 9;
        if (qp4.r.a() != null) {
            String strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().ya();
            com.tencent.mm.plugin.subapp.jdbiz.n nVarBa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ba();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "jumpUrl %s, jumpWeapp %s", strYa, nVarBa);
            int iN0 = n0();
            com.tencent.mm.plugin.subapp.jdbiz.q.ga().aa();
            com.tencent.mm.plugin.subapp.jdbiz.q.ga().da();
            IconPreference iconPreference = (IconPreference) preference;
            iconPreference.U = "";
            iconPreference.V = -1;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(nVarBa.f162234a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "jump to jd weapp %s", nVarBa.f162234a);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11179, nVarBa.f162234a, com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca().f162238b, Integer.valueOf(iN0));
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_dialog_optimize_switch, 1) == 1) {
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275950a = nVarBa.f162234a;
                    w0Var.f275956d = nVarBa.f162236c;
                    w0Var.f275960f = nVarBa.f162235b;
                    w0Var.f275967k = 1112;
                    if (v0()) {
                        WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = new WeAppOpenDeclarePromptBundle();
                        weAppOpenDeclarePromptBundle.f70640d = 1;
                        weAppOpenDeclarePromptBundle.f70642f = getString(R.string.bq7);
                        weAppOpenDeclarePromptBundle.f70643g = getString(R.string.g6n);
                        weAppOpenDeclarePromptBundle.f70644h = getString(R.string.vi);
                        weAppOpenDeclarePromptBundle.f70645i = false;
                        w0Var.B = weAppOpenDeclarePromptBundle;
                    }
                    ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(getContext(), w0Var);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "onClickOfJDEntrance clicfg_appbrand_dialog_optimize_switch close", null);
                    AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                    appBrandStatObject.f82713f = 1112;
                    if (v0()) {
                        tw4.e1.F(getContext(), getString(R.string.g6n), getString(R.string.bq7), false, new y4(this, nVarBa, appBrandStatObject));
                    } else {
                        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(getContext(), nVarBa.f162234a, "", 0, nVarBa.f162236c, nVarBa.f162235b, appBrandStatObject);
                    }
                }
                return true;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strYa)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "jump to jd webview %s", strYa);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11179, strYa, com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca().f162238b, Integer.valueOf(iN0));
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strYa);
                intent.putExtra("useJs", true);
                intent.putExtra("vertical_scroll", true);
                intent.putExtra("minimize_secene", 1);
                intent.putExtra("KPublisherId", "jd_store");
                z4 z4Var = new z4(this, intent);
                if (v0()) {
                    tw4.e1.F(getContext(), getString(R.string.g6n), getString(R.string.bq7), false, new a5(this, z4Var));
                } else {
                    z4Var.run();
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.p7
    public void K() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "turn to bg", null);
    }

    public final void K0() {
        if (this.f185066w != null) {
            AbsListView.OnScrollListener onScrollListenerAa = ((ir4.g) ((jr4.g) bv4.n0.c(jr4.g.class))).aa();
            if (onScrollListenerAa != null) {
                this.f185066w.c(onScrollListenerAa);
            }
            ListView listView = this.f185066w.f186229u;
            if (listView != null) {
                jr4.g gVar = (jr4.g) bv4.n0.c(jr4.g.class);
                jr4.e[] eVarArr = jr4.e.f283253d;
                ((ir4.g) gVar).getClass();
                if (ir4.e.f272221a.n()) {
                    ir4.n nVar = ir4.n.f272236a;
                    com.tencent.mm.sdk.platformtools.q3 q3VarV = nVar.v();
                    Message messageObtainMessage = nVar.v().obtainMessage();
                    messageObtainMessage.what = 1015;
                    messageObtainMessage.obj = h65.j.c(2, new WeakReference(listView));
                    q3VarV.sendMessage(messageObtainMessage);
                }
            }
        }
    }

    public final void L0() throws JSONException {
        this.f185070x1 = false;
        if (!X0()) {
            mh4.b2 b2VarMa = ((sb0.n2) ((mh4.a1) bv4.n0.c(mh4.a1.class))).ma(20);
            if (Boolean.valueOf(b2VarMa != null ? b2VarMa.b(false) : false).booleanValue() && getContext() != null) {
                ((sb0.n2) ((mh4.a1) bv4.n0.c(mh4.a1.class))).da(20, getContext());
            }
            int i16 = com.tencent.mm.pluginsdk.model.t3.f179156a;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_discover_page_preload_search_webview, 0) == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "try preload search webView in discover page", null);
                mh4.l2.o();
                if (mh4.l2.h(false) != 0) {
                    mh4.l2.p(0L, false, true, 1);
                }
                ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Ka(20, 0);
            }
        }
        if (y0() && o94.u.r() && getContext() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[TopStoryLiteApp]try preload top story liteApp", null);
            wa0.d0 d0Var = (wa0.d0) bv4.n0.c(wa0.d0.class);
            Activity context = getContext();
            d0Var.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            if (((i40.g0) bv4.n0.c(i40.g0.class)) == null) {
                return;
            }
            d0Var.ga(context, "wxalite71e155e932f19de48da8333a8f225708", "pages/videotab/main", false);
            ConcurrentHashMap concurrentHashMap = wa0.d0.f390044e;
            de5.c cVar = (de5.c) concurrentHashMap.get("wxalite71e155e932f19de48da8333a8f225708pages/videotab/main");
            if (cVar != null) {
                cVar.cancel(false);
            }
            concurrentHashMap.remove("wxalite71e155e932f19de48da8333a8f225708pages/videotab/main");
            ((rd5.t0) rd5.t0.f344539d).B(new wa0.b0("wxalite71e155e932f19de48da8333a8f225708", "pages/videotab/main", context));
        }
    }

    public final void M0() throws JSONException {
        mh4.b2 b2VarMa;
        if (!X0()) {
            mh4.b2 b2VarMa2 = ((sb0.n2) ((mh4.a1) bv4.n0.c(mh4.a1.class))).ma(20);
            if (Boolean.valueOf(b2VarMa2 != null ? b2VarMa2.b(false) : false).booleanValue() && !this.f185070x1 && (b2VarMa = ((sb0.n2) ((mh4.a1) bv4.n0.c(mh4.a1.class))).ma(20)) != null && b2VarMa.f305023e) {
                ConcurrentHashMap concurrentHashMap = sb0.n2.f354349d;
                de5.c cVar = (de5.c) concurrentHashMap.get(b2VarMa.a());
                if (cVar != null) {
                    cVar.cancel(false);
                }
                String strA = b2VarMa.a();
                rd5.u0 u0Var = rd5.t0.f344539d;
                sb0.l2 l2Var = new sb0.l2(20, b2VarMa);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                de5.c cVarZ = t0Var.z(l2Var, 180000L, false);
                kotlin.jvm.internal.o.f(cVarZ, "uiDelay(...)");
                concurrentHashMap.put(strA, cVarZ);
            }
        }
        if (!y0() || this.f185073y1 || !o94.u.r() || getContext() == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[TopStoryLiteApp]try release top story preload res", null);
        ((wa0.d0) bv4.n0.c(wa0.d0.class)).getClass();
        ConcurrentHashMap concurrentHashMap2 = wa0.d0.f390044e;
        de5.c cVar2 = (de5.c) concurrentHashMap2.get("wxalite71e155e932f19de48da8333a8f225708pages/videotab/main");
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        wa0.c0 c0Var = new wa0.c0("wxalite71e155e932f19de48da8333a8f225708", "pages/videotab/main");
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        de5.c cVarZ2 = t0Var2.z(c0Var, 180000L, false);
        kotlin.jvm.internal.o.f(cVarZ2, "uiDelay(...)");
        concurrentHashMap2.put("wxalite71e155e932f19de48da8333a8f225708pages/videotab/main", cVarZ2);
    }

    public final void N0() {
        this.Y.dead();
        this.V.dead();
        this.Z.dead();
        this.X.dead();
        this.f185053l1.dead();
        this.f185061t1.dead();
        this.f185063u1.dead();
        if (rg0.j1.a()) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ca().remove(this.W);
            IListenerMStorage.f(GameMessageStorageNotifyEvent.class.getName(), this.f185054p0);
            IListenerMStorage.f(ShakeMessageStorageNotifyEvent.class.getName(), this.f185072y0);
            IListenerMStorage.f(GameLifeStorageNotifyEvent.class.getName(), this.f185069x0);
            yv0.w.ga().remove(this);
            ((ht4.y0) nt0.n8.b().s()).e(this);
            nt0.n8.b().H(this);
            nt0.n8.b().q().e(this);
            if (this.C != null) {
                ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).Ba(this.C);
            }
        }
        if (qo4.u1.b() != null) {
            ((com.tencent.mm.plugin.sns.model.l4) qo4.u1.b()).getClass();
            SnsMethodCalculate.markStartTimeMs("removeNotifyListener", "com.tencent.mm.plugin.sns.model.SnsCore");
            List list = com.tencent.mm.plugin.sns.model.c3.f154326h;
            SnsMethodCalculate.markStartTimeMs("removeNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            ((LinkedList) com.tencent.mm.plugin.sns.model.c3.f154326h).remove(this);
            SnsMethodCalculate.markEndTimeMs("removeNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            SnsMethodCalculate.markEndTimeMs("removeNotifyListener", "com.tencent.mm.plugin.sns.model.SnsCore");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O0(boolean r16) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.FindMoreFriendsUI.O0(boolean):void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    public int P() {
        return R.xml.ag;
    }

    public final int P0(Intent intent, String str, HashMap map) {
        HashMap map2 = new HashMap();
        HashMap mapI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().i0(str, "reddot_", "", "push_type;scene;live_sub_recall_type;order_uid;enter_action;put_strategy;");
        if (!mapI0.isEmpty()) {
            map2.putAll(mapI0);
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (intent == null || map2.isEmpty()) {
            return 0;
        }
        intent.putExtra("key_yreportsdk_reddot_info", map2);
        return map2.size();
    }

    @Override // nt0.h8
    public void P1(SnsObject snsObject) throws Resources.NotFoundException {
        if ((nt0.w1.o() & 32768) != 0) {
            return;
        }
        h1();
        this.f185066w.notifyDataSetChanged();
    }

    @Override // nt0.i8
    public void Q() throws Resources.NotFoundException {
        if (this.f185066w == null) {
            return;
        }
        this.N = nt0.w1.q();
        i1();
    }

    public final void Q0(boolean z16, FinderIconViewTipPreference finderIconViewTipPreference, kr2 kr2Var) throws JSONException {
        com.tencent.mm.ui.base.preference.h0 h0Var;
        FinderIconViewTipPreference finderIconViewTipPreference2 = finderIconViewTipPreference;
        String str = this.G1;
        if (finderIconViewTipPreference2 != null && !str.equals(finderIconViewTipPreference2.f186190q) && ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).ga()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "reportFindPageRedDotExpose %s invalid!", finderIconViewTipPreference2.f186190q);
            return;
        }
        if (finderIconViewTipPreference2 == null && (h0Var = this.f185066w) != null) {
            finderIconViewTipPreference2 = (FinderIconViewTipPreference) h0Var.h(str);
        }
        if (finderIconViewTipPreference2 != null) {
            int iK0 = finderIconViewTipPreference2.K0();
            int iD0 = finderIconViewTipPreference2.D0();
            pp2.h9 h9VarE0 = finderIconViewTipPreference2.E0();
            int i16 = kr2Var != null ? kr2Var.f403372d : 0;
            ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).getClass();
            boolean z17 = com.tencent.mm.plugin.finder.extension.reddot.m9.f99933b;
            String str2 = finderIconViewTipPreference2.f186190q;
            Boolean boolValueOf = Boolean.valueOf(z16);
            m70 m70Var = h9VarE0.f329471a;
            Integer numValueOf = Integer.valueOf(h9VarE0.f329472b);
            Boolean boolValueOf2 = Boolean.valueOf(z17);
            boolean z18 = h9VarE0.f329473c;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "reportFindPageRedDotExpose %s, ignoreDuplicatedId=%s, renderStatus:%s,remarkFlag:%s,enableDslRenderStateNewReportLogic:%s,init:%s,title:%s,showStyle:%s", str2, boolValueOf, m70Var, numValueOf, boolValueOf2, Boolean.valueOf(z18), h9VarE0.f329474d, Integer.valueOf(i16));
            if (!z17 || !str.equals(str2) || i16 != 999 || z18) {
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ka(z16, iK0, iD0, h9VarE0);
                return;
            }
            if (this.B1 == null) {
                this.B1 = new r5(this, finderIconViewTipPreference2, this, z16);
            }
            ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).da(this, this.B1, false);
        }
    }

    public final void R0(long j16, int i16, String str, boolean z16) {
        com.tencent.mm.plugin.game.model.e1 e1VarS0;
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.GAME_ENTRANCE_MSG_ID_LONG_SYNC;
        if (j16 == r2VarD.t(y2Var, 0L) || !this.I || this.f185064v.a()) {
            return;
        }
        rg0.j1.i();
        rg0.j1.u().d().x(y2Var, Long.valueOf(j16));
        if (vt2.a1.a() == null || (e1VarS0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(j16)) == null) {
            return;
        }
        e1VarS0.y0();
        HashMap map = new HashMap();
        map.put("reddot_strategy", com.tencent.mm.plugin.game.commlib.util.d.a() ? "1" : "0");
        map.put("channel", Integer.toString(e1VarS0.field_channel));
        map.put("other_score", str == null ? "" : str);
        map.put("expo_times", "1");
        if (z16) {
            map.put("cexpo_times", "1");
        }
        String strA = com.tencent.mm.game.report.l.a("resource", String.valueOf(i16), e1VarS0.N2, map);
        if (e1VarS0.field_needReport) {
            com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 9, 901, 1, 1, 0, e1VarS0.field_appId, 0, e1VarS0.L2, e1VarS0.field_gameMsgId, e1VarS0.M2, strA);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 2L, 1L, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:645:0x0c3e  */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.content.DialogInterface$OnClickListener, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean S(com.tencent.mm.ui.base.preference.r r28, com.tencent.mm.ui.base.preference.Preference r29, com.tencent.mm.ui.base.preference.n0 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.FindMoreFriendsUI.S(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference, com.tencent.mm.ui.base.preference.n0):boolean");
    }

    public void S0(String str, Boolean bool) throws JSONException {
        com.tencent.mm.ui.base.preference.h0 h0Var;
        FinderIconViewTipPreference finderIconViewTipPreference;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "safeReportFinderLiveRedDotExpose source=" + str, null);
        b15.h hVar = this.F1;
        if (hVar == null || (h0Var = this.f185066w) == null || (finderIconViewTipPreference = (FinderIconViewTipPreference) h0Var.h(hVar.b())) == null) {
            return;
        }
        pp2.h9 h9VarL0 = l0(finderIconViewTipPreference);
        if (h9VarL0.f329473c || finderIconViewTipPreference.B2 != 999) {
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ma("otherRender", bool.booleanValue(), this.F1.d(), h9VarL0);
        } else {
            if (this.C1 == null) {
                this.C1 = new t5(this, finderIconViewTipPreference);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "finderEntranceDslRender Action listener", null);
            ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).da(this, this.C1, false);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    public boolean T(com.tencent.mm.ui.base.preference.r rVar, Preference preference, View view) {
        boolean z16;
        boolean z17 = false;
        if ("find_friends_by_finder".equals(preference.f186190q) && bv4.n0.c(pp2.f5.class) != null) {
            if (com.tencent.mm.sdk.platformtools.v9.f182561c) {
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                Activity activity = getContext();
                ((dz0.w6) f5Var).getClass();
                kotlin.jvm.internal.o.g(activity, "activity");
                try {
                    int i16 = FinderKitUI.e;
                    Intent intent = new Intent(activity, (Class<?>) FinderKitUI.class);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/FinderCommonFeatureService", "showFinderEntranceDebugSheet", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity, "com/tencent/mm/plugin/FinderCommonFeatureService", "showFinderEntranceDebugSheet", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Throwable th6) {
                    if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                        z17 = true;
                    } else {
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                    if (z17) {
                        throw th6;
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCommonFeatureService", "activity FinderKitUI not found", null);
                }
                return true;
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if ("find_friends_by_look".equals(preference.f186190q) && bv4.n0.c(pp2.f5.class) != null) {
            if (com.tencent.mm.sdk.platformtools.v9.f182561c) {
                Intent intent2 = new Intent();
                intent2.setClassName(getContext(), "com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI");
                startActivityForResult(intent2, 0);
                return true;
            }
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        try {
            if ("album_dyna_photo_ui_title".equals(preference.f186190q)) {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (vs4.c.a()) {
                    Activity context = getContext();
                    int i17 = SnsSettingUI.h;
                    Intent intent3 = new Intent(context, (Class<?>) SnsSettingUI.class);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent3);
                    Collections.reverse(arrayList2);
                    ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/ui/FindMoreFriendsUI", "onPreferenceTreeLongClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;Landroid/view/View;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/FindMoreFriendsUI", "onPreferenceTreeLongClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;Landroid/view/View;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        if ("app_brand_entrance".equals(preference.f186190q)) {
            com.tencent.mm.plugin.appbrand.service.e5 e5Var = (com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class);
            Activity context2 = getContext();
            if (!((com.tencent.mm.plugin.appbrand.app.n2) e5Var).fa() || ((com.tencent.mm.plugin.appbrand.debugger.j0) bv4.n0.c(com.tencent.mm.plugin.appbrand.debugger.j0.class)) == null) {
                z16 = false;
            } else {
                kotlin.jvm.internal.o.g(context2, "context");
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context2, 1, false);
                i1Var.f198461i = n21.a.f308245d;
                i1Var.f198469q = new n21.c(i1Var, context2);
                i1Var.u();
                z16 = true;
            }
            if (z16) {
                return true;
            }
        }
        if ("more_tab_game_recommend".equals(preference.f186190q) && bv4.n0.c(vt2.r1.class) != null) {
            if (com.tencent.mm.sdk.platformtools.v9.f182561c) {
                vt2.r1 r1Var = (vt2.r1) bv4.n0.c(vt2.r1.class);
                Activity context3 = getContext();
                ((com.tencent.mm.plugin.game.m1) r1Var).getClass();
                if (context3 != null) {
                    Intent intent4 = new Intent(context3, (Class<?>) GameDebugView.class);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent4);
                    Collections.reverse(arrayList3);
                    ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/plugin/game/GameService", "showGameDebugView", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context3.startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(context3, "com/tencent/mm/plugin/game/GameService", "showGameDebugView", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                return true;
            }
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        return false;
    }

    public final void T0() {
        SendEntranceStateEvent sendEntranceStateEvent = new SendEntranceStateEvent();
        sendEntranceStateEvent.f52092g.f213447a = this.F;
        sendEntranceStateEvent.e();
    }

    @Override // nt0.h8
    public void T5(uu5 uu5Var) throws Resources.NotFoundException {
        if ((nt0.w1.o() & 32768) != 0) {
            return;
        }
        this.f185071y++;
        h1();
        this.f185066w.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void U(Bundle bundle) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab create", null);
        eh0.e stateOwner = this.f185060t;
        stateOwner.f221315h.d();
        stateOwner.f221313f = stateOwner.b();
        stateOwner.a().notify(ph5.b0.c(new eh0.a(eh0.b.f221301d, stateOwner)));
        this.f185066w = this.f186174d;
        this.N = nt0.w1.q();
        this.Q = nt0.w1.o();
        this.P = nt0.w1.k();
        this.R = nt0.w1.i();
        new o55.r(getContext());
        if (t3.f196665a.a(thisActivity())) {
            this.f185066w.m("bottom_empty_place_holder", false);
        } else {
            this.f185066w.m("bottom_empty_place_holder", true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab create end", null);
        this.f185066w.m("find_friends_by_shake", true);
        this.f185066w.m("ip_call_entrance", true);
        sr.a aVar = sr.b.f357998a;
        sr.b.f357998a = sr.a.f357986d;
        sr.c.f358000b = false;
        sr.c.f358001c = false;
        sr.c.f358002d = false;
        sr.c.f358004f = 0;
        sr.c.f358005g = 0;
        wb3.g0 g0Var = (wb3.g0) ((f60.z) bv4.n0.c(f60.z.class));
        g0Var.getClass();
        kotlin.jvm.internal.o.g(stateOwner, "stateOwner");
        new WeakReference(stateOwner);
        stateOwner.a().uiObserve(g0Var, new wb3.f0(g0Var));
        K0();
    }

    public final void U0(GameIconViewTipPreference gameIconViewTipPreference, int i16, int i17, int i18, boolean z16, int i19, int i26, int i27) {
        gameIconViewTipPreference.g0(i16);
        gameIconViewTipPreference.i0(i17);
        gameIconViewTipPreference.h0(i18);
        gameIconViewTipPreference.k0(z16);
        gameIconViewTipPreference.d0(i19);
        gameIconViewTipPreference.a0(i26);
        gameIconViewTipPreference.b0(i27);
        F0("more_tab_game_recommend", i16 == 0 || i17 == 0 || i18 == 0 || z16 || i19 == 0 || i26 == 0 || i27 == 0);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void V() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab destroy", null);
        eh0.e eVar = this.f185060t;
        eVar.a().notify(ph5.b0.c(new eh0.a(eh0.b.f221306i, eVar)));
        eVar.f221315h.e();
        N0();
        ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
        nt0.cc.f314154a.o("lifeappreddot", this.f185057r1);
    }

    public final void V0(GameIconViewTipPreference gameIconViewTipPreference, int i16, int i17, int i18, boolean z16, int i19, int i26, int i27, QueryGameMessageEvent queryGameMessageEvent) {
        x5 x5Var = this.f185064v;
        if (x5Var.b()) {
            x5Var.c(queryGameMessageEvent);
            this.D = true;
            U0(gameIconViewTipPreference, 8, 8, 8, false, 8, 8, 8);
        } else {
            if (this.D) {
                gameIconViewTipPreference.i(false);
            }
            this.D = false;
            U0(gameIconViewTipPreference, i16, i17, i18, z16, i19, i26, i27);
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void W() throws JSONException {
        AbsListView.OnScrollListener onScrollListenerAa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab pause", null);
        eh0.e eVar = this.f185060t;
        eVar.b();
        if (eVar.b() && eVar.f221312e) {
            eVar.f221312e = false;
            eVar.c(false);
            eVar.a().notify(ph5.b0.c(new eh0.a(eh0.b.f221305h, eVar)));
        }
        if (this.f185066w != null && (onScrollListenerAa = ((ir4.g) ((jr4.g) bv4.n0.c(jr4.g.class))).aa()) != null) {
            this.f185066w.u(onScrollListenerAa);
        }
        this.F = false;
        this.I1 = false;
        this.J1 = false;
        this.H = false;
        this.L = false;
        mh4.a3.f305013d.f305016c = null;
        vb0.a aVar = (vb0.a) ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Fa();
        aVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchRedDotReporter", "resetAllExpose", null);
        ((ConcurrentHashMap) aVar.f380740a).clear();
        ((ConcurrentHashMap) aVar.f380741b).clear();
        ((pa0.a4) ((vj.f9) bv4.n0.c(vj.f9.class))).getClass();
        ((ConcurrentHashMap) w84.c.f389854b).clear();
        ((m53.v) ((n00.n) bv4.n0.c(n00.n.class))).aa(true);
        T0();
        N0();
        M0();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Jb(com.tencent.mm.plugin.finder.extension.reddot.i2.f99789e);
        UpdateTopStoryReportSessionIdEvent updateTopStoryReportSessionIdEvent = new UpdateTopStoryReportSessionIdEvent();
        e00 e00Var = updateTopStoryReportSessionIdEvent.f52267g;
        e00Var.f212670a = "find_more_tab_pasue";
        e00Var.f212671b = "";
        updateTopStoryReportSessionIdEvent.e();
    }

    public final void W0(IconPreference iconPreference, int i16, int i17, boolean z16, int i18, int i19, int i26) {
        iconPreference.i0(i16);
        iconPreference.h0(i17);
        iconPreference.k0(z16);
        iconPreference.d0(i18);
        iconPreference.a0(i19);
        iconPreference.b0(i26);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void X() throws JSONException, Resources.NotFoundException, ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab resume isTabSwitchInReport:%b isTabResumeReport:%b", Boolean.valueOf(this.I1), Boolean.valueOf(this.J1));
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        com.tencent.mm.plugin.finder.extension.reddot.i2 i2Var = com.tencent.mm.plugin.finder.extension.reddot.i2.f99789e;
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        dz0.w6 w6Var = (dz0.w6) f5Var;
        w6Var.getClass();
        w6Var.ke().u(i2Var, h0Var);
        eh0.e eVar = this.f185060t;
        eVar.b();
        if (eVar.b() && !eVar.f221312e) {
            eVar.f221312e = true;
            eVar.c(eVar.f221313f);
            eVar.a().notify(ph5.b0.c(new eh0.a(eh0.b.f221302e, eVar)));
        }
        K0();
        com.tencent.mm.ui.base.preference.h0 h0Var2 = this.f185066w;
        if ((h0Var2 instanceof com.tencent.mm.ui.base.preference.h0) && h0Var2.A == 0) {
            h0Var2.A = System.currentTimeMillis();
        }
        this.F = true;
        this.H = true;
        this.L = true;
        T0();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ca().add(this.W);
        IListenerMStorage.e(GameMessageStorageNotifyEvent.class.getName(), this.f185054p0);
        IListenerMStorage.e(ShakeMessageStorageNotifyEvent.class.getName(), this.f185072y0);
        IListenerMStorage.e(GameLifeStorageNotifyEvent.class.getName(), this.f185069x0);
        this.Y.alive();
        this.V.alive();
        this.Z.alive();
        this.X.alive();
        this.f185053l1.alive();
        this.f185061t1.alive();
        this.f185063u1.alive();
        yv0.w.ga().add(this);
        ((ht4.y0) nt0.n8.b().s()).a(this);
        nt0.n8.b().a(this);
        nt0.n8.b().q().a(this);
        if (qo4.u1.b() != null) {
            ((com.tencent.mm.plugin.sns.model.l4) qo4.u1.b()).getClass();
            SnsMethodCalculate.markStartTimeMs("addNotifyListener", "com.tencent.mm.plugin.sns.model.SnsCore");
            List list = com.tencent.mm.plugin.sns.model.c3.f154326h;
            SnsMethodCalculate.markStartTimeMs("addNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            LinkedList linkedList = (LinkedList) com.tencent.mm.plugin.sns.model.c3.f154326h;
            if (!linkedList.contains(this)) {
                linkedList.add(this);
            }
            SnsMethodCalculate.markEndTimeMs("addNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            SnsMethodCalculate.markEndTimeMs("addNotifyListener", "com.tencent.mm.plugin.sns.model.SnsCore");
        }
        View viewFindViewById = findViewById(R.id.imk);
        if (viewFindViewById != null && viewFindViewById.getVisibility() != 8) {
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new k5(this, viewFindViewById));
        }
        if (isAdded()) {
            com.tencent.mm.sdk.platformtools.x3.h(new l5(this));
        }
        Z0();
        if (!this.I1 && !this.J1) {
            if (w0()) {
                ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).getClass();
                androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.finder.extension.reddot.m9.f99932a;
                oc0 oc0Var = oc0.f120146a;
                com.tencent.mm.plugin.finder.extension.reddot.m9.f99933b = (oc0Var.D() ? ((Number) g20.f119691a.e(a20.f118939a, "\u662f\u5426\u4f7f\u7528\u65b0\u7684DSL\u7ea2\u70b9\u66dd\u5149\u4e0a\u62a5\u903b\u8f91\uff08\u4fee\u590dcompleteType\u9519\u8bef\u95ee\u9898\uff09", iw1.d0.clicfg_finder_dsl_render_state_new_report_logic, 0, false, g80.f119707d)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120170u).getValue()).p()).intValue()) == 1;
                if (oc0Var.D()) {
                    g20 g20Var = g20.f119691a;
                    a20 a20Var = a20.f118939a;
                    iw1.d0 d0Var = iw1.d0.clicfg_gallery_image_edit_icon_hide;
                    FinderConfigXLabData finderConfigXLabData = (FinderConfigXLabData) ((oh5.n) g20.f119694d).getValue();
                    finderConfigXLabData.getClass();
                } else {
                    ((o32.g) ((oh5.n) oc0.f120170u).getValue()).j();
                }
                com.tencent.mm.plugin.finder.extension.reddot.m9.f99934c = (oc0Var.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "DSL\u7ea2\u70b9\u4fdd\u5b58RenderState", iw1.d0.clicfg_finder_dsl_cache_render_state_for_report, 1, false, r70.f120328d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.M).getValue()).p()).intValue()) == 1;
                com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotRenderNotify", "renderStateReportNewLogic=" + com.tencent.mm.plugin.finder.extension.reddot.m9.f99933b + ",dslCacheRenderState=" + com.tencent.mm.plugin.finder.extension.reddot.m9.f99934c, null);
                Q0(true, null, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("FinderEntrance"));
                wp2.c.e("finder");
            }
            if (y0()) {
                ((fc3.n0) ((f60.x) bv4.n0.c(f60.x.class))).Na(f60.b0.f226066f, f60.b0.f226067g, true, 108);
                int iS = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().s();
                if (iS > 0) {
                    ((fc3.n0) ((f60.x) bv4.n0.c(f60.x.class))).Ra(iS, ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().r().f398926d, true);
                }
            }
            b15.h hVar = this.F1;
            boolean zD = hVar != null ? hVar.d() : true;
            S0("onTabResume", Boolean.TRUE);
            if (zD) {
                wp2.c.e("live");
            }
            if ((this.Q & 32768) == 0) {
                wp2.c.e("sns");
            }
            com.tencent.mm.sdk.platformtools.x3.h(new o5(this));
            this.J1 = true;
        }
        ((v80.c) ((w80.w1) bv4.n0.c(w80.w1.class))).getClass();
        an3.z.a(2, 0L);
        ((m53.v) ((n00.n) bv4.n0.c(n00.n.class))).aa(false);
        L0();
        if (t3.f196665a.a(thisActivity())) {
            ((FrostedContentView) findViewById(R.id.jlt)).a(true, 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab resume end", null);
    }

    public final boolean X0() {
        boolean zT0 = t0(2097152L);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        boolean zL = mh4.l2.l();
        oq4.l.g(oa.a.SEARCH);
        boolean z16 = zT0 || zL;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "openSearch %s, plugin installed %s isTeenMode: %s", Boolean.valueOf(!zT0), Boolean.TRUE, Boolean.valueOf(zL));
        }
        return z16;
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void Y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab start", null);
        ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
        nt0.cc.f314154a.f("lifeappreddot", this.f185057r1);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void Z() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab stop", null);
    }

    public final void Z0() throws Resources.NotFoundException, ClassNotFoundException {
        View viewFindViewById = getView().getRootView().findViewById(R.id.huj);
        int iA = nk.a(getContext());
        int i16 = nk.i(getContext(), -1);
        n4 n4Var = new n4(this, viewFindViewById);
        if (i16 <= 0) {
            getView().post(n4Var);
            return;
        }
        int iP0 = p0();
        int height = viewFindViewById.getHeight();
        if (t3.f196665a.a(thisActivity())) {
            getView().setPadding(0, iP0, 0, 0);
        } else {
            getView().setPadding(0, iP0, 0, height);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[trySetParentViewPadding] statusHeight:%s actionBarHeight:%s tabBarHeight:%d", Integer.valueOf(i16), Integer.valueOf(iA), Integer.valueOf(height));
        getView().postDelayed(n4Var, 100L);
    }

    public final void a1() {
        boolean z16 = false;
        this.I = false;
        GameIconViewTipPreference gameIconViewTipPreference = (GameIconViewTipPreference) this.f185066w.h("more_tab_game_recommend");
        if (gameIconViewTipPreference == null) {
            return;
        }
        if (this.M == null) {
            this.M = new b5(this, gameIconViewTipPreference);
        }
        View view = gameIconViewTipPreference.O1;
        if (view == null) {
            this.f185066w.c(this.M);
            return;
        }
        int firstVisiblePosition = this.f185066w.f186229u.getFirstVisiblePosition();
        if (this.f185066w.o("more_tab_game_recommend") > this.f185066w.f186229u.getLastVisiblePosition() || this.f185066w.o("more_tab_game_recommend") < firstVisiblePosition) {
            this.f185066w.c(this.M);
        } else {
            Rect rect = new Rect();
            boolean localVisibleRect = view.getLocalVisibleRect(rect);
            this.I = localVisibleRect;
            if (localVisibleRect) {
                com.tencent.mm.plugin.game.i1 i1Var = (com.tencent.mm.plugin.game.i1) ((vt2.q1) bv4.n0.c(vt2.q1.class));
                i1Var.getClass();
                try {
                    ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.plugin.game.h1(i1Var, "game.gameEntryExpose", new lf0.g()), "GameLiteAppStoreService.SerialQueue");
                } catch (Exception e16) {
                    Log.e("MicroMsg.GameLiteAppStoreService", "notifyGameEntryExpose exp:" + e16);
                }
                if (rect.height() == view.getHeight() && rect.width() == view.getWidth()) {
                    this.f185066w.u(this.M);
                    z16 = true;
                } else {
                    this.f185066w.c(this.M);
                }
            } else {
                this.f185066w.c(this.M);
            }
        }
        gameIconViewTipPreference.r0(this.f185066w);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(gameIconViewTipPreference);
        ((rd5.t0) rd5.t0.f344539d).h(new c5(this, z16), "updateGame");
    }

    public final boolean b1(String str, String str2) {
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(str);
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(str2);
        v5 v5Var = (z16 && z17) ? v5.TYPE_IMG_TEXT : z17 ? v5.TYPE_IMG : z16 ? v5.TYPE_TEXT : v5.TYPE_NORMAL;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "new type: %s, now type: %s.", v5Var, this.f185056q1);
        if (v5Var.compareTo(this.f185056q1) < 0) {
            return false;
        }
        this.f185056q1 = v5Var;
        return true;
    }

    public final void c0(f96 f96Var, wq4.qa qaVar) {
        n50 n50Var;
        a46 a46Var;
        if (qaVar == null || (n50Var = qaVar.f408150d) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "analysisRedDotXml attributeXml empty", null);
            return;
        }
        if (TextUtils.isEmpty(n50Var.f405394d) && ((a46Var = qaVar.f408150d.f405395e) == null || (TextUtils.isEmpty(a46Var.f394433d) && TextUtils.isEmpty(qaVar.f408150d.f405395e.f394434e)))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "analysisRedDotXml invalid attributeXml!", null);
            return;
        }
        n50 n50Var2 = qaVar.f408150d;
        f96Var.f398895e = n50Var2.f405394d;
        a46 a46Var2 = n50Var2.f405395e;
        if (a46Var2 != null) {
            f96Var.f398898h = a46Var2.f394433d;
            f96Var.f398900m = a46Var2.f394434e;
            f96Var.f398899i = a46Var2.f394435f;
            f96Var.f398901n = a46Var2.f394436g;
            f96Var.f398905r = a46Var2.f394437h;
            f96Var.f398906s = a46Var2.f394438i;
        }
        f96Var.f398904q = n50Var2.f405396f;
        f96Var.f398902o = true;
    }

    public final void c1() throws Resources.NotFoundException {
        String str;
        if (this.A1 == null) {
            this.A1 = new b15.k(getContext(), this);
        }
        b15.k kVar = this.A1;
        kVar.getClass();
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        FindMoreFriendsUI findMoreFriendsUI = kVar.f11124b;
        if (zIsTeenMode) {
            findMoreFriendsUI.f185066w.m("find_friends_by_near", true);
            findMoreFriendsUI.f185066w.m("find_live_friends_by_near", true);
            findMoreFriendsUI.f185066w.m("find_friends_by_near_v3", true);
            if (!findMoreFriendsUI.u0()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 5L, 1L);
            }
            com.tencent.mm.sdk.platformtools.m2.j("NearbyEntryPreferenceMgr", "updateNearbyEntry return for isTeenMode.", null);
        } else {
            boolean zDa = ((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).da();
            com.tencent.mm.ui.report.z zVar = com.tencent.mm.ui.report.z.f196552a;
            if (zDa) {
                findMoreFriendsUI.f185066w.m("find_friends_by_near", true);
                findMoreFriendsUI.f185066w.m("find_live_friends_by_near", true);
                boolean z16 = !findMoreFriendsUI.t0(70368744177664L);
                boolean z17 = (findMoreFriendsUI.Q & 512) == 0;
                if (z16) {
                    if (findMoreFriendsUI.F) {
                        com.tencent.mm.ui.report.z.f196553b = "";
                        str = "null cannot be cast to non-null type com.tencent.mm.ui.FinderIconViewTipPreference";
                        zVar.e(1L, 2L, com.tencent.mm.ui.report.z.b());
                    } else {
                        str = "null cannot be cast to non-null type com.tencent.mm.ui.FinderIconViewTipPreference";
                    }
                    findMoreFriendsUI.f185066w.m("find_friends_by_near_v3", false);
                    Preference preferenceH = findMoreFriendsUI.f185066w.h("find_friends_by_near_v3");
                    kotlin.jvm.internal.o.e(preferenceH, str);
                    kVar.a((FinderIconViewTipPreference) preferenceH, z17);
                    com.tencent.mm.sdk.platformtools.m2.j("NearbyEntryPreferenceMgr", "updateNearbyEntryV3", null);
                    i = 1;
                } else {
                    findMoreFriendsUI.f185066w.m("find_friends_by_near_v3", true);
                    com.tencent.mm.sdk.platformtools.m2.s("NearbyEntryPreferenceMgr", "updateNearbyEntryV3 return for openNearbyLiveFriends:%s", Boolean.valueOf(z16));
                }
            } else {
                findMoreFriendsUI.f185066w.m("find_friends_by_near_v3", true);
                if (oo4.a.b()) {
                    findMoreFriendsUI.f185066w.m("find_friends_by_near", true);
                    boolean z18 = !findMoreFriendsUI.t0(70368744177664L);
                    boolean z19 = (findMoreFriendsUI.Q & 512) == 0;
                    if (z18) {
                        if (findMoreFriendsUI.F) {
                            com.tencent.mm.ui.report.z.f196553b = "";
                            com.tencent.mm.ui.report.z.f196554c = "";
                            zVar.e(1L, 0L, com.tencent.mm.ui.report.z.b());
                        }
                        findMoreFriendsUI.f185066w.m("find_live_friends_by_near", false);
                        Preference preferenceH2 = findMoreFriendsUI.f185066w.h("find_live_friends_by_near");
                        kotlin.jvm.internal.o.e(preferenceH2, "null cannot be cast to non-null type com.tencent.mm.ui.FinderIconViewTipPreference");
                        FinderIconViewTipPreference finderIconViewTipPreference = (FinderIconViewTipPreference) preferenceH2;
                        com.tencent.mm.sdk.platformtools.m2.j("NearbyEntryPreferenceMgr", "updateNearbyLiveFriendsEntry", null);
                        if ((z19 ? yv0.w.fa().e1() : 0) <= 0) {
                            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FIRST_SHOW_NEARBY_REDDOT_BOOLEAN_SYNC;
                            if (r2VarD.o(y2Var, true) && ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().A()) {
                                com.tencent.mm.sdk.platformtools.m2.j("NearbyEntryPreferenceMgr", "updateNearbyLiveFriendsEntry: add nearby new red dot", null);
                                com.tencent.mm.plugin.finder.extension.reddot.w9 w9Var = (com.tencent.mm.plugin.finder.extension.reddot.w9) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().j0();
                                w9Var.getClass();
                                lk2 lk2Var = new lk2();
                                lk2Var.f404138h = String.valueOf(nt0.kc.c());
                                lk2Var.f404134d = 100000;
                                lk2Var.f404135e = 1011;
                                kr2 kr2Var = new kr2();
                                kr2Var.f403372d = 6;
                                kr2Var.f403376h = 1;
                                kr2Var.f403377i = "NearbyEntrance";
                                lk2Var.f404137g.add(kr2Var);
                                w9Var.f100192a.D0(lk2Var, "addNearbyNewRedDot");
                                rg0.j1.u().d().x(y2Var, Boolean.FALSE);
                            }
                        }
                        kVar.a(finderIconViewTipPreference, z19);
                        kVar.b(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().A());
                        i = 1;
                    } else {
                        findMoreFriendsUI.f185066w.m("find_live_friends_by_near", true);
                        com.tencent.mm.sdk.platformtools.m2.s("NearbyEntryPreferenceMgr", "updateNearbyLiveFriendsEntry return for openNearbyLiveFriends:%s", Boolean.valueOf(z18));
                    }
                } else {
                    findMoreFriendsUI.f185066w.m("find_live_friends_by_near", true);
                    androidx.lifecycle.k0 k0Var = kVar.f11125c;
                    if (k0Var != null) {
                        ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).getClass();
                        com.tencent.mm.plugin.finder.extension.reddot.k9.f99852d.removeObserver(k0Var);
                    }
                    boolean z26 = (findMoreFriendsUI.Q & 512) == 0;
                    oq4.l.g("nearby");
                    com.tencent.mm.sdk.platformtools.m2.j("NearbyEntryPreferenceMgr", "updateNearbyFriendsEntry enableNearbyFriends:" + z26 + ", nearbyPluginInstalled:true", null);
                    if (z26) {
                        findMoreFriendsUI.f185066w.m("find_friends_by_near", false);
                        Preference preferenceH3 = findMoreFriendsUI.f185066w.h("find_friends_by_near");
                        kotlin.jvm.internal.o.e(preferenceH3, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.IconPreference");
                        IconPreference iconPreference = (IconPreference) preferenceH3;
                        LbsroomLogicEvent lbsroomLogicEvent = new LbsroomLogicEvent();
                        lbsroomLogicEvent.f51813g.f213917a = 7;
                        lbsroomLogicEvent.e();
                        boolean z27 = lbsroomLogicEvent.f51814h.f213995a;
                        Context context = kVar.f11123a;
                        if (z27) {
                            iconPreference.a0(8);
                        } else {
                            iconPreference.a0(0);
                            Drawable drawableE = gk.e(context, R.raw.icons_filled_footstep, context.getResources().getColor(R.color.eb));
                            iconPreference.Q = drawableE;
                            iconPreference.f186157q1 = null;
                            iconPreference.P = -1;
                            ImageView imageView = iconPreference.R;
                            if (imageView != null) {
                                imageView.setImageDrawable(drawableE);
                            }
                            iconPreference.f0(lk.e(context, R.dimen.cs), lk.e(context, R.dimen.cs));
                        }
                        int iE1 = yv0.w.fa().e1();
                        if (!oo4.a.c() || oo4.a.b()) {
                            if (iE1 > 0) {
                                iconPreference.g0(0);
                                int iB = com.tencent.mm.ui.tools.tb.b(context, iE1);
                                iconPreference.U = "" + iE1;
                                iconPreference.V = iB;
                                com.tencent.mm.ui.report.z.c(iE1);
                            } else {
                                iconPreference.g0(8);
                                iconPreference.U = "";
                                iconPreference.V = -1;
                            }
                        } else if (iE1 > 0) {
                            iconPreference.i0(0);
                            com.tencent.mm.ui.report.z.c(iE1);
                        } else {
                            iconPreference.i0(8);
                        }
                        i = 1;
                    } else {
                        findMoreFriendsUI.f185066w.m("find_friends_by_near", true);
                        if (!findMoreFriendsUI.u0()) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 5L, 1L);
                        }
                    }
                }
            }
        }
        if (i != 0) {
            this.S++;
        }
    }

    public final void d0(Intent intent, String str) {
        if (intent != null) {
            intent.removeExtra("key_yreportsdk_reddot_info");
        }
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().H()) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "bindRedDotInfoInFinderLive cost[%d] size[%d]", Long.valueOf(SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime()), Integer.valueOf(P0(intent, str, null)));
        }
    }

    public final void d1() {
        if (X0()) {
            this.f185066w.m("find_friends_by_search", true);
            if (u0()) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 4L, 1L);
            return;
        }
        this.S++;
        this.f185066w.m("find_friends_by_search", false);
        try {
            ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
            JSONObject jSONObjectD = mh4.i2.d("discoverSearchEntry");
            String strOptString = jSONObjectD.optString("wording");
            jSONObjectD.optString("androidIcon");
            WebSearchTipPreference webSearchTipPreference = (WebSearchTipPreference) this.f185066w.h("find_friends_by_search");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                webSearchTipPreference.S(getString(R.string.cg4));
            } else {
                webSearchTipPreference.S(strOptString);
            }
            webSearchTipPreference.r0(this.f185066w);
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(webSearchTipPreference);
            d30.l0 l0Var = this.f185065v1;
            p5 p5Var = new p5(this);
            webSearchTipPreference.V1 = l0Var;
            webSearchTipPreference.W1 = p5Var;
            webSearchTipPreference.m0();
            ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).getClass();
            if (!ub0.q.f371789n) {
                h0(webSearchTipPreference, null, false, null, null, false, null, null);
                mh4.a3 a3Var = mh4.a3.f305013d;
                com.tencent.mm.sdk.platformtools.x3.h(new m4(this, webSearchTipPreference, a3Var.f305014a));
                if (LauncherUI.getCurrentTabIndex() == 2) {
                    a3Var.a(1);
                    return;
                }
                return;
            }
            v55.d1 d1Var = this.f185059s1;
            if (!d1Var.c()) {
                tb0.a1 a1Var = (tb0.a1) bv4.n0.c(tb0.a1.class);
                at4.a aVar = (at4.a) d1Var.b();
                sb0.a3 a3Var2 = (sb0.a3) a1Var;
                ft4.f fVarDa = a3Var2.da();
                ft4.f fVarDa2 = (fVarDa != null && (fVarDa.getState() instanceof ub0.x)) ? a3Var2.da() : null;
                if (fVarDa2 != null) {
                    fVarDa2.o0(this, new sb0.z2(a3Var2, aVar));
                }
            }
            ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Ca(new tb0.j1("FindMoreFriendsUI<updateSearchEntry>"));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "updateSearchEntry, start observing WebSearchState.", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FindMoreFriendsUI", e16, "update search entry exception!", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e0(wq4.kr2 r31, com.tencent.mm.ui.FinderIconViewTipPreference r32, boolean r33, boolean r34, boolean r35, wq4.kr2 r36) {
        /*
            Method dump skipped, instructions count: 1281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.FindMoreFriendsUI.e0(wq4.kr2, com.tencent.mm.ui.FinderIconViewTipPreference, boolean, boolean, boolean, wq4.kr2):void");
    }

    public final void e1() {
        boolean zB;
        IconPreference iconPreference = (IconPreference) this.f185066w.h("find_friends_by_shake");
        if (iconPreference == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FindMoreFriendsUI", "updateShakeEntry prefShake null and return", null);
            return;
        }
        boolean z16 = true;
        if (((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).Ca()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FindMoreFriendsUI", "updateShakeEntry enable ting and hide shake", null);
            this.f185066w.m("find_friends_by_shake", true);
            return;
        }
        if (!((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).fa()) {
            this.f185066w.m("find_friends_by_shake", true);
            return;
        }
        boolean z17 = (this.Q & 256) == 0;
        oq4.l.g("shake");
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "openShake %s, plugin installed %s, isTeenMode:%s", Boolean.valueOf(z17), Boolean.TRUE, Boolean.valueOf(zIsTeenMode));
        if (!z17 || zIsTeenMode) {
            this.f185066w.m("find_friends_by_shake", true);
            if (u0()) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 2L, 1L);
            return;
        }
        this.S++;
        this.f185066w.m("find_friends_by_shake", false);
        int iS0 = yv0.w.ga().S0() + qo4.s1.a().getShakeMessageUnreadCnt();
        if (iS0 > 0) {
            iconPreference.g0(0);
            int iB = com.tencent.mm.ui.tools.tb.b(getContext(), iS0);
            iconPreference.U = "" + iS0;
            iconPreference.V = iB;
        } else {
            iconPreference.g0(8);
            iconPreference.U = "";
            iconPreference.V = -1;
        }
        iconPreference.a0(8);
        qo4.s1.a().checkShakeCardEntrance();
        if (qo4.s1.a().isShakeCardEntranceOpen()) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            zB = ke0.a.g().b(262154, 266258);
        } else {
            zB = false;
        }
        if (zB) {
            String str = (String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_TEXT_STRING_SYNC, "");
            if (!TextUtils.isEmpty(str)) {
                iconPreference.i0(8);
                iconPreference.g0(0);
                iconPreference.U = "" + str;
                iconPreference.V = R.drawable.b8d;
            } else if (iS0 > 0) {
                iconPreference.i0(0);
            } else {
                iconPreference.i0(0);
                iconPreference.g0(8);
                iconPreference.U = "";
                iconPreference.V = -1;
            }
        } else {
            iconPreference.i0(8);
        }
        String str2 = (String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, null);
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        Boolean boolValueOf = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.m1((Boolean) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_IS_OPEN_BOOLEAN, null), false));
        int iIntValue = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IBEACON_SHAKE_TAB_DISPLAY_INT, 0)).intValue();
        if (!boolValueOf.booleanValue() || str2.equals("") || iS0 > 0 || zB) {
            iconPreference.h0(8);
        } else if (iIntValue == 0) {
            iconPreference.i0(8);
            iconPreference.h0(0);
            String[] strArrSplit = str2.split(",");
            if (strArrSplit.length > 0) {
                iconPreference.j0(strArrSplit[0], -1, Color.parseColor("#8c8c8c"));
            }
            iconPreference.k0(true);
            iconPreference.d0(8);
        } else if (iIntValue == 1) {
            iconPreference.h0(8);
            iconPreference.g0(0);
            iconPreference.K1 = true;
        }
        if (iS0 <= 0 && !zB) {
            z16 = false;
        }
        F0("find_friends_by_shake", z16);
    }

    public final void f0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "checkLookVisibility", null);
        if (!this.f186178h || !isAdded()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "checkLookVisibility preference not add", null);
            return;
        }
        try {
            if (com.tencent.mm.sdk.platformtools.i9.DiscoveryChannels.h()) {
                this.f185066w.m("find_friends_by_finder", true);
            }
            if (com.tencent.mm.sdk.platformtools.i9.DiscoveryChannelsLive.h() && com.tencent.mm.sdk.platformtools.a0.c()) {
                this.f185066w.m("find_friends_by_finder_live", true);
            }
            if (!y0()) {
                this.f185066w.m("find_friends_by_look", true);
                if (u0()) {
                    return;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 3L, 1L);
                return;
            }
            ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
            String strOptString = mh4.i2.d("discoverRecommendEntry").optString("wording");
            TopStoryIconViewTipPreference topStoryIconViewTipPreference = (TopStoryIconViewTipPreference) this.f185066w.h("find_friends_by_look");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                topStoryIconViewTipPreference.S(getString(R.string.cfz));
            } else {
                topStoryIconViewTipPreference.S(strOptString);
            }
            topStoryIconViewTipPreference.r0(this.f185066w);
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(topStoryIconViewTipPreference);
            d30.l0 l0Var = this.f185065v1;
            i4 i4Var = new i4(this);
            topStoryIconViewTipPreference.V1 = l0Var;
            topStoryIconViewTipPreference.W1 = i4Var;
            topStoryIconViewTipPreference.m0();
            this.S++;
            this.f185066w.m("find_friends_by_look", false);
            this.f185062u.c(topStoryIconViewTipPreference);
            o94.p pVar = (o94.p) ((o94.o) bv4.n0.c(o94.o.class));
            pVar.getClass();
            com.tencent.mm.sdk.platformtools.x3.i(new o94.r(pVar), 5000L);
            ((o94.p) ((o94.o) bv4.n0.c(o94.o.class))).da();
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
        }
    }

    public final void f1(boolean z16) {
        boolean zT0 = t0(4194304L);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        boolean z17 = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "openShoppingEntry %s, isTeenMode:%s", Boolean.valueOf(!zT0), Boolean.valueOf(zIsTeenMode));
        if (zT0 || zIsTeenMode) {
            this.f185066w.m("jd_market_entrance", true);
            if (u0()) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 7L, 1L);
            return;
        }
        if (qp4.r.a() == null) {
            z17 = true;
        } else if (com.tencent.mm.plugin.subapp.jdbiz.q.ga().Fa()) {
            this.S++;
            com.tencent.mm.plugin.subapp.jdbiz.o oVarCa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca();
            NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) this.f185066w.h("jd_market_entrance");
            normalIconNewTipPreference.S(com.tencent.mm.plugin.subapp.jdbiz.q.ga().sa());
            normalIconNewTipPreference.r0(this.f185066w);
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(normalIconNewTipPreference);
            d30.l0 l0Var = this.f185065v1;
            v4 v4Var = new v4(this);
            normalIconNewTipPreference.V1 = l0Var;
            normalIconNewTipPreference.W1 = v4Var;
            normalIconNewTipPreference.m0();
            boolean z18 = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ia() && oVarCa.e() && !oVarCa.d();
            ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).getClass();
            if (!((nt0.w1.i() & 512) != 512)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "JudgeRedDot dont show reddot! ReddotService interrupt", null);
                z18 = false;
            }
            if (!normalIconNewTipPreference.j(z18 && !(com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162243g) && com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162244h) && !oVarCa.f162242f))) {
                normalIconNewTipPreference.g0(8);
                normalIconNewTipPreference.i0(8);
                normalIconNewTipPreference.h0(8);
                normalIconNewTipPreference.k0(false);
                normalIconNewTipPreference.d0(8);
                if (z18) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162243g)) {
                        normalIconNewTipPreference.g0(8);
                        normalIconNewTipPreference.i0(8);
                        normalIconNewTipPreference.j0(oVarCa.f162243g, -1, -7566196);
                        normalIconNewTipPreference.h0(0);
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162244h)) {
                        Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(oVarCa.f162244h);
                        normalIconNewTipPreference.d0(0);
                        normalIconNewTipPreference.a0(0);
                        normalIconNewTipPreference.b0(0);
                        normalIconNewTipPreference.k0(false);
                        if (bitmapFa != null) {
                            this.C = null;
                            normalIconNewTipPreference.Y(bitmapFa);
                        } else {
                            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(oVarCa.f162244h, l0Var);
                            this.C = oVarCa.f162244h;
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162243g)) {
                            normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_ICON, true);
                        } else {
                            normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON, true);
                        }
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162243g)) {
                        normalIconNewTipPreference.k0(true);
                        normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE, true);
                    } else if (oVarCa.f162242f) {
                        normalIconNewTipPreference.i0(0);
                        normalIconNewTipPreference.U = "";
                        normalIconNewTipPreference.V = -1;
                        normalIconNewTipPreference.g0(8);
                        normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, true);
                    } else {
                        normalIconNewTipPreference.m0();
                    }
                } else {
                    normalIconNewTipPreference.m0();
                }
                F0("jd_market_entrance", z18);
            }
            if (z16) {
                this.f185066w.notifyDataSetChanged();
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_JD_ENTRANCE_RESET_EXPOSURE_FLAG_BOOLEAN_SYNC;
            boolean zO = r2VarD.o(y2Var, false);
            if (!u0() || zO) {
                String strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ba().f162234a;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strYa)) {
                    strYa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().ya();
                }
                rg0.j1.u().d().x(y2Var, Boolean.FALSE);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(931, 12);
                g0Var.c(11178, strYa, com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca().f162238b, Integer.valueOf(n0()), 2);
            }
        } else {
            String strSa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().sa();
            String strMa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().ma();
            if (!u0() && com.tencent.mm.sdk.platformtools.k2.l()) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(strSa)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(931, 2);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(strMa)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(931, 4);
                }
            }
            z17 = true;
        }
        this.f185066w.m("jd_market_entrance", z17);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) throws Resources.NotFoundException {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "onNotifyChange(MStorageEx)", null);
        if (LauncherUI.getCurrentTabIndex() == 2) {
            boolean z17 = true;
            if (this.N != nt0.w1.q()) {
                this.N = nt0.w1.q();
                z16 = true;
            } else {
                z16 = false;
            }
            if (this.P != nt0.w1.k()) {
                this.P = nt0.w1.k();
                z16 = true;
            }
            if (this.Q != nt0.w1.o()) {
                this.Q = nt0.w1.o();
                z16 = true;
            }
            if (this.R != nt0.w1.i()) {
                this.R = nt0.w1.i();
            } else {
                z17 = z16;
            }
            if (z17) {
                i1();
            }
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == 68377) {
                h1();
            }
            if (y0Var instanceof com.tencent.mm.storage.q3) {
                this.f185066w.notifyDataSetChanged();
            }
        }
    }

    @Override // nt0.h8
    public void g0(long j16) {
    }

    public final void h0(final WebSearchTipPreference webSearchTipPreference, String str, final boolean z16, final com.tencent.mm.plugin.finder.extension.reddot.ra raVar, final kr2 kr2Var, final boolean z17, final com.tencent.mm.plugin.finder.extension.reddot.ra raVar2, final kr2 kr2Var2) {
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.ui.FindMoreFriendsUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                boolean z18;
                String str2;
                String str3;
                kr2 kr2Var3;
                kr2 kr2Var4 = kr2Var2;
                List list = FindMoreFriendsUI.K1;
                FindMoreFriendsUI findMoreFriendsUI = this.f185076d;
                findMoreFriendsUI.getClass();
                WebSearchTipPreference webSearchTipPreference2 = webSearchTipPreference;
                if (webSearchTipPreference2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FindMoreFriendsUI", "controlWebSearchRedDot, preference is null.", null);
                    return;
                }
                boolean z19 = true;
                if (!((webSearchTipPreference2.O2 == null || webSearchTipPreference2.P2 == null || webSearchTipPreference2.Q2 == null) ? false : true)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FindMoreFriendsUI", "controlWebSearchRedDot, preference hasn't bound view.", null);
                    return;
                }
                findMoreFriendsUI.F0("find_friends_by_search", false);
                ((i90.w0) bv4.n0.c(i90.w0.class)).getClass();
                if (!z17 || kr2Var4 == null) {
                    z18 = false;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "controlWebSearchRedDot, showing mentionEntrance, counter: " + kr2Var4.f403373e, null);
                    f96 f96Var = new f96();
                    f96Var.f398894d = kr2Var4.f403373e;
                    webSearchTipPreference2.k(true, f96Var);
                    ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Na("Search.MentionEntrance", true);
                    if (LauncherUI.getCurrentTabIndex() == 2 && findMoreFriendsUI.F) {
                        ((vb0.a) ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Fa()).b(raVar2, kr2Var4);
                    }
                    z18 = true;
                }
                if (!z16 || (kr2Var3 = kr2Var) == null) {
                    str2 = "Search.Entrance";
                    str3 = "Search.MentionEntrance";
                    z19 = z18;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "controlWebSearchRedDot, showing entrance.", null);
                    com.tencent.mm.plugin.finder.extension.reddot.ra raVar3 = raVar;
                    str2 = "Search.Entrance";
                    str3 = "Search.MentionEntrance";
                    findMoreFriendsUI.e0(kr2Var3, webSearchTipPreference2, false, true, raVar3 != null && raVar3.N.getInteger(19) == 1, kr2Var4);
                    ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Na(str2, true);
                    if (LauncherUI.getCurrentTabIndex() == 2 && findMoreFriendsUI.F) {
                        ((vb0.a) ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Fa()).b(raVar3, kr2Var3);
                    }
                }
                findMoreFriendsUI.F0("find_friends_by_search", z19);
                if (z19) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "controlWebSearchRedDot, no valid red-dot, hide it.", null);
                webSearchTipPreference2.k(false, new f96());
                webSearchTipPreference2.i(false);
                ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Na(str2, false);
                ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Na(str3, false);
            }
        };
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            runnable.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }

    public final void h1() throws Resources.NotFoundException {
        boolean z16;
        boolean z17 = (this.Q & 32768) == 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "openSns %s, plugin installed %s", Boolean.valueOf(z17), Boolean.TRUE);
        if (!z17) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SNS_ENTRY_SWITCH_INT;
            if (r2VarD.r(y2Var, 0) == 1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FindMoreFriendsUI", "opened sns entry recently", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(150, 71);
            } else if (rg0.j1.u().d().r(y2Var, 0) == -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "closed sns entry recently", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(150, 70);
            }
        }
        if (!z17) {
            this.f185066w.m("album_dyna_photo_ui_title", true);
            if (u0()) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(953L, 0L, 1L);
            return;
        }
        this.S++;
        this.f185066w.m("album_dyna_photo_ui_title", false);
        FriendSnsPreference friendSnsPreference = (FriendSnsPreference) this.f185066w.h("album_dyna_photo_ui_title");
        friendSnsPreference.T = lk.d(getContext(), R.attr.cx);
        boolean zN1 = com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(48, null));
        friendSnsPreference.g0(8);
        friendSnsPreference.b0(8);
        if (zN1) {
            friendSnsPreference.g0(0);
            friendSnsPreference.U = getString(R.string.wv);
            friendSnsPreference.V = R.drawable.asx;
        }
        String str = (String) nt0.n8.b().q().l(68377, null);
        this.f185068x = str;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && LauncherUI.getCurrentTabIndex() == 2 && nt0.n8.b().q().q(68419, 0) == 0) {
            rg0.j1.i();
            com.tencent.mm.plugin.sns.statistics.m0.a(2, (String) rg0.j1.u().d().l(68418, ""), this.f185071y);
            nt0.n8.b().q().w(68419, 1);
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SNS_MEDIA_COLLAPSE_SNS_ID_LONG, null);
        long jLongValue = objM == null ? 0L : ((Long) objM).longValue();
        Object[] objArr = new Object[1];
        String str2 = this.f185068x;
        if (str2 == null) {
            str2 = "";
        }
        objArr[0] = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "newer snsobj %s", objArr);
        friendSnsPreference.d0(0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f185068x)) {
            SnsMethodCalculate.markStartTimeMs("enableShowErrorIcon", "com.tencent.mm.plugin.sns.snstimeline.SnsPostActionFailedHandler");
            if (rg0.j1.b().m()) {
                Object objL = rg0.j1.u().d().l(589825, Boolean.FALSE);
                kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.Boolean");
                z16 = ((Boolean) objL).booleanValue() || jx3.n.f284547b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPostActionFailedHandler", "account hasInitialized, enableShowErrorIcon: show = [" + z16 + ']', null);
            } else {
                z16 = jx3.n.f284547b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPostActionFailedHandler", "enableShowErrorIcon: show = [" + z16 + ']', null);
            }
            SnsMethodCalculate.markEndTimeMs("enableShowErrorIcon", "com.tencent.mm.plugin.sns.snstimeline.SnsPostActionFailedHandler");
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "updateSnsEntry: show right icon warning", null);
                friendSnsPreference.m0(null);
                friendSnsPreference.Z(R.raw.tipsbar_icon_warning);
                friendSnsPreference.a0(0);
                friendSnsPreference.b0(8);
            } else if (jLongValue == 0 || !((pq3.u4) ((cw3.o0) bv4.n0.c(cw3.o0.class))).aa(jLongValue)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "updateSnsEntry: no right Image", null);
                friendSnsPreference.a0(8);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "updateSnsEntry: show RightProspect Collapsed", null);
                friendSnsPreference.a0(0);
                friendSnsPreference.b0(0);
                friendSnsPreference.Q1 = null;
                friendSnsPreference.P = -1;
                friendSnsPreference.R1 = jLongValue;
                if (jLongValue != 0 && friendSnsPreference.R != null) {
                    ((pq3.u4) ((cw3.o0) bv4.n0.c(cw3.o0.class))).fa(friendSnsPreference.R1, friendSnsPreference.R, friendSnsPreference.f186180d.hashCode());
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "updateSnsEntry: show RightAvatar", null);
            friendSnsPreference.a0(0);
            friendSnsPreference.b0(((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).ga() ? 0 : 8);
            friendSnsPreference.m0(this.f185068x);
        }
        if (cw3.q0.a() != null) {
            com.tencent.mm.plugin.sns.storage.r1 r1Var = (com.tencent.mm.plugin.sns.storage.r1) cw3.q0.a();
            r1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("isHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            boolean z18 = r1Var.f156382e;
            SnsMethodCalculate.markEndTimeMs("isHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            if (z18) {
                this.f185071y = 0;
            } else {
                this.f185071y = ((com.tencent.mm.plugin.sns.storage.r1) cw3.q0.a()).S0();
            }
        }
        if (this.f185071y != 0) {
            friendSnsPreference.g0(0);
            String str3 = this.f185071y + "";
            int iB = com.tencent.mm.ui.tools.tb.b(getContext(), this.f185071y);
            friendSnsPreference.U = str3;
            friendSnsPreference.V = iB;
        }
        friendSnsPreference.i0(8);
        friendSnsPreference.h0(8);
        new UnreadChangeEvent().e();
        F0("album_dyna_photo_ui_title", (com.tencent.mm.sdk.platformtools.x8.K0(this.f185068x) && this.f185071y == 0) ? false : true);
        boolean z19 = (com.tencent.mm.sdk.platformtools.x8.K0(this.f185068x) && this.f185071y == 0) ? false : true;
        wp2.c.f394225b = z19;
        sr.c.f358000b = z19;
        sr.c.f358005g = this.f185071y;
    }

    @Override // nt0.h8
    public void i0() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "notify comment change", null);
        if ((nt0.w1.o() & 32768) != 0) {
            return;
        }
        if (cw3.q0.a() != null) {
            this.f185071y = ((com.tencent.mm.plugin.sns.storage.r1) cw3.q0.a()).S0();
        }
        h1();
        this.f185066w.notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:488:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0ab4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i1() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.FindMoreFriendsUI.i1():void");
    }

    public void j0() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10958, "4");
        LauncherUI launcherUI = (LauncherUI) getContext();
        if (launcherUI != null) {
            launcherUI.V6().o("tab_find_friend");
        }
        Intent intent = new Intent();
        String strZb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Zb(com.tencent.mm.ui.report.z.b(), intent);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.c(strZb, 0);
        oo4.a.a(getContext(), intent);
    }

    public final synchronized void k0(QueryGameMessageEvent queryGameMessageEvent, GameIconViewTipPreference gameIconViewTipPreference, QueryGameMessageEvent queryGameMessageEvent2, String str, String str2, boolean z16) {
        fp fpVar = queryGameMessageEvent.f51984g;
        String str3 = fpVar.f212833d;
        int i16 = fpVar.f212834e;
        int i17 = fpVar.f212835f;
        boolean z17 = fpVar.f212836g;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3) && gameIconViewTipPreference != null && gameIconViewTipPreference.R != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, download entrance image : %s, width: %d, height: %d", str3, Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 <= 0 || i17 <= 0) {
                gameIconViewTipPreference.f0(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 32), is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 32));
            } else {
                gameIconViewTipPreference.f0(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, i16), is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, i17));
            }
            if (this.f185064v.b()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, skip download entrance image ", null);
                this.D = true;
                this.f185064v.c(queryGameMessageEvent);
                fp fpVar2 = queryGameMessageEvent.f51984g;
                R0(fpVar2.f212837h, fpVar2.f212830a, str2, z16);
                return;
            }
            fp fpVar3 = queryGameMessageEvent2.f51984g;
            long j16 = fpVar3.f212837h;
            int i18 = fpVar3.f212830a;
            GameMsgDownloadImgEvent gameMsgDownloadImgEvent = new GameMsgDownloadImgEvent();
            dl.te teVar = gameMsgDownloadImgEvent.f51712g;
            teVar.f214156a = 1;
            teVar.f214157b = str3;
            gameMsgDownloadImgEvent.e();
            if (gameMsgDownloadImgEvent.f51713h.f214240b) {
                String str4 = gameMsgDownloadImgEvent.f51713h.f214239a + rj.k.g(str3.getBytes());
                wu0.f fVar = new wu0.f();
                fVar.f417281b = true;
                fVar.f417285f = str4;
                vu0.a.b().k(str3, null, fVar.a(), new f5(this, gameMsgDownloadImgEvent), new j5(this, queryGameMessageEvent, z17, gameMsgDownloadImgEvent, gameIconViewTipPreference, i18, j16, str2, z16, str));
            }
        }
    }

    public final pp2.h9 l0(FinderIconViewTipPreference finderIconViewTipPreference) {
        String str;
        pp2.h9 h9Var = new pp2.h9();
        if (finderIconViewTipPreference == null) {
            return h9Var;
        }
        if (finderIconViewTipPreference.B2 == 999) {
            return finderIconViewTipPreference.E0();
        }
        int iD0 = finderIconViewTipPreference.D0();
        m70 m70Var = m70.NO_DSL_THUMBNAIL_CONTENT;
        if (iD0 == 0) {
            f96 f96Var = finderIconViewTipPreference.E2;
            if (!((f96Var == null || (str = f96Var.f398895e) == null || !str.equals(finderIconViewTipPreference.f185100b2.getResources().getString(R.string.esk))) ? false : true)) {
                m70Var = m70.NO_DSL_ORIGINAL_CONTENT;
            }
        } else if (finderIconViewTipPreference.D0() != 1) {
            m70Var = m70.NO_DSL_AUTO_ELLIPSE_CONTENT;
        }
        return new pp2.h9(m70Var, 0, false, "", finderIconViewTipPreference.K0(), null, null);
    }

    @Override // com.tencent.mm.ui.p7
    public void m() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "on tab switch in isTabSwitchInReport:%b isTabResumeReport:%b", Boolean.valueOf(this.I1), Boolean.valueOf(this.J1));
        eh0.e eVar = this.f185060t;
        eVar.b();
        eVar.f221313f = true;
        eVar.a().notify(ph5.b0.c(new eh0.a(eh0.b.f221303f, eVar)));
        eVar.c(eVar.f221312e && eVar.f221313f);
        this.F = true;
        this.H = true;
        this.L = true;
        T0();
        ol.j.f320412g.a(new u5(this));
        mh4.i2.f(null, 20, 0L, null, false);
        ((m53.v) ((n00.n) bv4.n0.c(n00.n.class))).aa(false);
        L0();
    }

    public final int n0() {
        if (qp4.r.a() != null) {
            com.tencent.mm.plugin.subapp.jdbiz.o oVarCa = com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ca();
            if (com.tencent.mm.plugin.subapp.jdbiz.q.ga().Ia() && oVarCa.e() && !oVarCa.d()) {
                if ("3".equals(oVarCa.f162237a) && !com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162251o)) {
                    return 6;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(oVarCa.f162243g)) {
                    return 3;
                }
                if (oVarCa.f162242f) {
                    return 2;
                }
            }
        }
        return 1;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean noActionBar() {
        return true;
    }

    public final FinderJumpInfo o0() {
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("FinderEntrance");
        if (raVarI0 == null) {
            return null;
        }
        kr2 kr2VarP0 = raVarI0.P0("FinderEntrance");
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) raVarI0.N.getCustom(20);
        if (kr2VarP0 == null || finderJumpInfo == null || finderJumpInfo.getJumpinfo_type() != 3 || !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().f0()) {
            return null;
        }
        return finderJumpInfo;
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.base.preference.MMPreferenceFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "onActivityCreated", null);
        if (this.F1 == null) {
            b15.h hVar = new b15.h(getContext(), this);
            this.F1 = hVar;
            hVar.e();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException, ClassNotFoundException {
        super.onConfigurationChanged(configuration);
        Z0();
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.D1 != null) {
            pp2.w8 w8Var = (pp2.w8) bv4.n0.c(pp2.w8.class);
            androidx.lifecycle.k0 observer = this.D1;
            ((dz0.x7) w8Var).getClass();
            kotlin.jvm.internal.o.g(observer, "observer");
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99852d.removeObserver(observer);
        }
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        if (h0Var != null) {
            h0Var.u(this.M);
        }
        if (this.C1 != null) {
            ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).da(this, this.C1, true);
        }
        b15.h hVar = this.F1;
        if (hVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveEntryPreferenceMgr", "onDestroy", null);
            hVar.f11118h.dead();
            hVar.f();
            this.F1 = null;
        }
        sr.a aVar = sr.b.f357998a;
        sr.b.f357998a = sr.a.f357986d;
        sr.c.f358000b = false;
        sr.c.f358001c = false;
        sr.c.f358002d = false;
        sr.c.f358004f = 0;
        sr.c.f358005g = 0;
        b15.q qVar = this.f185075z1;
        if (qVar != null) {
            pa0.k2 k2Var = (pa0.k2) ((vj.p8) bv4.n0.c(vj.p8.class));
            k2Var.getClass();
            b15.n listener = qVar.f11137d;
            kotlin.jvm.internal.o.g(listener, "listener");
            k2Var.f326004g.remove(listener);
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws Resources.NotFoundException {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "onNotifyChange(MStorage)", null);
        if (LauncherUI.getCurrentTabIndex() == 2) {
            boolean z17 = true;
            if (this.N != nt0.w1.q()) {
                this.N = nt0.w1.q();
                z16 = true;
            } else {
                z16 = false;
            }
            if (this.P != nt0.w1.k()) {
                this.P = nt0.w1.k();
                z16 = true;
            }
            if (this.Q != nt0.w1.o()) {
                this.Q = nt0.w1.o();
                z16 = true;
            }
            if (this.R != nt0.w1.i()) {
                this.R = nt0.w1.i();
            } else {
                z17 = z16;
            }
            if (z17) {
                i1();
            }
        }
    }

    public final int p0() throws Resources.NotFoundException, ClassNotFoundException {
        int i16;
        int iA = nk.a(getContext());
        int i17 = nk.i(getContext(), -1);
        View viewFindViewById = getView().getRootView().findViewById(R.id.ei);
        if (oj.X()) {
            return viewFindViewById != null ? iA + viewFindViewById.getTop() : iA + i17;
        }
        int i18 = Build.VERSION.SDK_INT;
        boolean zIsInMultiWindowMode = LauncherUI.getInstance() != null ? LauncherUI.getInstance().isInMultiWindowMode() : false;
        if (!zIsInMultiWindowMode) {
            SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
            if (((sharedPreferencesD != null ? sharedPreferencesD.getBoolean("Main_need_read_top_margin", false) : false) || i18 >= 31) && (i16 = sharedPreferencesD.getInt("Main_top_marign", -1)) >= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "getTopHeight statusHeight:%s, topMargin:%s", Integer.valueOf(i17), Integer.valueOf(i16));
                return iA + i16;
            }
        }
        if (zIsInMultiWindowMode) {
            i17 = viewFindViewById != null ? viewFindViewById.getTop() : 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "getTopHeight statusHeight:%s, isInMultiWindowMode:%s", Integer.valueOf(i17), Boolean.valueOf(zIsInMultiWindowMode));
        return iA + i17;
    }

    public final void q0() throws JSONException {
        sr.a aVar = sr.b.f357998a;
        sr.b.f357998a = sr.a.f357992m;
        if (!com.tencent.mm.plugin.websearch.o1.g(1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "fts h5 template not avail", null);
            return;
        }
        ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
        String strOptString = mh4.i2.d("discoverRecommendEntry").optString("wording");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "empty query", null);
            return;
        }
        this.f185073y1 = true;
        Bundle bundle = new Bundle();
        bundle.putBoolean("isNewLifeRedDotEntranceShow", f60.b0.f226066f);
        bundle.putBoolean("isNewLifeRedDotMentionEntranceShow", f60.b0.f226067g);
        bundle.putBoolean("isRecentNewLifeRedDotMentionEntranceShow", f60.b0.f226068h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "look one look clikced, isNewLifeRedDotEntranceShow: %b, isNewLifeRedDotMentionEntranceShow: %b isRecentNewLifeRedDotMentionEntranceShow: %b", Boolean.valueOf(f60.b0.f226066f), Boolean.valueOf(f60.b0.f226067g), Boolean.valueOf(f60.b0.f226068h));
        Activity context = getContext();
        wu0.g gVar = o94.u.f317452a;
        o94.u.u(context, 21, bundle, "", new HashMap());
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ga("labs_browse");
        OnSearchSearchBoxCtrlInfoChangedEvent onSearchSearchBoxCtrlInfoChangedEvent = new OnSearchSearchBoxCtrlInfoChangedEvent();
        onSearchSearchBoxCtrlInfoChangedEvent.f51928g.f212429a = 0;
        onSearchSearchBoxCtrlInfoChangedEvent.e();
        mh4.e3.a(21, strOptString);
        mh4.e3.f(21, 0);
        ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().I();
        f60.x xVar = (f60.x) bv4.n0.c(f60.x.class);
        boolean z16 = f60.b0.f226066f;
        boolean z17 = f60.b0.f226067g;
        fc3.n0 n0Var = (fc3.n0) xVar;
        n0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotClick [%b] [%b]", Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z16) {
            n0Var.Fa("NewLife.Entrance", 1);
        }
        if (z17) {
            n0Var.Fa("NewLife.MentionEntrance", 1);
            n0Var.Fa("NewLife.OfficialMsgEntrance", 1);
            n0Var.Fa("K1k.MentionEntrance", 1);
        }
        int iS = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().s();
        if (iS > 0) {
            f60.x xVar2 = (f60.x) bv4.n0.c(f60.x.class);
            String str = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().r().f398926d;
            fc3.n0 n0Var2 = (fc3.n0) xVar2;
            n0Var2.getClass();
            HashMap map = new HashMap();
            map.put("view_id", "ws_reddot");
            map.put("tipsid", str);
            map.put("show_path", "wesee");
            map.put("message_num", Integer.valueOf(iS));
            n0Var2.ya("view_clk", null, map, false);
        }
    }

    public final void r0(boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17065, 1, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), Integer.valueOf(this.f185056q1.ordinal()), rg0.j1.u().d().m(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_IMG_URL_STRING, ""), rg0.j1.u().d().m(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TEXT_STRING, ""), rg0.j1.u().d().m(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TYPE_STRING, "0"));
        if (this.f185056q1.equals(v5.TYPE_NEW_HINT)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_NEW_RED_DOT_TAG_BOOLEAN, Boolean.FALSE);
            this.f185056q1 = v5.TYPE_NONE;
            IconPreference iconPreference = (IconPreference) this.f185066w.h("my_life_around");
            iconPreference.g0(8);
            iconPreference.U = "";
            iconPreference.V = -1;
        }
        boolean zBooleanValue = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TAG_BOOLEAN, Boolean.FALSE)).booleanValue();
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ga("labs_nearbylife");
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).getClass();
        dl4.q qVar = dl4.q.f214902c;
        String str = qVar.b("labs_nearbylife").field_WeAppUser;
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).getClass();
        int i16 = qVar.b("labs_nearbylife").field_WeAppDebugMode;
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1112;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(getContext(), str, null, i16, 0, (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("LifeAppEntranceBringRedDot", 0) == 0 || !zBooleanValue) ? null : "?hasRedDot=true", appBrandStatObject);
    }

    public final void s0() throws JSONException {
        HashMap mapH;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.protobuf.g byteString2;
        if (!com.tencent.mm.plugin.websearch.o1.g(0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "fts h5 template not avail", null);
            return;
        }
        ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
        String strOptString = mh4.i2.d("discoverSearchEntry").optString("wording");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "empty title", null);
            return;
        }
        this.f185070x1 = true;
        ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Fa(20, 0);
        sb0.a3 a3Var = (sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class));
        a3Var.getClass();
        if (ub0.q.f371789n) {
            pp2.z8 z8VarKe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke();
            tb0.y0 y0VarFa = a3Var.Fa();
            String[] strArr = {"Search.Entrance", "Search.MentionEntrance"};
            int i16 = 0;
            for (int i17 = 2; i16 < i17; i17 = 2) {
                String str = strArr[i16];
                if (a3Var.Ka(str)) {
                    com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = z8VarKe.I0(str);
                    kr2 kr2VarP0 = raVarI0 == null ? null : raVarI0.P0(str);
                    vb0.a aVar = (vb0.a) y0VarFa;
                    aVar.getClass();
                    if (raVarI0 == null || kr2VarP0 == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearchRedDotReporter", "reportClicked, invalid params, ctrInfo: " + raVarI0 + ", showInfo: " + kr2VarP0, null);
                    } else {
                        aVar.a("view_clk", raVarI0, kr2VarP0, null);
                    }
                }
                i16++;
            }
        } else {
            mh4.a3.f305013d.a(2);
        }
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ga("labs1de6f3");
        mh4.e3.c("", 0, 0, 20);
        ub0.q.I3(a3Var);
        if (ub0.q.f371789n) {
            HashMap map = new HashMap();
            map.put("enableUniformReddot", "1");
            pp2.z8 z8VarKe2 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke();
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI02 = z8VarKe2.I0("Search.Entrance");
            if (raVarI02 != null) {
                JSONObject jSONObject = new JSONObject();
                String str2 = raVarI02.field_tipsId;
                if (str2 == null) {
                    str2 = "";
                }
                JSONObject jSONObjectPutOpt = jSONObject.putOpt("redPointMsgId", str2);
                kq2 kq2VarK0 = raVarI02.K0();
                String strI = (kq2VarK0 == null || (byteString2 = kq2VarK0.getByteString(4)) == null) ? null : byteString2.i();
                if (strI == null) {
                    strI = "";
                }
            }
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI03 = z8VarKe2.I0("Search.MentionEntrance");
            if (raVarI03 != null) {
                JSONObject jSONObject2 = new JSONObject();
                String str3 = raVarI03.field_tipsId;
                if (str3 == null) {
                    str3 = "";
                }
                JSONObject jSONObjectPutOpt2 = jSONObject2.putOpt("redPointMsgId", str3);
                kq2 kq2VarK02 = raVarI03.K0();
                String strI2 = (kq2VarK02 == null || (byteString = kq2VarK02.getByteString(4)) == null) ? null : byteString.i();
                map.put("numberReddotParams", jSONObjectPutOpt2.putOpt("byPassInfo", strI2 != null ? strI2 : "").toString());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "getRedDotWebQueryParams, commonSyncRedDot enabled, redDotParamsMap: " + map, null);
            mapH = map;
        } else {
            oh5.l[] lVarArr = new oh5.l[1];
            mh4.z2 z2Var = mh4.a3.f305013d.f305014a;
            String str4 = z2Var != null ? z2Var.f305336a : null;
            lVarArr[0] = new oh5.l("redPointMsgId", str4 != null ? str4 : "");
            mapH = ph5.c1.h(lVarArr);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "getRedDotWebQueryParams, commonSyncRedDot not enabled, h5RedDotParams: " + mapH, null);
        }
        Map mapIa = a3Var.Ia(20, true, 0, null);
        ((HashMap) mapIa).putAll(mapH);
        if (a3Var.Pa(getContext(), 20, mapIa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "goToSearchOneSearch, started LiteApp.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "goToSearchOneSearch, start LiteApp failed, using WebView.", null);
            ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            String strF = mh4.l2.f(20);
            String strC = ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).c(20, 0, true);
            HashMap map2 = new HashMap();
            map2.put("sessionId", strF);
            map2.put("inputMarginTop", "32");
            map2.put("inputMarginLeftRight", "24");
            map2.put("inputHeight", "48");
            if (strC != null && !strC.isEmpty()) {
                map2.put("educationTab", Uri.encode(strC));
            }
            map2.put("clickType", "0");
            map2.putAll(mapH);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "goToSearchOneSearch, start WebView, params: " + map2, null);
            ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).sa(getContext(), 20, "", strF, true, map2, false, Integer.MAX_VALUE, strOptString, 0);
        }
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262049d);
        mh4.a3 a3Var2 = mh4.a3.f305013d;
        a3Var2.getClass();
        a3Var2.f305014a = new mh4.z2();
        a3Var2.b();
        sr.a aVar2 = sr.b.f357998a;
        sr.b.f357998a = sr.a.f357993n;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.p7
    public void t() throws JSONException {
        eh0.e eVar = this.f185060t;
        eVar.b();
        eVar.f221313f = false;
        eVar.a().notify(ph5.b0.c(new eh0.a(eh0.b.f221304g, eVar)));
        eVar.c(false);
        this.F = false;
        this.I1 = false;
        this.J1 = false;
        this.H = false;
        this.L = false;
        mh4.a3.f305013d.f305016c = null;
        vb0.a aVar = (vb0.a) ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Fa();
        aVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchRedDotReporter", "resetAllExpose", null);
        ((ConcurrentHashMap) aVar.f380740a).clear();
        ((ConcurrentHashMap) aVar.f380741b).clear();
        ((pa0.a4) ((vj.f9) bv4.n0.c(vj.f9.class))).getClass();
        ((ConcurrentHashMap) w84.c.f389854b).clear();
        ((m53.v) ((n00.n) bv4.n0.c(n00.n.class))).aa(true);
        T0();
        M0();
    }

    public boolean t0(long j16) {
        return (j16 & this.P) != 0;
    }

    public boolean u0() {
        return com.tencent.mm.sdk.platformtools.x8.T0(rg0.j1.u().d().t(com.tencent.mm.storage.y2.FIND_MORE_UI_ENTRY_LAST_REPORT_TIME_LONG_SYNC, 0L), this.f185058s);
    }

    public final boolean v0() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_jd_entrance_declare, 0);
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_JD_ENTRANCE_DECLARE_CLICK_BOOLEAN_SYNC, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "show declare needShow %d, hasShow %s", Integer.valueOf(iSa), Boolean.valueOf(zO));
        return (iSa == 0 || zO) ? false : true;
    }

    public final boolean w0() {
        boolean zXg = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        boolean z16 = !t0(34359738368L);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        int iX7 = ((l44.a0) bv4.n0.c(l44.a0.class)).X7();
        boolean z17 = zIsTeenMode && iX7 == 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[isShowFinderEntrance] show:%s open:%s, isTeenMode:%s teenModeFinderOption:%s isTeenModeAndNothing:%s", Boolean.valueOf(zXg), Boolean.valueOf(z16), Boolean.valueOf(zIsTeenMode), Integer.valueOf(iX7), Boolean.valueOf(z17));
        return zXg && z16 && !z17;
    }

    public final boolean y0() {
        boolean zD = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().D();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[isShowTopStoryEntrance] show:%s ", Boolean.valueOf(zD));
        return zD;
    }

    public final void z0(boolean z16, boolean z17) throws JSONException {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        FinderIconViewTipPreference finderIconViewTipPreference;
        int iWe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).we();
        ql3.f.INSTANCE.idkeyStat(1279L, 0L, 1L, false);
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f185066w;
        pp2.h9 dslRenderInfo = (h0Var == null || (finderIconViewTipPreference = (FinderIconViewTipPreference) h0Var.h("find_friends_by_finder")) == null) ? null : finderIconViewTipPreference.E0();
        Intent intent = new Intent();
        String strRb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(1, 1, iWe, intent);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        String strD = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.d(strRb, 0, 0, dslRenderInfo);
        intent.putExtra("key_red_dot_id", strD);
        if (z16) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            String strG = kotlin.jvm.internal.i0.a(FinderSelfUI.class).g();
            if (strG == null) {
                strG = "";
            }
            intent.putExtra("KEY_ROUTE_TO_PAGE", strG);
        } else if (z17) {
            intent.putExtra("KEY_ROUTE_TO_TOPIC", true);
        }
        intent.putExtra("KEY_FROM_PATH", "FinderEntrance");
        intent.removeExtra("key_yreportsdk_reddot_info");
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().f0()) {
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "bindRedDotInfoInFinder cost[%d] size[%d]", Long.valueOf(SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime()), Integer.valueOf(P0(intent, "FinderEntrance", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().i0("FinderMentionEntrance", "reddot_", "_left", "push_type;scene;live_sub_recall_type;order_uid;enter_action;put_strategy;"))));
        }
        intent.putExtra("isEnableShowUnreadFeed", true);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.z(getContext(), intent, true);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Fd(strRb, "Enter");
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        f3Var.getClass();
        DiscoverFinderClickStruct discoverFinderClickStruct = new DiscoverFinderClickStruct();
        discoverFinderClickStruct.f53098n = discoverFinderClickStruct.b("ContextId", strRb, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        discoverFinderClickStruct.f53097m = discoverFinderClickStruct.b("SessionId", strYa, true);
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA;
        discoverFinderClickStruct.f53095k = l0Var.E3();
        androidx.lifecycle.c1 c1VarA2 = uVar.e(dz0.w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        to2.c0 c0Var = (to2.c0) c1VarA2;
        discoverFinderClickStruct.f53090f = c0Var.A3() ? 1L : 0L;
        z43 z43Var = c0Var.f366176e;
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        if (z43Var != null) {
            discoverFinderClickStruct.f53089e = 1L;
            f0Var = f0Var3;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            discoverFinderClickStruct.f53089e = 0L;
        }
        if (strD != null) {
            discoverFinderClickStruct.f53088d = 1L;
            discoverFinderClickStruct.f53096l = discoverFinderClickStruct.b("EnterRedDotId", strD, true);
            discoverFinderClickStruct.f53094j = 0L;
            discoverFinderClickStruct.f53093i = 0L;
            discoverFinderClickStruct.f53091g = 0L;
            discoverFinderClickStruct.f53092h = 0L;
            discoverFinderClickStruct.f53099o = 1L;
            f0Var2 = f0Var3;
        } else {
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            discoverFinderClickStruct.f53088d = 0L;
            discoverFinderClickStruct.f53096l = discoverFinderClickStruct.b("EnterRedDotId", "", true);
            discoverFinderClickStruct.f53099o = l0Var.F3(l0Var.E3()) ? 2L : 1L;
            long j16 = l0Var.A3(3).f366222e;
            if (j16 < 0) {
                j16 = 0;
            }
            discoverFinderClickStruct.f53091g = j16;
            long j17 = l0Var.A3(2).f366222e;
            if (j17 < 0) {
                j17 = 0;
            }
            discoverFinderClickStruct.f53093i = j17;
            long j18 = l0Var.A3(1).f366222e;
            if (j18 < 0) {
                j18 = 0;
            }
            discoverFinderClickStruct.f53092h = j18;
            long j19 = l0Var.A3(4).f366222e;
            discoverFinderClickStruct.f53094j = j19 >= 0 ? j19 : 0L;
        }
        discoverFinderClickStruct.k();
        f3Var.Dg(discoverFinderClickStruct);
        wp2.c.a("finder");
        sr.a aVar = sr.b.f357998a;
        sr.b.f357998a = sr.a.f357988f;
    }
}
