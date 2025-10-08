package dz0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import b32.a1;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import com.tencent.mm.autogen.events.JSApiOpenSpecificViewEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderClickMentionStruct;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.plugin.finder.feed.gi;
import com.tencent.mm.plugin.finder.feed.hi;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.storage.m30;
import com.tencent.mm.plugin.finder.ui.FinderBlackListUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.pb;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.webview.q;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import dl.th;
import dl.uh;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import np2.c;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import pp2.f5;
import wk5.i0;
import wq4.al2;
import wq4.f14;
import wq4.ft0;
import wq4.hj0;
import wq4.n04;
import wq4.po2;
import wq4.s12;

@cv4.b
/* loaded from: classes2.dex */
public final class d2 extends bv4.w implements pa, y00.k0 {

    /* renamed from: d */
    public final IListener f217116d;

    /* renamed from: e */
    public final IListener f217117e;

    /* renamed from: f */
    public final HashMap f217118f;

    /* renamed from: g */
    public final Set f217119g;

    /* renamed from: h */
    public final Set f217120h;

    /* renamed from: i */
    public final Set f217121i;

    public d2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f217116d = new IListener<DestroyPreloadedWebViewEvent>(b0Var) { // from class: com.tencent.mm.plugin.FinderCommonBaseFeatureService$destroyPreloadedWebViewListener$1
            {
                this.__eventId = 303899871;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                DestroyPreloadedWebViewEvent event = (DestroyPreloadedWebViewEvent) iEvent;
                o.g(event, "event");
                long j16 = event.f51436g.f212463a;
                q qVar = q.f128715a;
                synchronized (q.class) {
                    if (q.f128716b != null) {
                        m2.j("MicroMsg.BoxWebViewPreloadManager", "MultiWebView-Trace destroy 1 webView for FinderWebView", null);
                        BoxWebView boxWebView = q.f128716b;
                        if (boxWebView != null) {
                            boxWebView.destroy();
                        }
                        q.f128716b = null;
                    }
                }
                return false;
            }
        };
        this.f217117e = new IListener<JSApiOpenSpecificViewEvent>(b0Var) { // from class: com.tencent.mm.plugin.FinderCommonBaseFeatureService$openSpecificViewEvent$1
            {
                this.__eventId = 2142564152;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                JSApiOpenSpecificViewEvent event = (JSApiOpenSpecificViewEvent) iEvent;
                o.g(event, "event");
                th thVar = event.f51790g;
                boolean zN = i0.n(thVar.f214161b, "channel/contact_setting", true);
                uh uhVar = event.f51791h;
                if (!zN) {
                    if (!i0.n(thVar.f214161b, "channel/black_list", true)) {
                        return false;
                    }
                    Context context = a3.f181960a;
                    o.f(context, "getContext(...)");
                    if (x8.K0(c.e(context))) {
                        uhVar.f214250b = true;
                    } else {
                        Intent intent = new Intent();
                        intent.setClass(a3.f181960a, FinderBlackListUI.class);
                        uhVar.f214249a = intent;
                    }
                    uhVar.f214251c = true;
                    return true;
                }
                Context context2 = a3.f181960a;
                o.f(context2, "getContext(...)");
                if (x8.K0(c.e(context2))) {
                    uhVar.f214250b = true;
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_from_comment_scene", 39);
                    intent2.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
                    ((f5) n0.c(f5.class)).getClass();
                    a1 a1Var = a1.f11528a;
                    Context context3 = a3.f181960a;
                    o.f(context3, "getContext(...)");
                    a1Var.u(context3, intent2, 20, 2);
                }
                uhVar.f214251c = true;
                return true;
            }
        };
        this.f217118f = new HashMap();
        this.f217119g = Collections.synchronizedSet(new HashSet());
        this.f217120h = Collections.synchronizedSet(new HashSet());
        this.f217121i = Collections.synchronizedSet(new HashSet());
    }

    public String Ba(long j16, int i16) {
        return ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(j16, i16);
    }

    public fk2.s5 Ca(long j16, int i16) {
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return ((fk2.f3) mVarC).Rd(j16, i16, null);
    }

    public final void Db(String str, Context context, Context context2, JSONObject jSONObject) throws JSONException {
        Intent intent = new Intent();
        intent.putExtra("finder_username", str);
        intent.putExtra("KEY_FINDER_SELF_FLAG", j42.s.e(context2));
        fz.e(jz.f126821y1, context, intent, 0L, null, 0, 2, false, 0, 192, null);
        String stringExtra = intent.getStringExtra("key_udf_kv");
        if (stringExtra == null) {
            stringExtra = "";
        }
        lf0.g gVar = stringExtra.length() > 0 ? new lf0.g(stringExtra) : new lf0.g();
        gVar.h("enter_udfkv", jSONObject);
        intent.putExtra("key_udf_kv", gVar.toString());
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
    }

    public String Fa(String dirName, String id6) {
        kotlin.jvm.internal.o.g(dirName, "dirName");
        kotlin.jvm.internal.o.g(id6, "id");
        com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
        return com.tencent.mm.plugin.finder.assist.j9.f96803d + dirName + '/' + id6 + ".pag";
    }

    public void Hb(Context context, al2 al2Var, long j16, String username, Long l16, int i16, FinderObject finderObject) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        c52.b.f19625a.g(context, al2Var, j16, username, l16, i16, finderObject != null ? new sf2.f1(FinderItem.Companion.a(finderObject, 0)) : null);
    }

    public CharSequence Ia(Context context, TextPaint paint, CharSequence spanText, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(paint, "paint");
        kotlin.jvm.internal.o.g(spanText, "spanText");
        int iA = j42.s.a(context, i16);
        int iA2 = j42.s.a(context, i16 + 1);
        StaticLayout staticLayout = new StaticLayout(spanText, 0, spanText.length(), paint, iA, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (new StaticLayout(spanText, 0, spanText.length(), paint, iA2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
            return spanText;
        }
        int lineEnd = staticLayout.getLineEnd(0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strSubstring = spanText.toString().substring(0, lineEnd);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strConcat = strSubstring.concat("\u2026");
        ((w90.e) xVar).getClass();
        return com.tencent.mm.pluginsdk.ui.span.a0.i(context, strConcat);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Jb(com.tencent.mm.ui.MMActivity r21) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.d2.Jb(com.tencent.mm.ui.MMActivity):void");
    }

    public void Jc(AppCompatActivity context, String userName, tw4.h4 menu, FinderItem feedObject, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        context.toString();
        menu.toString();
        feedObject.toString();
        com.tencent.mm.plugin.finder.assist.r7.u(r7Var, context, feedObject, new Bundle(), 3, true, null, new com.tencent.mm.plugin.finder.assist.k7(feedObject, true, context, userName, menu, lVar), null, 128, null);
    }

    public String Ka() {
        com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
        return com.tencent.mm.plugin.finder.assist.j9.f96809j + System.nanoTime() + ResourcesUtils.JPG;
    }

    public po2 Ma() {
        return ((FinderStreamTabPreloadCore) d05.u.f207372a.e(w6.class).a(FinderStreamTabPreloadCore.class)).E3();
    }

    public void Mb(MMActivity finder) {
        Object next;
        Object next2;
        we2.q qVar;
        kotlin.jvm.internal.o.g(finder, "finder");
        boolean z16 = finder instanceof MMFinderUI;
        if (z16 || (finder instanceof MegaVideoFlutterActivity)) {
            com.tencent.mm.plugin.finder.service.l3 l3Var = (com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class));
            l3Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "on finder foreground " + finder, null);
            if (!(z16 ? ((MMFinderUI) finder).f121160n : false)) {
                ri2.a aVar = ri2.a.f346303a;
                int i16 = ri2.a.f346308f + 1;
                ri2.a.f346308f = i16;
                if (i16 >= 1) {
                    aVar.b(true, false);
                }
            }
            Set set = l3Var.f118685r;
            if (!set.contains(finder)) {
                boolean zGa = ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ga(finder);
                if (!zGa) {
                    a20 a20Var = a20.f118939a;
                    if (a20Var.b0()) {
                        if (!(set.size() > 0) && !l3Var.f118677g && !l3Var.f118676f) {
                            boolean z17 = finder.getIntent().getIntExtra("enter_finder_home_ui_type", 1) == 2;
                            boolean z18 = finder.getIntent().getIntExtra("enter_finder_home_ui_type", 1) == 4;
                            if (!l3Var.f118679i && !z17 && !z18) {
                                ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Pa(1, null);
                                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(finder, "special_enter_source", Integer.valueOf(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ga()));
                            }
                            l3Var.f118679i = false;
                            Intent intent = finder.getIntent();
                            if (intent != null) {
                                intent.putExtra("enter_finder_home_ui_type", 1);
                            }
                        }
                    }
                    fk2.v1 v1Var = fk2.v1.f230666a;
                    boolean z19 = l3Var.f118676f;
                    boolean z26 = l3Var.f118677g;
                    if (a20Var.b0()) {
                        com.tencent.mm.plugin.finder.service.l3 l3Var2 = (com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class));
                        boolean z27 = l3Var2.f118685r.size() > 0;
                        if (!z27) {
                            v1Var.a(fk2.s1.f230602f);
                        }
                        if (!z27 && l3Var2.ga(finder)) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", "onFinderForeground: isMainProcBackground=" + z19 + ", isScreenOff = " + z26, null);
                            if (z26) {
                                v1Var.a(fk2.s1.f230607n);
                            } else {
                                Set enterFinderActivity = l3Var2.f118686s;
                                kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
                                Iterator it = enterFinderActivity.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (((AppCompatActivity) next) instanceof FinderHomeUI) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                Activity activity = (Activity) next;
                                FinderHomeUI finderHomeUI = activity instanceof FinderHomeUI ? (FinderHomeUI) activity : null;
                                Iterator it5 = enterFinderActivity.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next2 = it5.next();
                                        if (((AppCompatActivity) next2) instanceof FinderShareFeedAffinityUI) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                Activity activity2 = (Activity) next2;
                                FinderShareFeedAffinityUI finderShareFeedAffinityUI = activity2 instanceof FinderShareFeedAffinityUI ? (FinderShareFeedAffinityUI) activity2 : null;
                                if (z19) {
                                    if (finderHomeUI != null) {
                                        finderHomeUI.f120905w = true;
                                    }
                                    if (finderShareFeedAffinityUI != null) {
                                        finderShareFeedAffinityUI.f121109b2 = true;
                                    }
                                    fk2.u4 u4Var = fk2.u4.f230661a;
                                    fk2.u4.f230662b = System.currentTimeMillis();
                                    u4Var.a(finder, true);
                                    v1Var.a(fk2.s1.f230604h);
                                    com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", "onFinderForeground: enter finder task from system ui", null);
                                } else {
                                    if (finderHomeUI != null) {
                                        finderHomeUI.f120905w = false;
                                    }
                                    if (finderShareFeedAffinityUI != null) {
                                        finderShareFeedAffinityUI.f121109b2 = false;
                                    }
                                    v1Var.a(fk2.s1.f230605i);
                                    com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", "onFinderForeground: enter finder task normally", null);
                                }
                            }
                            v1Var.a(fk2.s1.f230603g);
                        }
                        Class<?> cls = finder.getClass();
                        zp2.v0 v0Var = zp2.v0.f446720a;
                        if (kotlin.jvm.internal.o.b(cls, (Class) ((oh5.n) zp2.v0.f446721b).getValue())) {
                            v1Var.a(fk2.s1.f230609p);
                        } else if (kotlin.jvm.internal.o.b(finder.getClass(), (Class) ((oh5.n) zp2.v0.f446723d).getValue())) {
                            v1Var.a(fk2.s1.f230608o);
                        }
                    }
                }
                l3Var.f118677g = false;
                if (!zGa) {
                    l3Var.f118683p = 0L;
                    set.add(finder);
                    l3Var.f118674d = false;
                    l3Var.f118675e = false;
                    if (!l3Var.f118680m) {
                        l3Var.f118680m = l3Var.Ca(finder);
                    }
                }
            }
            Set set2 = this.f217120h;
            if (set2.contains(finder)) {
                return;
            }
            if (((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ga(finder)) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "onFinderForeground: ui is from nearby, ui = " + finder, null);
                return;
            }
            if (set2.size() == 0) {
                for (cj2.i1 i1Var : ((FinderStreamTabPreloadCore) d05.u.f207372a.e(w6.class).a(FinderStreamTabPreloadCore.class)).f115630e) {
                    com.tencent.mm.sdk.platformtools.m2.j(i1Var.f24096c, "performEnterFinder: ", null);
                    i1Var.f24097d = true;
                    i1Var.f24098e.c("performEnterFinder");
                }
                if (((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ga(finder)) {
                    ((w6) bv4.n0.c(w6.class)).ke().Z();
                }
                xe2.f fVar = (xe2.f) ((pp2.ka) bv4.n0.c(pp2.ka.class));
                fVar.getClass();
                com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0 i0Var = fVar.f422872f;
                if (i0Var != null && (qVar = i0Var.f114017n) != null) {
                    String stringExtra = finder.getIntent().getStringExtra("key_context_id");
                    qVar.d("onFinderForeground sessionInEnterTimeMs=" + qVar.f391399e + ",activity=" + finder.getClass().getSimpleName() + " contextId=" + stringExtra);
                    if (qVar.f391399e == 0 && kotlin.jvm.internal.o.b(stringExtra, qVar.f391395a)) {
                        qVar.e();
                    }
                }
            }
            set2.add(finder);
        }
    }

    public void Mc(AppCompatActivity context, String userName, tw4.h4 menu, FinderItem feedObject, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        pp2.c cVar = new pp2.c();
        s12 finderLive = feedObject.getFinderLive();
        kotlin.jvm.internal.o.g(finderLive, "<set-?>");
        cVar.f329411b = finderLive;
        d05.z zVar = d05.z.f207384a;
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(context).c(pp2.s8.class))).D3(cVar.f329411b);
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(context).c(pp2.s8.class))).C3(cVar.f329411b);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FinderRecentForwardUtils", "showForwardConfirmDialog() called with: isNewFinderForward:true, context = " + context + ", userName = " + userName + ", menu = " + menu + ", feedObject = " + feedObject, null);
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        ux4.d dVar = new ux4.d();
        rn0.q qVar = new rn0.q();
        qVar.f(cVar);
        qVar.f347435i = ((Number) hi.f101066a.c(feedObject).f319907d).intValue();
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        dVar.m(rn0.q.t(qVar, null, null));
        gi giVar = new gi(context, menu, feedObject, lVar);
        ds2.t tVar = new ds2.t();
        tVar.f215826b = giVar;
        ((b45.b0) a0Var).aa(context, dVar, userName, tVar);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434449q, null, null, null, null, null, false, 126, null);
    }

    public int Na() {
        return ((fk2.f3) bv4.n0.c(fk2.f3.class)).Xd();
    }

    public void Nc(Context context, FinderJumpInfo info, com.tencent.mm.plugin.lite.s sVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2.I(y42.t2.f429717a, context, new y42.l0(info), null, sVar, null, 16, null);
    }

    public List Pa(List objectList) {
        kotlin.jvm.internal.o.g(objectList, "objectList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objectList) {
            if (j42.i0.x((FinderObject) obj)) {
                arrayList.add(obj);
            }
        }
        List listJ = dl2.t.f214868a.j(arrayList, 2, null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listJ) {
            if (!((FinderItem) obj2).isLiveFeed()) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public void Qb(Object drawer, FinderItem feedObj) {
        kotlin.jvm.internal.o.g(drawer, "drawer");
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        FinderLikeDrawer finderLikeDrawer = drawer instanceof FinderLikeDrawer ? (FinderLikeDrawer) drawer : null;
        if (finderLikeDrawer != null) {
            finderLikeDrawer.u();
            int iC = nk.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
            Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i16 = pointB.x;
            int i17 = pointB.y;
            System.nanoTime();
            boolean z16 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z16) {
                if (i17 >= i16) {
                    i16 = i17;
                }
                i17 = i16;
            }
            int i18 = ((int) (i17 * 0.75d)) - iC;
            int iH = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.amb) - iC;
            int size = (feedObj.getFinderObject().getLikeList().size() * is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.dj)) + is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.dn) + iC + is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.dn);
            if (size >= iH) {
                iH = size;
            }
            FinderLikeDrawer.w(finderLikeDrawer, null, feedObj, null, iH > i18 ? i18 : iH, null, null, 48, null);
        }
    }

    public final void Ra(SpannableString spannableString, ArrayList arrayList, di5.l lVar) {
        int color = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0) : com.tencent.mm.sdk.platformtools.a3.a(R.color.u6);
        int color2 = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a9e) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.finder.assist.n0 n0Var = (com.tencent.mm.plugin.finder.assist.n0) it.next();
            rj rjVar = new rj(n0Var.f96928c, color, color2, false, false, new s1(lVar), 16, null);
            rjVar.f124942n = true;
            spannableString.setSpan(rjVar, n0Var.f96926a, n0Var.f96927b, 17);
        }
    }

    public String Rb(String xml, LinkedList keyInfoList, ArrayList parseInfoList) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(xml, "xml");
        kotlin.jvm.internal.o.g(keyInfoList, "keyInfoList");
        kotlin.jvm.internal.o.g(parseInfoList, "parseInfoList");
        if (xml.length() == 0) {
            return null;
        }
        com.tencent.mm.plugin.finder.assist.v1 v1Var = new com.tencent.mm.plugin.finder.assist.v1();
        String xml2 = "<finderComment>" + xml + "</finderComment>";
        kotlin.jvm.internal.o.g(xml2, "xml");
        ThreadLocal threadLocal = com.tencent.mm.plugin.finder.assist.v1.f97119b;
        XmlPullParser xmlPullParserNewPullParser = (XmlPullParser) threadLocal.get();
        if (xmlPullParserNewPullParser == null) {
            xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            kotlin.jvm.internal.o.f(xmlPullParserNewPullParser, "newPullParser(...)");
            threadLocal.set(xmlPullParserNewPullParser);
        }
        xmlPullParserNewPullParser.setInput(new StringReader(xml2));
        int eventType = xmlPullParserNewPullParser.getEventType();
        StringBuilder sb6 = new StringBuilder();
        while (eventType != 1) {
            try {
                eventType = xmlPullParserNewPullParser.next();
                if (eventType == 2) {
                    v1Var.b(xmlPullParserNewPullParser, sb6);
                } else if (eventType == 3) {
                    v1Var.a(xmlPullParserNewPullParser, sb6, parseInfoList);
                } else if (eventType == 4) {
                    v1Var.c(xmlPullParserNewPullParser, sb6, keyInfoList);
                }
            } catch (Exception e16) {
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String message = e16.getMessage();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("FinderCommentSearchParser", "parse comment xml failed currentParsed %s msg %s stack %s ", string, message, com.tencent.mm.sdk.platformtools.c4.c(e16));
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                return null;
            }
        }
        String string2 = sb6.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    public List Sa(Context context, Spannable sendContent, long j16, long j17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sendContent, "sendContent");
        return (List) j42.q0.f(sendContent.toString(), true, new u1(sendContent, j17, j16, context, this)).f319907d;
    }

    public SpannableString Ta(String prefix, String result, ArrayList parseInfoList, Boolean bool, di5.l onKeywordClick) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(parseInfoList, "parseInfoList");
        kotlin.jvm.internal.o.g(onKeywordClick, "onKeywordClick");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String strConcat = prefix.concat(result);
        ((w90.e) xVar).getClass();
        SpannableString spannableStringValueOf = SpannableString.valueOf(new SpannableStringBuilder(com.tencent.mm.pluginsdk.ui.span.a0.n(context, strConcat, 0.0f)));
        int i16 = R.color.qk;
        if (bool != null && bool.booleanValue()) {
            i16 = R.color.aid;
        }
        int i17 = bool == null ? R.color.BW_0_Alpha_0_2 : bool.booleanValue() ? R.color.BW_0_Alpha_0_2_Night_Mode : R.color.UN_BW_0_Alpha_0_2;
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object obj = u3.j.f369215a;
        int iA = u3.f.a(context2, i16);
        int iA2 = u3.f.a(com.tencent.mm.sdk.platformtools.a3.f181960a, i17);
        Iterator it = parseInfoList.iterator();
        while (it.hasNext()) {
            n04 n04Var = (n04) it.next();
            ft0 ft0Var = (ft0) n04Var.getCustom(2);
            if (ft0Var != null && ft0Var.getString(1) != null) {
                Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.raw.icons_filled_search);
                gk.f(drawable, iA);
                int iA3 = (int) (s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 12.0f) * is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a));
                drawable.setBounds(0, 0, iA3, iA3);
                com.tencent.mm.plugin.finder.view.a aVar = new com.tencent.mm.plugin.finder.view.a(drawable);
                int length = prefix.length() + n04Var.getInteger(0);
                spannableStringValueOf.setSpan(aVar, n04Var.getInteger(1) + length, n04Var.getInteger(1) + length + 1, 18);
                String string = ft0Var.getString(1);
                kotlin.jvm.internal.o.d(string);
                spannableStringValueOf.setSpan(new rj(string, iA, iA2, false, true, new v1(onKeywordClick, n04Var)), length, length + n04Var.getInteger(1) + 1, 17);
            }
        }
        kotlin.jvm.internal.o.d(spannableStringValueOf);
        return spannableStringValueOf;
    }

    public void Vc(String username, String selfUsername, List list) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(selfUsername, "selfUsername");
        a20 a20Var = a20.f118939a;
        if (!(((Number) ((o32.g) ((oh5.n) a20.F7).getValue()).p()).intValue() == 0 && ((Number) ((o32.g) ((oh5.n) a20.G7).getValue()).p()).intValue() == 0) && kotlin.jvm.internal.o.b(username, selfUsername)) {
            if ((list != null ? list.size() : 0) > 0) {
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ah0.v.S(new zo.u(username, list).j(), new ap.f0(b2.f217069d, c2.f217097d));
            }
        }
    }

    public pp2.k9 Wc(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof MMFragmentActivity)) {
            return null;
        }
        return (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
    }

    public final SpannableString Zb(String str, SpannableString spannableString, List list, di5.p pVar, long j16, di5.l lVar) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return spannableString;
        }
        ArrayList arrayList = (ArrayList) j42.q0.h(spannableString.toString(), new HashMap(), true, null).f319908e;
        List<com.tencent.mm.plugin.finder.assist.r9> listG = j42.q0.g(spannableString.toString(), arrayList, null);
        for (com.tencent.mm.plugin.finder.assist.r9 r9Var : listG) {
            int i16 = r9Var.f97044a - 1;
            if (i16 < 0) {
                i16 = 0;
            }
            list.add(new com.tencent.mm.plugin.finder.assist.r9(i16, r9Var.f97045b + 1, "#" + r9Var.f97046c));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "parseDefaultDesc: atSize=" + arrayList.size() + ", topicSize=" + ((ArrayList) listG).size() + ", defaultDesc=" + ((Object) spannableString), null);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = spannableString.toString();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringValueOf = SpannableString.valueOf(new SpannableStringBuilder(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string)));
        kotlin.jvm.internal.o.d(spannableStringValueOf);
        cb(j16, spannableStringValueOf, list, pVar);
        Ra(spannableStringValueOf, arrayList, lVar);
        return spannableStringValueOf;
    }

    public qp2.j aa(long j16) {
        return new g32.w3(j16, "", 0, 2, "", true, null, null, 0L, null, false, false, null, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
    }

    public final void cb(long j16, SpannableString spannableString, List list, di5.p pVar) {
        int color = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0) : com.tencent.mm.sdk.platformtools.a3.a(R.color.u6);
        int color2 = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a9e) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.finder.assist.r9 r9Var = (com.tencent.mm.plugin.finder.assist.r9) it.next();
            String strSubstring = r9Var.f97046c.substring(1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            rj rjVar = new rj(strSubstring, color, color2, false, true, new w1(pVar, j16));
            int i16 = r9Var.f97044a;
            spannableString.setSpan(rjVar, i16, r9Var.f97045b + i16, 17);
        }
    }

    public qp2.j da(long j16, String str, int i16, int i17, String feedUsername, boolean z16, com.tencent.mm.protobuf.g gVar, ld0 ld0Var, long j17, String username, boolean z17, boolean z18, String encryptedObjectId, al2 al2Var, int i18, String udfKv) {
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        return new g32.w3(j16, str, i16, i17, feedUsername, z16, gVar, ld0Var, j17, username, z17, z18, encryptedObjectId, al2Var, i18, null, false, null, null, udfKv, null, null, 0, 0, null, null, 66551808, null);
    }

    public void fa(Context context, f14 jumpInfoWrapper, j11.w0 w0Var, c75.s0 s0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpInfoWrapper, "jumpInfoWrapper");
        y42.t2 t2Var = y42.t2.f429717a;
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) jumpInfoWrapper.getCustom(1);
        if (finderJumpInfo == null) {
            finderJumpInfo = new FinderJumpInfo();
        }
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429623m = w0Var;
        l0Var.M = jumpInfoWrapper.getBoolean(2);
        l0Var.N = jumpInfoWrapper.getBoolean(3);
        l0Var.f429624n = jumpInfoWrapper.getInteger(4) != 1 ? 0 : 1;
        l0Var.O = jumpInfoWrapper.getBoolean(5);
        l0Var.P = jumpInfoWrapper.getBoolean(6);
        l0Var.Q = jumpInfoWrapper.getBoolean(7);
        t2Var.f(context, l0Var, jumpInfoWrapper.getInteger(0), s0Var);
    }

    public FinderItem ga(long j16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m30 m30VarJd = ((w6) bv4.n0.c(w6.class)).jd();
        m30VarJd.getClass();
        Cursor cursorA = m30VarJd.f120019f.a("SELECT * FROM FinderFeedItem  WHERE id = " + j16, null, 2);
        FinderItem finderItem = new FinderItem();
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    finderItem.convertFrom(cursorA);
                }
                ai5.b.a(cursorA, null);
            } finally {
            }
        }
        return finderItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.text.SpannableString gc(java.lang.String r20, android.text.SpannableString r21, long r22, java.util.List r24, java.util.LinkedList r25, java.util.LinkedList r26, di5.p r27, di5.l r28) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.d2.gc(java.lang.String, android.text.SpannableString, long, java.util.List, java.util.LinkedList, java.util.LinkedList, di5.p, di5.l):android.text.SpannableString");
    }

    public boolean hb() {
        return this.f217120h.size() > 0;
    }

    public Object hc(Activity activity, di5.l lVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        pb pbVar = FinderLikeDrawer.D;
        Window window = activity.getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        FinderLikeDrawer finderLikeDrawerA = pbVar.a(activity, window, 4, false);
        finderLikeDrawerA.h(new a2(lVar));
        return finderLikeDrawerA;
    }

    public void ic(FinderObject finderObject, int i16) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).se(finderObject, i16, null);
    }

    public boolean lb(String str) {
        jm2.d0 d0Var = jm2.d0.f281076e;
        return jm2.d0.c(jm2.d0.f281076e, str, false, false, 6, null);
    }

    public String lc(String origin) {
        kotlin.jvm.internal.o.g(origin, "origin");
        return com.tencent.mm.plugin.finder.search.k4.f118307a.d(origin);
    }

    public String ma(String str, String str2, boolean z16) {
        String strL2 = "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return str2 == null ? "" : str2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        b32.g gVar = b32.h.f11556a;
        if (str != null ? wk5.i0.l(str, "@finder", false) : false) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                kotlin.jvm.internal.o.d(str);
                b32.s1 s1VarB = gVar.b(str);
                if (s1VarB != null) {
                    strL2 = s1VarB.G0();
                }
            } else if (str2 != null) {
                strL2 = str2;
            }
            stringBuffer.append("displayName is is finder contact");
        } else {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) != 0 && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.l2())) {
                strL2 = d3VarN.l2();
                kotlin.jvm.internal.o.f(strL2, "getDisplayRemark(...)");
                stringBuffer.append("displayName is ".concat(strL2));
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                String strH1 = d3VarN != null ? d3VarN.h1() : null;
                if (strH1 != null) {
                    strL2 = strH1;
                }
            } else if (str2 != null) {
                strL2 = str2;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "getDisplayName username " + str + " nickname " + str2 + " buf:" + ((Object) stringBuffer), null);
        }
        return strL2;
    }

    public boolean mc() {
        oh5.g gVar = ue2.d.f372593w;
        return ((ue2.d) ue2.d.f372593w.getValue()).w2() || l52.p1.L.a().w2();
    }

    public boolean ob() {
        return this.f217119g.size() > 0;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217117e.alive();
        this.f217116d.alive();
        com.tencent.mm.plugin.finder.viewmodel.component.ua uaVar = (com.tencent.mm.plugin.finder.viewmodel.component.ua) d05.u.f207372a.e(pp2.f5.class).a(com.tencent.mm.plugin.finder.viewmodel.component.ua.class);
        uaVar.getClass();
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Application");
        ((Application) context2).registerActivityLifecycleCallbacks(new com.tencent.mm.plugin.finder.viewmodel.component.ta(uaVar));
        ri2.a aVar = ri2.a.f346303a;
        ri2.a.f346304b = 0;
        ri2.a.f346305c = 0L;
        ri2.a.f346306d = 0L;
        ri2.a.f346307e = "";
        ri2.a.f346308f = 0;
        ri2.a.f346309g = 0;
        ri2.a.f346310h = false;
        ri2.a.f346311i = false;
        aVar.e();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217117e.dead();
        this.f217116d.dead();
    }

    public final void qc(Map map, boolean z16) {
        if (map != null) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            map.put("if_jumpable_remind_finder", Integer.valueOf(z16 ? 1 : 0));
            ((kq1.a) vVar).lc("view_clk", ph5.c1.q(map), 25496);
        }
    }

    public b32.s1 sa(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return ((w6) bv4.n0.c(w6.class)).yc().x0(username);
    }

    public void sb(Context context, String nickname, String str, boolean z16, Map map, JSONObject jSONObject) throws JSONException {
        boolean z17;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        if (context != null) {
            HashMap map2 = this.f217118f;
            if (!map2.containsKey(nickname)) {
                new g32.m1(ph5.b0.c(nickname), null).j().K(new y1(this, nickname, context, jSONObject, str, z16, map));
                return;
            }
            FinderContact finderContact = (FinderContact) map2.get(nickname);
            String username = finderContact != null ? finderContact.getUsername() : null;
            if (com.tencent.mm.sdk.platformtools.x8.K0(username) || username == null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "username nil", null);
                tw4.u7.makeText(context, R.string.clo, 0).show();
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder("0,2,");
                sb6.append(nickname);
                sb6.append(",2,");
                sb6.append(str != null ? str : "");
                g0Var.kvStat(21172, sb6.toString());
                z17 = false;
            } else {
                Db(username, context, context, jSONObject);
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb7 = new StringBuilder("0,2,");
                sb7.append(nickname);
                sb7.append(",1,");
                sb7.append(str != null ? str : "");
                g0Var2.kvStat(21172, sb7.toString());
                z17 = true;
            }
            if (z16) {
                qc(map, z17);
            }
        }
    }

    public final void vb(String clickUsername, Context context, FinderItem finderItem, Context context2, JSONObject jSONObject) throws JSONException {
        g42.d dVarR;
        Intent intent = new Intent();
        intent.putExtra("finder_username", clickUsername);
        fz fzVar = jz.f126821y1;
        long localId = finderItem.field_id;
        if (localId == 0) {
            localId = finderItem.getLocalId();
        }
        fz.e(fzVar, context, intent, localId, null, 0, 2, false, 0, 192, null);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_entrance_type", 4);
        String stringExtra = intent.getStringExtra("key_udf_kv");
        if (stringExtra == null) {
            stringExtra = "";
        }
        lf0.g gVar = stringExtra.length() > 0 ? new lf0.g(stringExtra) : new lf0.g();
        gVar.h("enter_udfkv", jSONObject);
        intent.putExtra("key_udf_kv", gVar.toString());
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
        jz jzVarF = fzVar.f(context);
        if (jzVarF != null) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            al2 al2VarJ3 = jzVarF.J3();
            f3Var.getClass();
            kotlin.jvm.internal.o.g(clickUsername, "clickUsername");
            FinderClickMentionStruct finderClickMentionStruct = new FinderClickMentionStruct();
            finderClickMentionStruct.f53789d = finderClickMentionStruct.b("FeedId", f3Var.sa(finderItem.getId()), true);
            finderClickMentionStruct.f53790e = finderClickMentionStruct.b("SessionId", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya(), true);
            finderClickMentionStruct.f53791f = finderClickMentionStruct.b("PosterUsername", finderItem.getFeedObject().getUsername(), true);
            finderClickMentionStruct.f53792g = finderClickMentionStruct.b("ViewerUsername", np2.c.f(al2VarJ3), true);
            finderClickMentionStruct.f53793h = finderClickMentionStruct.b("MentionedUsername", clickUsername, true);
            finderClickMentionStruct.f53794i = al2VarJ3.getInteger(5);
            finderClickMentionStruct.f53795j = finderItem.getFeedObject().getOrgRecommendType();
            finderClickMentionStruct.f53796k = finderItem.getFeedObject().getLikeCount();
            finderClickMentionStruct.f53797l = finderItem.getFeedObject().getCommentCount();
            finderClickMentionStruct.k();
            f3Var.Dg(finderClickMentionStruct);
        }
        jz jzVarF2 = fzVar.f(context2);
        if (jzVarF2 == null || (dVarR = pp2.k9.R(jzVarF2, 0, 1, null)) == null) {
            return;
        }
        dVarR.a(new g42.a(20, finderItem.getId()));
    }

    public FinderItem ya(long j16) {
        return ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ld(j16);
    }

    public void yc(al2 al2Var, int i16, hj0 extStats) {
        kotlin.jvm.internal.o.g(extStats, "extStats");
        rg0.j1.d().g(new g32.u4(al2Var, i16, extStats, (String) null));
    }
}
