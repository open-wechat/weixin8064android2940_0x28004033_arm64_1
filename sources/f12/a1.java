package f12;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveCdnUserEnterLiveTimeCostStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.assist.k9;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.jb;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.pa;
import dz0.qa;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import nt0.kc;
import org.json.JSONException;
import pp2.n4;
import qb2.a8;
import qb2.b8;
import qb2.c8;
import qb2.d4;
import qb2.d8;
import qb2.e8;
import qb2.f8;
import qb2.k4;
import qb2.n7;
import qb2.nc;
import qb2.p7;
import qb2.r7;
import qb2.t7;
import qb2.v7;
import qb2.x7;
import uk2.b3;
import uk2.i3;
import wq4.al2;
import wq4.c22;
import wq4.jp1;
import wq4.jt1;
import wq4.rv1;
import x52.nl;
import yc2.q3;

@cv4.b
/* loaded from: classes3.dex */
public final class a1 extends bv4.w implements qa {

    /* renamed from: d */
    public boolean f225458d;

    public Object Ba(String imageUrl, String str, Continuation continuation) {
        i3 i3Var = i3.f373753a;
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m()) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            dm.i iVar = new dm.i();
            iVar.f214947d = "task_FinderCdnDownloader";
            w6.f(r6Var.q());
            w6.v(r6Var.q());
            qb2.w6 w6Var = qb2.w6.f335063a;
            kotlin.jvm.internal.o.g(imageUrl, "imageUrl");
            boolean z16 = false;
            try {
                String host = new URL(imageUrl).getHost();
                int iF = com.tencent.mm.network.n.f(host, false, new ArrayList());
                int iF2 = com.tencent.mm.network.n.f(host, true, new ArrayList());
                char[] cArr = z2.f182641a;
                iVar.field_mediaId = z2.b(imageUrl.getBytes());
                iVar.f214940u1 = imageUrl;
                iVar.f214941v1 = host;
                iVar.f214943x1 = str;
                iVar.A1 = iF;
                iVar.B1 = iF2;
                iVar.C1 = false;
                iVar.D1 = "" + com.tencent.mm.sdk.platformtools.v0.f182545a.c();
                iVar.E1 = "";
                iVar.G1 = 150;
                iVar.H1 = 20201;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "attachPagTaskInfo imageUrl:%s", imageUrl);
                z16 = true;
            } catch (MalformedURLException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLiveGiftLoader", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveGiftLoader", "attachPagTaskInfo fail:" + e16, null);
            }
            if (z16) {
                iVar.f214949f = new b3(new kotlin.jvm.internal.c0(), nVar);
                if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(iVar)) {
                    com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "fetchEcResource SubCoreCdnTransport addRecvTask " + imageUrl + ' ' + str + " suc", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("ShoppingUtil", "fetchEcResource SubCoreCdnTransport addRecvTask " + imageUrl + ' ' + str + " failed", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("ShoppingUtil", "fetchEcResource attachSnsImgTaskInfo " + imageUrl + " failed", null);
                Result.Companion companion2 = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public LinkedList Ca(BaseFeedLoader baseFeedLoader, int i16, int i17) {
        DataBuffer<T> dataListJustForAdapter;
        int size = (baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == 0) ? 0 : dataListJustForAdapter.size();
        int i18 = i17 >= size ? size - 1 : i17 < i16 ? i16 : i17;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.filterData", "filterData firstItemPos:" + i16 + " lastItemPos:" + i17, null);
        boolean z16 = true;
        if (!(i16 >= 0 && i16 < size) || baseFeedLoader == null) {
            return null;
        }
        try {
            DataBuffer<T> dataListJustForAdapter2 = baseFeedLoader.getDataListJustForAdapter();
            if (dataListJustForAdapter2 == 0) {
                return null;
            }
            if (dataListJustForAdapter2.size() <= i18) {
                z16 = false;
            }
            List list = z16 ? dataListJustForAdapter2 : null;
            if (list != null) {
                return new LinkedList(ph5.n0.A0(list, new ji5.k(i16, i18)));
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.filterData", e16, "filterData fail", new Object[0]);
            return null;
        }
    }

    public int Fa(int i16) {
        ArrayList arrayList;
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        List createNoticeList = com.tencent.mm.plugin.finder.feed.model.j1.f102219d;
        kotlin.jvm.internal.o.f(createNoticeList, "createNoticeList");
        synchronized (createNoticeList) {
            arrayList = new ArrayList();
            for (Object obj : createNoticeList) {
                if (((rv1) obj).getInteger(14) == i16) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList.size();
    }

    public rv1 Ia(String userName, String noticeId) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        return com.tencent.mm.plugin.finder.feed.model.j1.f102216a.e(userName, noticeId);
    }

    public String Ka() {
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        StringBuffer stringBuffer = new StringBuffer();
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.feed.model.j1.f102217b;
        synchronized (concurrentHashMap) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                Iterator it = ((ArrayList) entry.getValue()).iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.finder.feed.model.g1 g1Var = (com.tencent.mm.plugin.finder.feed.model.g1) it.next();
                    stringBuffer.append("[");
                    stringBuffer.append((String) entry.getKey());
                    stringBuffer.append(":");
                    stringBuffer.append(g1Var.f102013a.getInteger(1));
                    stringBuffer.append("]");
                }
            }
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public int Ma(Context context, k4 config, String contextId, String clickTabContextId, Intent intent, boolean z16, di5.a aVar) throws JSONException, Resources.NotFoundException {
        f8 f8VarD;
        f8 f8VarF;
        f8 f8VarA;
        jp1 jp1Var;
        String str;
        String stringExtra;
        String stringExtra2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        f8 f8Var = f8.f334356a;
        String str2 = "";
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Ba("", "goVisitorUIWithCheck");
        LiveConfig liveConfigD = config.d();
        if (liveConfigD != null) {
            long j16 = liveConfigD.f64540e;
            if (j16 != 0) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                p0Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#markTapEnterLive " + j16, null);
                FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStructGa = p0Var.ga(j16);
                finderLiveCdnUserEnterLiveTimeCostStructGa.f54262e = j16;
                finderLiveCdnUserEnterLiveTimeCostStructGa.f54271n = kc.c();
            }
        }
        aq2.b.f8722a.d("goVisitorUIWithCheck", "init goVisitorUIWithCheck contextId:" + contextId + ' ' + config + ' ');
        LiveConfig liveConfigD2 = config.d();
        if (liveConfigD2 != null) {
            if (intent == null || (stringExtra2 = intent.getStringExtra("key_enter_live_param_share_username")) == null) {
                stringExtra2 = "";
            }
            liveConfigD2.G = stringExtra2;
        }
        LiveConfig liveConfigD3 = config.d();
        if (liveConfigD3 != null) {
            liveConfigD3.H = intent != null ? intent.getIntExtra("key_enter_live_param_from_share_scene", 0) : 0;
        }
        LiveConfig liveConfigD4 = config.d();
        if (liveConfigD4 != null) {
            liveConfigD4.I = intent != null ? intent.getIntExtra("key_enter_live_param_from_share_scene_new", 0) : 0;
        }
        LiveConfig liveConfigD5 = config.d();
        if (liveConfigD5 != null) {
            if (intent == null || (stringExtra = intent.getStringExtra("KEY_ENTER_LIVE_PARAM_TO_USERNAME")) == null) {
                stringExtra = "";
            }
            liveConfigD5.f64538J = stringExtra;
        }
        String stringExtra3 = intent != null ? intent.getStringExtra("key_enter_live_param_ecsource") : null;
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        config.f334558x = stringExtra3;
        config.b(intent);
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_ENTER_LIVE_PARAM_SQUARE_EXTRA_INFO") : null;
        if (byteArrayExtra != null) {
            c22 c22Var = new c22();
            try {
                c22Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
            config.f334555u = c22Var;
        }
        LiveConfig liveConfigD6 = config.d();
        if (liveConfigD6 != null) {
            long j17 = liveConfigD6.f64540e;
            d9 d9Var = d9.f96622a;
            String id6 = "RV_VISITOR_" + j17;
            kotlin.jvm.internal.o.g(id6, "id");
            ConcurrentHashMap concurrentHashMap = d9.f96626e;
            concurrentHashMap.clear();
            concurrentHashMap.put(id6, new k9(kc.a(), 0, 0));
            d9.e(d9Var, id6, y8.f97223o.f97187b, null, true, false, false, 52, null);
        }
        xj2.k1.f424159r.b();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = contextId;
        if (contextId.length() == 0) {
            pp2.k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context);
            if (k9VarWc != null && (str = ((jz) k9VarWc).f126832o) != null) {
                str2 = str;
            }
            h0Var.f292782d = str2;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "goVisitorUIWithCheck locContextId:" + ((String) h0Var.f292782d), null);
        }
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        String string = context.getResources().getString(R.string.vi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        h0Var2.f292782d = string;
        tb2.e eVar = tb2.e.f363001m;
        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
        Long lValueOf = (v0Var == null || (jp1Var = ((zd2.x0) v0Var.business(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0));
        if (lValueOf != null) {
            lValueOf.longValue();
        }
        if (eo.h.c(30) && v0Var != null && (lValueOf == null || lValueOf.longValue() != 0)) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (oj.t0() && oj.y()) {
                if (activity != null && activity.isInMultiWindowMode()) {
                    if (intent != null) {
                        intent.addFlags(4096);
                    }
                    ui.j(activity.getClass(), 0);
                    if (intent != null) {
                        intent.addFlags(268435456);
                    }
                    if (intent != null) {
                        intent.addFlags(32768);
                    }
                }
            }
        }
        if (!i9.SessionChannels.k(context, null)) {
            f8Var = null;
        }
        if (f8Var != null) {
            p7 p7Var = new p7(context, h0Var2, f0Var);
            if (!w4.s(a3.f181960a)) {
                p7Var.invoke();
                f8Var = null;
            }
            if (f8Var != null && (f8VarD = f8Var.d(new r7(f0Var, context))) != null) {
                gp.b.r();
                f8 f8VarE = f8VarD.e(context, false, new t7(config, context, h0Var, intent, z16, f0Var));
                if (f8VarE != null && (f8VarF = f8VarE.f(context, new v7(f0Var, context))) != null && (f8VarA = f8VarF.a(new x7(f0Var, context))) != null) {
                    n7 n7Var = new n7(f0Var);
                    if (gp.b.B(a3.f181960a, true)) {
                        n7Var.invoke();
                        f8VarA = null;
                    }
                    if (f8VarA != null) {
                        gp.b.q(null, false);
                        if (aVar != null) {
                            aVar.invoke();
                        }
                        f8VarA.i(context, config, (String) h0Var.f292782d, clickTabContextId, intent, z16);
                    }
                }
            }
        }
        return f0Var.f292775d;
    }

    public void Na(Context context, Intent intent, boolean z16) {
        f8 f8VarD;
        f8 f8VarF;
        f8 f8VarA;
        kotlin.jvm.internal.o.g(context, "context");
        f8 f8Var = f8.f334356a;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String string = context.getResources().getString(R.string.vi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        h0Var.f292782d = string;
        if (!i9.SessionChannels.k(context, null)) {
            f8Var = null;
        }
        if (f8Var != null) {
            a8 a8Var = new a8(context, h0Var);
            if (!w4.s(a3.f181960a)) {
                a8Var.invoke();
                f8Var = null;
            }
            if (f8Var == null || (f8VarD = f8Var.d(new b8(context))) == null) {
                return;
            }
            gp.b.r();
            c8 c8Var = new c8(context);
            if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd()) {
                c8Var.invoke();
                f8VarD = null;
            }
            if (f8VarD == null || (f8VarF = f8VarD.f(context, new d8(context))) == null || (f8VarA = f8VarF.a(new e8(context))) == null) {
                return;
            }
            if (gp.b.B(a3.f181960a, true)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "checkTingChatRoom conflict with ting chat room", null);
                f8VarA = null;
            }
            if (f8VarA != null) {
                gp.b.q(null, false);
                Intent intent2 = intent == null ? new Intent() : intent;
                boolean z17 = context instanceof Activity;
                Intent intent3 = !z17 ? intent2 : null;
                if (intent3 != null) {
                    intent3.addFlags(268435456);
                }
                intent2.setClass(context, (Class) ((oh5.n) zp2.v0.H).getValue());
                if (z17) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(1010);
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoFinderReplayUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoFinderReplayUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoFinderReplayUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                Activity activity = z17 ? (Activity) context : null;
                if (activity != null) {
                    activity.overridePendingTransition(R.anim.p, R.anim.p);
                }
                boolean booleanExtra = intent2.getBooleanExtra("KEY_PARAMS_NEED_CLOSE_LIVE", true);
                if (booleanExtra) {
                    nc.R(nc.f334681a, false, null, 3, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "context:" + context + ",is activity:" + z17 + ",needCloseLive:" + booleanExtra + '!', null);
            }
        }
    }

    public boolean Pa() {
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.f420576v5).getValue()).p()).intValue();
        if (iIntValue == 1) {
            return false;
        }
        if (iIntValue != 2) {
            return this.f225458d;
        }
        return true;
    }

    public void Ra(Object panelObject) {
        kotlin.jvm.internal.o.g(panelObject, "panelObject");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.s(liveRoomControllerStore, panelObject));
        }
    }

    public void Sa(Object panelObject, int i16) {
        kotlin.jvm.internal.o.g(panelObject, "panelObject");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.t(liveRoomControllerStore, panelObject, i16));
        }
    }

    public void Ta(Object panelObject) {
        kotlin.jvm.internal.o.g(panelObject, "panelObject");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.u(liveRoomControllerStore, panelObject));
        }
    }

    public void aa(yc2.d0 liveFeed) {
        kotlin.jvm.internal.o.g(liveFeed, "liveFeed");
        new yc2.d().h(liveFeed, null);
    }

    public void cb(String noticeId) {
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        List createNoticeList = com.tencent.mm.plugin.finder.feed.model.j1.f102219d;
        kotlin.jvm.internal.o.f(createNoticeList, "createNoticeList");
        ah0.v.F(createNoticeList, new com.tencent.mm.plugin.finder.feed.model.h1(noticeId));
    }

    public void da(String userName, String noticeId, rv1 liveNoticeInfo) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(liveNoticeInfo, "liveNoticeInfo");
        com.tencent.mm.plugin.finder.feed.model.j1.f102216a.a(userName, noticeId, liveNoticeInfo);
    }

    public Object fa(long j16, String str, long j17, Context context, Continuation continuation) {
        return d4.f334257a.a(j16, str, j17, 6, 0, 0, "", "", context, continuation);
    }

    public void ga(String id6, int i16, List list) {
        kotlin.jvm.internal.o.g(id6, "id");
        wp2.i iVar = wp2.i.f394236a;
        if (wp2.i.f394242g) {
            return;
        }
        if (i16 != 1 || wp2.i.f394237b.contains(id6)) {
            StringBuilder sb6 = new StringBuilder("count id:");
            sb6.append(id6);
            sb6.append(", type:");
            sb6.append(i16);
            sb6.append(", params:");
            sb6.append(list != null ? ph5.n0.e0(list, null, null, null, 0, null, wp2.f.f394229d, 31, null) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBatchReporter", sb6.toString(), null);
            ah0.v.v(new wp2.g(list, id6, i16));
        }
    }

    public void hb(yc2.q1 eid, BaseFinderFeed feed, al2 al2Var) {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(feed, "feed");
        boolean z16 = feed instanceof sf2.f1;
        if (z16 && z16) {
            jp1 liveInfo = feed.getFeedObject().getLiveInfo();
            long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
            String strT = ah0.v.t(j16);
            String strT2 = ah0.v.t(feed.getFeedObject().field_id);
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, eid, ph5.c1.h(new oh5.l("share_scene", String.valueOf(feed.getFeedObject().getShareScene())), new oh5.l("liveid", strT), new oh5.l("feedid", strT2), new oh5.l("enter_session_id", ah0.v.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).ma(j16)))), al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        }
    }

    public void lb(yc2.r1 eid, BaseFinderFeed feed, al2 al2Var) {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed instanceof sf2.f1) {
            jp1 liveInfo = feed.getFeedObject().getLiveInfo();
            long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
            String strT = ah0.v.t(j16);
            String strT2 = ah0.v.t(feed.getFeedObject().field_id);
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, eid, ph5.c1.h(new oh5.l("share_scene", String.valueOf(feed.getFeedObject().getShareScene())), new oh5.l("liveid", strT), new oh5.l("feedid", strT2), new oh5.l("enter_session_id", ah0.v.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).ma(j16)))), al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        }
    }

    public qp2.j ma(String anchorFinderUserName, int i16, int i17, al2 al2Var, int i18, long j16) {
        kotlin.jvm.internal.o.g(anchorFinderUserName, "anchorFinderUserName");
        return new i62.b(anchorFinderUserName, i16, i17, al2Var, i18, j16, null);
    }

    public void ob(ImageView imageView, String url, int i16) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(url, "url");
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "setBlurBitmap imageView:" + imageView.getId() + ",url:" + url, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.c().c(new oe2.n0(url, f40.f119622f), imageView, p1Var.h(oe2.o1.f319025d));
    }

    public qp2.j sa(String userName, String noticeId, int i16, al2 al2Var, int i17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        return new i62.a(userName, noticeId, i16, al2Var, Integer.valueOf(i17));
    }

    public void sb(Context context, jt1 modInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(modInfo, "modInfo");
        jb jbVar = new jb(context, nc.E, k12.b.f285577e.A2(), modInfo);
        jbVar.T = null;
        com.tencent.mm.plugin.finder.live.widget.d0.J(jbVar, null, false, 0, 7, null);
        if (modInfo.getInteger(3) == 9) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            q3 q3Var = q3.f434381s2;
            lf0.g gVar = new lf0.g();
            gVar.h("type", "2");
            gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "3");
            yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    public List vb(String str) {
        kotlin.jvm.internal.o.g(str, "str");
        return wk5.n0.b0(str, new String[]{","}, false, 0, 6, null);
    }

    public qp2.j ya(String toUserName, String msgContent, n4 n4Var) {
        kotlin.jvm.internal.o.g(toUserName, "toUserName");
        kotlin.jvm.internal.o.g(msgContent, "msgContent");
        return ((a1) ((qa) bv4.n0.c(qa.class))).ya(toUserName, msgContent, n4Var);
    }
}
