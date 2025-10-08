package md2;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorCommentManagerUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorCreateVoteUI;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ka;
import dz0.na;
import dz0.pa;
import f74.k8;
import fe2.l5;
import gf5.jx;
import gf5.m20;
import gf5.vc0;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.regex.Pattern;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.k9;
import pp2.qa;
import qb2.b7;
import qb2.fd;
import qb2.ge;
import qb2.nc;
import qb2.w6;
import sf2.j5;
import tw4.u7;
import vj.h9;
import vj.i9;
import wd2.e6;
import wq4.a02;
import wq4.a04;
import wq4.a71;
import wq4.ac1;
import wq4.ag2;
import wq4.al2;
import wq4.ao1;
import wq4.au1;
import wq4.cu2;
import wq4.df1;
import wq4.ew0;
import wq4.fw1;
import wq4.g06;
import wq4.gu2;
import wq4.hj0;
import wq4.hl4;
import wq4.hr1;
import wq4.hu1;
import wq4.is5;
import wq4.it3;
import wq4.iy2;
import wq4.iz3;
import wq4.j15;
import wq4.jo1;
import wq4.jp1;
import wq4.jt3;
import wq4.k52;
import wq4.k91;
import wq4.kc0;
import wq4.l91;
import wq4.la0;
import wq4.ly2;
import wq4.mk3;
import wq4.ms0;
import wq4.nu0;
import wq4.ny1;
import wq4.ny2;
import wq4.ok1;
import wq4.oy1;
import wq4.ps;
import wq4.pw2;
import wq4.q04;
import wq4.qx1;
import wq4.rv1;
import wq4.ry1;
import wq4.sf1;
import wq4.sm0;
import wq4.tf1;
import wq4.th1;
import wq4.tr1;
import wq4.tx1;
import wq4.tx2;
import wq4.ux1;
import wq4.uz1;
import wq4.vz1;
import wq4.wj3;
import wq4.wq6;
import wq4.ws1;
import wq4.xa1;
import wq4.xo1;
import wq4.xu4;
import wq4.yt1;
import wq4.z15;
import wq4.zt1;
import wq4.zw2;
import wq4.zx2;
import x52.nl;
import y62.me;
import y62.xb;
import y62.xu;
import zd2.c6;
import zd2.y6;

/* loaded from: classes3.dex */
public final class k4 {

    /* renamed from: a */
    public static final k4 f304092a = new k4();

    /* renamed from: b */
    public static final oh5.g f304093b = oh5.h.a(k0.f304085d);

    /* renamed from: c */
    public static final oh5.g f304094c = oh5.h.a(m0.f304116d);

    /* renamed from: d */
    public static final oh5.g f304095d = oh5.h.a(j1.f304072d);

    /* renamed from: e */
    public static final boolean f304096e;

    /* renamed from: f */
    public static com.tencent.mm.ui.widget.dialog.r3 f304097f;

    /* renamed from: g */
    public static final oh5.g f304098g;

    /* renamed from: h */
    public static final Map f304099h;

    /* renamed from: i */
    public static final Map f304100i;

    /* renamed from: j */
    public static int f304101j;

    static {
        nl nlVar = nl.f420402a;
        f304096e = ((Number) nl.I4.p()).intValue() == 1;
        oh5.h.a(s2.f304188d);
        oh5.h.a(r2.f304176d);
        f304098g = oh5.h.a(n0.f304126d);
        f304099h = new HashMap();
        f304100i = new HashMap();
        f304101j = -1;
    }

    public static /* synthetic */ void D2(k4 k4Var, long j16, String str, int i16, int i17, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            i17 = 1;
        }
        k4Var.C2(j16, str, i16, i17);
    }

    public static /* synthetic */ int F0(k4 k4Var, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = 0;
        }
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        return k4Var.E0(i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String G0(md2.k4 r4, java.lang.String r5, java.lang.String r6, boolean r7, int r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.G0(md2.k4, java.lang.String, java.lang.String, boolean, int, java.lang.Object):java.lang.String");
    }

    public static final void H2(lf0.g gVar, k52 k52Var) {
        if (k52Var == null) {
            return;
        }
        int iOptInt = gVar.optInt("tag_id");
        String strOptString = gVar.optString("tag_name");
        int iOptInt2 = gVar.optInt("show_primary_tag");
        int iOptInt3 = gVar.optInt("need_poi");
        k52Var.set(0, Integer.valueOf(iOptInt));
        k52Var.set(1, strOptString);
        k52Var.set(4, Integer.valueOf(iOptInt2));
        k52Var.set(5, Integer.valueOf(iOptInt3));
    }

    public static final void O(Context context) {
        String str;
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ce(1);
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        if (v0Var == null || (str = v0Var.f444185n) == null) {
            str = "";
        }
        String str2 = str;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "#enterShopCustomerService-enterChatting anchorUsername=".concat(str2), null);
        bv4.m mVarC = bv4.n0.c(na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        na.F8((na) mVarC, context, str2, 1, null, null, null, null, null, 240, null);
    }

    public static ArrayList O0(k4 k4Var, int i16, Date beginDate, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            beginDate = new Date(f304092a.P0());
        }
        k4Var.getClass();
        kotlin.jvm.internal.o.g(beginDate, "beginDate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ji5.i iVarK = ji5.p.k(ji5.p.l(0, 60), 5);
        int i18 = iVarK.f280342d;
        int i19 = iVarK.f280343e;
        int i26 = iVarK.f280344f;
        if ((i26 > 0 && i18 <= i19) || (i26 < 0 && i19 <= i18)) {
            while (true) {
                arrayList.add(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e0s, j4.f304079a.z(i18)));
                if (i18 == i19) {
                    break;
                }
                i18 += i26;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("getNoticePicker", (String) it.next(), null);
        }
        for (int i27 = 0; i27 < i16; i27++) {
            arrayList2.add(arrayList);
        }
        Object objClone = arrayList.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        ArrayList arrayList3 = (ArrayList) objClone;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(beginDate);
        int i28 = (calendar.get(12) / 5) + 1;
        for (int i29 = 0; i29 < i28; i29++) {
            arrayList3.remove(0);
        }
        arrayList2.remove(0);
        if (!arrayList3.isEmpty()) {
            arrayList2.add(0, arrayList3);
        }
        return arrayList2;
    }

    public static boolean R1(k4 k4Var, String str, String str2, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        k4Var.getClass();
        if (z16) {
            return x8.D0(str, str2);
        }
        return (true ^ (str == null || str.length() == 0)) & x8.D0(str, str2);
    }

    public static /* synthetic */ int V0(k4 k4Var, tb2.e eVar, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        return k4Var.U0(eVar, z16, z17);
    }

    public static final ps X0(vz1 vz1Var) {
        k4 k4Var;
        Object next;
        Object next2;
        kotlin.jvm.internal.o.f(vz1Var.getList(0), "getCdn_trans_info(...)");
        if (!(!r1.isEmpty())) {
            return null;
        }
        LinkedList list = vz1Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getCdn_trans_info(...)");
        Iterator it = list.iterator();
        do {
            boolean zHasNext = it.hasNext();
            k4Var = f304092a;
            if (!zHasNext) {
                break;
            }
        } while (!(((ps) it.next()).f407597i == k4Var.j0()));
        LinkedList list2 = vz1Var.getList(0);
        kotlin.jvm.internal.o.f(list2, "getCdn_trans_info(...)");
        Iterator it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (((ps) next).f407597i == k4Var.j0()) {
                break;
            }
        }
        ps psVar = (ps) next;
        if (!k4Var.j0() || psVar != null) {
            return psVar;
        }
        LinkedList list3 = vz1Var.getList(0);
        kotlin.jvm.internal.o.f(list3, "getCdn_trans_info(...)");
        Iterator it6 = list3.iterator();
        while (true) {
            if (!it6.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it6.next();
            if (((ps) next2).f407597i == 0) {
                break;
            }
        }
        ps psVar2 = (ps) next2;
        StringBuilder sb6 = new StringBuilder("getReplayTransitionInfo findBackupCdnTransInfo firstTargetVideoTagType result is null, backupTargetVideoTagType result is null:");
        sb6.append(psVar2 == null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveUtil", sb6.toString(), null);
        return psVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    public static final ps Y0(vz1 vz1Var, int i16) {
        k4 k4Var;
        Object next;
        ps next2;
        LinkedList list = vz1Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getCdn_trans_info(...)");
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k4Var = f304092a;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            ps psVar = (ps) next;
            if (psVar.f407598m == i16 && psVar.f407597i == k4Var.j0()) {
                break;
            }
        }
        ps psVar2 = (ps) next;
        if (k4Var.j0() && psVar2 == null) {
            LinkedList list2 = vz1Var.getList(0);
            kotlin.jvm.internal.o.f(list2, "getCdn_trans_info(...)");
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = 0;
                    break;
                }
                next2 = it5.next();
                ps psVar3 = (ps) next2;
                if (psVar3.f407598m == i16 && psVar3.f407597i == 0) {
                    break;
                }
            }
            psVar2 = next2;
            StringBuilder sb6 = new StringBuilder("getReplayTransitionInfo findTargetCdnTransInfo firstTargetVideoTagType result is null, backupTargetVideoTagType result is null:");
            sb6.append(psVar2 == null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveUtil", sb6.toString(), null);
        }
        return psVar2;
    }

    public static void b3(k4 k4Var, View view, int i16, int i17, int i18, Object obj) {
        int i19 = i18 & 2;
        oh5.g gVar = f304098g;
        if (i19 != 0) {
            k4Var.getClass();
            i16 = ((Number) ((oh5.n) gVar).getValue()).intValue();
        }
        if ((i18 & 4) != 0) {
            k4Var.getClass();
            i17 = ((Number) ((oh5.n) gVar).getValue()).intValue();
        }
        k4Var.getClass();
        kotlin.jvm.internal.o.g(view, "view");
        view.post(new g3(view, i16, i17));
    }

    public static void c(k4 k4Var, ViewGroup root, com.tencent.mm.plugin.finder.live.plugin.i plugin, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        k4Var.getClass();
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        if (k4Var.z1(root)) {
            ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z16) {
                marginLayoutParams.setMarginStart(f304092a.B0(plugin) - ((int) root.getContext().getResources().getDimension(R.dimen.c8)));
            }
            if (z17) {
                marginLayoutParams.setMarginEnd((int) root.getContext().getResources().getDimension(R.dimen.db));
            }
        }
    }

    public static /* synthetic */ void h(k4 k4Var, String str, View view, boolean z16, boolean z17, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        boolean z18 = z16;
        if ((i17 & 8) != 0) {
            z17 = true;
        }
        boolean z19 = z17;
        if ((i17 & 16) != 0) {
            i16 = -1;
        }
        k4Var.g(str, view, z18, z19, i16);
    }

    public static /* synthetic */ hj0 m0(k4 k4Var, tb2.e eVar, int i16, String str, int i17, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            str = "";
        }
        if ((i18 & 8) != 0) {
            i17 = -1;
        }
        return k4Var.l0(eVar, i16, str, i17);
    }

    public static /* synthetic */ void m3(k4 k4Var, ViewGroup viewGroup, String str, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        k4Var.l3(viewGroup, str, z16, z17);
    }

    public static final void r3(View view) {
        k4 k4Var = f304092a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iU0 = (int) k4Var.u0(context, view.getPaddingLeft());
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iU02 = (int) k4Var.u0(context2, view.getPaddingRight());
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        int iU03 = (int) k4Var.u0(context3, view.getPaddingTop());
        Context context4 = view.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        view.setPadding(iU0, iU03, iU02, (int) k4Var.u0(context4, view.getPaddingBottom()));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width > 0) {
            Context context5 = view.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            layoutParams.width = (int) k4Var.u0(context5, layoutParams.width);
        }
        if (layoutParams.height > 0) {
            Context context6 = view.getContext();
            kotlin.jvm.internal.o.f(context6, "getContext(...)");
            layoutParams.height = (int) k4Var.u0(context6, layoutParams.height);
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Context context7 = view.getContext();
            kotlin.jvm.internal.o.f(context7, "getContext(...)");
            layoutParams2.leftMargin = (int) k4Var.u0(context7, layoutParams2.leftMargin);
            Context context8 = view.getContext();
            kotlin.jvm.internal.o.f(context8, "getContext(...)");
            layoutParams2.rightMargin = (int) k4Var.u0(context8, layoutParams2.rightMargin);
            Context context9 = view.getContext();
            kotlin.jvm.internal.o.f(context9, "getContext(...)");
            layoutParams2.topMargin = (int) k4Var.u0(context9, layoutParams2.topMargin);
            Context context10 = view.getContext();
            kotlin.jvm.internal.o.f(context10, "getContext(...)");
            layoutParams2.bottomMargin = (int) k4Var.u0(context10, layoutParams2.bottomMargin);
        }
        view.setLayoutParams(layoutParams);
    }

    public static void u2(k4 k4Var, String str, di5.l lVar, di5.l lVar2, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        if ((i16 & 4) != 0) {
            lVar2 = null;
        }
        k4Var.getClass();
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(f5.class).c(oe2.r4.class))).H).getValue());
        q04 q04Var = new q04();
        String str2 = str == null ? "" : str;
        Pattern patternCompile = Pattern.compile("&?token=[^&]*");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str2).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.b(strReplaceAll.getBytes()));
        q04Var.set(0, str);
        q04Var.set(1, str);
        String strK = j42.k.k(strReplaceAll);
        q04Var.set(46, strK);
        q04Var.set(47, strK);
        gj0.c cVarA = m1Var.a(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null));
        cVarA.f247285d = new p2(lVar2, lVar, str);
        cVarA.f();
    }

    public static ArrayList x0(k4 k4Var, int i16, int i17, boolean z16, Date beginDate, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            z16 = false;
        }
        if ((i18 & 8) != 0) {
            beginDate = new Date(k4Var.P0());
        }
        k4Var.getClass();
        kotlin.jvm.internal.o.g(beginDate, "beginDate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        k4Var.Q0(arrayList, i17);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("getNoticePicker", (String) it.next(), null);
        }
        for (int i19 = 0; i19 < i16; i19++) {
            arrayList2.add(arrayList);
        }
        Object objClone = arrayList.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        ArrayList arrayList3 = (ArrayList) objClone;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(beginDate);
        int i26 = calendar.get(11);
        if (z16) {
            if (i26 >= 0) {
                int i27 = 0;
                while (true) {
                    arrayList3.remove(0);
                    if (i27 == i26) {
                        break;
                    }
                    i27++;
                }
            }
            arrayList2.remove(0);
            if (!arrayList3.isEmpty()) {
                arrayList2.add(0, arrayList3);
            }
        } else {
            for (int i28 = 0; i28 < i26; i28++) {
                arrayList3.remove(0);
            }
            arrayList2.remove(0);
            if (beginDate.getMinutes() >= 55) {
                arrayList3.remove(0);
            }
            if (!arrayList3.isEmpty()) {
                arrayList2.add(0, arrayList3);
            }
        }
        return arrayList2;
    }

    public static void y0(k4 k4Var, ArrayList result, int i16, int i17, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i17 = R.string.e0s;
        }
        k4Var.getClass();
        kotlin.jvm.internal.o.g(result, "result");
        ArrayList arrayList = new ArrayList();
        for (int i19 = 0; i19 < 60; i19++) {
            arrayList.add(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(i17, j4.f304079a.z(i19)));
        }
        for (int i26 = 0; i26 < i16; i26++) {
            result.add(arrayList);
        }
    }

    public final boolean A(yd2.c commentData) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(commentData, "commentData");
        if (kotlin.jvm.internal.o.b(commentData.c(), nt0.w1.s()) || commentData.h() != 20032 || !S1(commentData.c())) {
            if (commentData.h() != 20034) {
                return false;
            }
            Object obj = null;
            yd2.b bVar = commentData instanceof yd2.b ? (yd2.b) commentData : null;
            if (bVar != null && (arrayList = bVar.f434881n) != null) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    FinderContact finderContact = (FinderContact) ((th1) next).getCustom(0);
                    if (kotlin.jvm.internal.o.b(finderContact != null ? finderContact.getUsername() : null, nt0.w1.s())) {
                        obj = next;
                        break;
                    }
                }
                obj = (th1) obj;
            }
            if (obj == null) {
                return false;
            }
        }
        return true;
    }

    public final boolean A0() {
        return ((Boolean) ((oh5.n) f304094c).getValue()).booleanValue();
    }

    public final boolean A1() {
        if (th0.q.Q1 != null) {
            return true;
        }
        return di0.b.T1 != null;
    }

    public final void A2(tb2.e eVar, Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
        if (v0Var != null) {
            v0Var.p6(z16);
        }
        ci0.a aVar = ci0.a.f23895a;
        if (z16) {
            if (th0.q.Q1 == null) {
                th0.q.Q1 = new th0.q(aVar.a());
            }
            th0.q qVar = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar);
            qVar.b0(true);
            u7.h(context, context.getResources().getString(R.string.d52));
            return;
        }
        if (th0.q.Q1 == null) {
            th0.q.Q1 = new th0.q(aVar.a());
        }
        th0.q qVar2 = th0.q.Q1;
        kotlin.jvm.internal.o.d(qVar2);
        qVar2.b0(false);
        u7.h(context, context.getResources().getString(R.string.d4e));
    }

    public final void B(tb2.e liveData, y6 recordableItem) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(recordableItem, "recordableItem");
        long j16 = ((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0);
        j15 j15Var = recordableItem.f444357e;
        if (j15Var == null || j16 == j15Var.getLong(0)) {
            return;
        }
        recordableItem.a(null);
    }

    public final int B0(com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        if (iVar == null) {
            return 0;
        }
        Context context = iVar.f106919f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return C0(context, X1(iVar.S0()) || D1(iVar.S0()));
    }

    public final boolean B1() {
        return th0.q.Q1 != null;
    }

    public final boolean B2() {
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (!(v0Var != null && v0Var.Z1 == 2)) {
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var2 != null && v0Var2.X1 == 2) {
                return true;
            }
        }
        zd2.v0 v0Var3 = (zd2.v0) ncVar.i(zd2.v0.class);
        if (ah0.v.y(v0Var3 != null ? v0Var3.Y1 : 0, 787040)) {
            zd2.v0 v0Var4 = (zd2.v0) ncVar.i(zd2.v0.class);
            if (!ah0.v.y(v0Var4 != null ? v0Var4.W1 : 0, 787040)) {
                return true;
            }
        }
        return false;
    }

    public final boolean C(yd2.c commentData) {
        kotlin.jvm.internal.o.g(commentData, "commentData");
        return commentData.h() == 20002 && kotlin.jvm.internal.o.b(commentData.f(), nt0.w1.s());
    }

    public final int C0(Context context, boolean z16) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        kotlin.jvm.internal.o.g(context, "context");
        int iH = oj.u(context, false) ? nk.h(context) : 0;
        int iC = z16 ? nk.c(context) : 0;
        if (z16) {
            if (iH < iC) {
                iH = iC;
            }
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.dv);
        } else {
            if (iH <= 0) {
                return context.getResources().getDimensionPixelOffset(R.dimen.cz);
            }
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.dv);
        }
        return iH + dimensionPixelOffset;
    }

    public final boolean C1(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        return f304092a.A1() || ((zd2.v0) liveData.a(zd2.v0.class)).Q;
    }

    public final void C2(long j16, String username, int i16, int i17) {
        kotlin.jvm.internal.o.g(username, "username");
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = j16;
        kaVar.f213395g = username;
        kaVar.f213396h = i16;
        kaVar.f213392d = i17;
        kaVar.f213390b = 8;
        feedUpdateEvent.e();
        jp1 jp1VarMc = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).mc(j16);
        if (jp1VarMc != null) {
            jp1VarMc.set(2, Integer.valueOf(i16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "notify live:" + j16 + " status change to:" + i16 + ' ', null);
    }

    public final boolean D(Context context, tb2.e buContext, String title, String desc, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        boolean z16 = !A1() && e2(buContext, null);
        if (z16) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            View viewInflate = View.inflate(context, R.layout.ayl, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            roundedCornerFrameLayout.b(lk.a(context, 12), lk.a(context, 12), 0.0f, 0.0f);
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.eb4);
            kotlin.jvm.internal.o.d(textView);
            sj.a(textView);
            kotlin.jvm.internal.o.d(textView2);
            sj.a(textView2);
            textView.setText(title);
            textView2.setText(desc);
            Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
            Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
            button.setOnClickListener(new c1(buContext, i1Var, context, aVar));
            button2.setOnClickListener(new d1(i1Var));
            i1Var.f198461i = new e1(i1Var, roundedCornerFrameLayout);
            i1Var.e(true);
            i1Var.u();
        }
        return z16;
    }

    public final oh5.l D0(Context context) {
        Activity activity;
        int i16;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        kotlin.jvm.internal.o.g(context, "context");
        int i17 = nk.b(context).x;
        int height = nk.b(context).y;
        boolean z16 = context instanceof Activity;
        View viewFindViewById = null;
        Activity activity2 = z16 ? (Activity) context : null;
        if ((activity2 == null || (finderLiveVisitorPluginLayout = (FinderLiveVisitorPluginLayout) activity2.findViewById(R.id.fq1)) == null) ? false : finderLiveVisitorPluginLayout.getIsPresentedInTimeLineUI()) {
            activity = z16 ? (Activity) context : null;
            if (activity != null) {
                i16 = R.id.fs6;
                viewFindViewById = activity.findViewById(i16);
            }
        } else {
            activity = z16 ? (Activity) context : null;
            if (activity != null) {
                i16 = R.id.evz;
                viewFindViewById = activity.findViewById(i16);
            }
        }
        if (viewFindViewById != null && viewFindViewById.getWidth() > 0 && viewFindViewById.getHeight() > 0) {
            int width = viewFindViewById.getWidth();
            height = viewFindViewById.getHeight();
            i17 = width;
        }
        return new oh5.l(Integer.valueOf(i17), Integer.valueOf(height));
    }

    public final boolean D1(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        return A1() && ((zd2.v0) liveData.a(zd2.v0.class)).O4;
    }

    public final void E(String errorMsg) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        throw new RuntimeException("plugin inflateError throw exception: ".concat(errorMsg));
    }

    public final int E0(int i16, int i17) {
        return g82.a.f236748a.d(i16, i17);
    }

    public final boolean E1(tb2.e eVar) {
        return ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, TPMediaCodecProfileLevel.HEVCHighTierLevel62);
    }

    public final void E2(tb2.e buContext, aj0.c statusMonitor) {
        rc2.d2 d2Var;
        rc2.d2 d2Var2;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        j5 j5Var = ((c6) buContext.a(c6.class)).f443668w;
        qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        if (tVar != null) {
            boolean z16 = tVar.f335632p;
            k4 k4Var = f304092a;
            if (!z16 || k4Var.A1()) {
                aj0.b bVar = aj0.b.G2;
                Bundle bundle = new Bundle();
                qx1 qx1VarJ2 = k4Var.J2(tVar);
                bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1VarJ2 != null ? qx1VarJ2.toByteArray() : null);
                statusMonitor.statusChange(bVar, bundle);
                LiveRoomControllerStore liveRoomControllerStore = nc.F;
                if (liveRoomControllerStore != null && (d2Var2 = (rc2.d2) liveRoomControllerStore.controller(rc2.d2.class)) != null) {
                    d2Var2.O3(null, null);
                }
            } else {
                long jI = tVar.f335631o ? ji5.p.i(new ji5.k(1, tVar.f335633q), hi5.e.f262034d) : 0L;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[notifyBubble] delay = " + jI, null);
                ah0.v.T(jI * ((long) 1000), x2.f304287d);
            }
        }
        LiveRoomControllerStore liveRoomControllerStore2 = nc.F;
        if (liveRoomControllerStore2 == null || (d2Var = (rc2.d2) liveRoomControllerStore2.controller(rc2.d2.class)) == null) {
            return;
        }
        d2Var.O3(null, null);
    }

    public final boolean F(boolean z16, zx2 switchInfo) {
        kotlin.jvm.internal.o.g(switchInfo, "switchInfo");
        if (z16) {
            nl nlVar = nl.f420402a;
            if (((Boolean) ((q32.a) ((oh5.n) nl.f420471i4).getValue()).p()).booleanValue()) {
                return true;
            }
            String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_RANK_PERMISSION_SHOW_STRING_SYNC, "");
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "permissionAppids:" + strV + ", switchInfo.game_app_id:" + switchInfo.getString(0), null);
            kotlin.jvm.internal.o.d(strV);
            String string = switchInfo.getString(0);
            if (!wk5.n0.y(strV, string != null ? string : "", false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F1(th1 th1Var) {
        LinkedList list = th1Var != null ? th1Var.getList(11) : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((tf1) it.next()).getInteger(0) == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void F2(Context context, IEmojiInfo emoji) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(emoji, "emoji");
        String md52 = emoji.getMd5();
        boolean z16 = x8.f182599a;
        if (md52 == null) {
            md52 = "";
        }
        vj.u uVar = new vj.u(md52, emoji);
        uVar.f383174e = true;
        uVar.f383170a = 76;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveUtil", "emoticon liteapp service not found", null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(context, uVar);
        }
    }

    public final void G(AppCompatActivity appCompatActivity, int i16) {
        Window window;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "activity:" + appCompatActivity + " clear flag:" + i16, null);
        if (appCompatActivity == null || (window = appCompatActivity.getWindow()) == null) {
            return;
        }
        window.clearFlags(i16);
    }

    public final boolean G1(cu2 cu2Var) {
        Integer numValueOf = cu2Var != null ? Integer.valueOf(cu2Var.getInteger(11)) : null;
        return numValueOf != null && numValueOf.intValue() == 10000002;
    }

    public final LinkedList G2(List list, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(list, "list");
        if (linkedList == null) {
            linkedList = new LinkedList();
        } else {
            linkedList.clear();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            df1 df1Var = new df1();
            df1Var.parseFrom(bArr);
            linkedList.add(df1Var);
        }
        return linkedList;
    }

    public final boolean H(LinkedList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            if (((k91) it.next()).getInteger(2) == 2) {
                return true;
            }
        }
        return false;
    }

    public final long H0(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        long jT = ((zd2.v0) buContext.a(zd2.v0.class)).P4 ? rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L) : rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L);
        if (jT != 0 && !((zd2.v0) buContext.a(zd2.v0.class)).P) {
            return jT;
        }
        long j16 = ((zd2.v0) buContext.a(zd2.v0.class)).H1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "replace user page live func switch flag with joinLive cgi flag:" + j16 + '!', null);
        return j16;
    }

    public final boolean H1(tb2.e eVar) {
        return !ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 8);
    }

    public final void I(Context context, String url) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        Object systemService = context.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, url));
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = context.getString(R.string.guh);
        b4Var.c();
    }

    public final long I0(jp1 jp1Var) {
        if (jp1Var != null) {
            return jp1Var.getLong(51);
        }
        return 0L;
    }

    public final boolean I1(tb2.e eVar) {
        return ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 8388608);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:290:0x0031. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:291:0x0034. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:292:0x0037. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:293:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0088 A[Catch: Exception -> 0x02e4, TryCatch #16 {Exception -> 0x02e4, blocks: (B:277:0x000a, B:282:0x001b, B:290:0x0031, B:291:0x0034, B:292:0x0037, B:294:0x003d, B:296:0x0048, B:305:0x005d, B:304:0x0056, B:306:0x0064, B:308:0x006f, B:318:0x0088, B:316:0x007e, B:319:0x008f, B:321:0x009a, B:331:0x00b3, B:329:0x00a9, B:332:0x00ba, B:334:0x00c5, B:343:0x00da, B:342:0x00d3, B:344:0x00e1, B:346:0x00ec, B:355:0x0101, B:354:0x00fa, B:356:0x0108, B:358:0x0113, B:367:0x0128, B:366:0x0121, B:368:0x012f, B:370:0x013a, B:379:0x014f, B:378:0x0148, B:380:0x0156, B:382:0x0161, B:391:0x0176, B:390:0x016f, B:392:0x017d, B:394:0x0188, B:403:0x019d, B:402:0x0196, B:404:0x01a4, B:406:0x01af, B:415:0x01c4, B:414:0x01bd, B:416:0x01cb, B:418:0x01d6, B:427:0x01eb, B:426:0x01e4, B:428:0x01f2, B:430:0x01fd, B:439:0x0212, B:438:0x020b, B:440:0x0219, B:442:0x0224, B:451:0x0239, B:450:0x0232, B:452:0x0240, B:454:0x024b, B:463:0x0260, B:462:0x0259, B:464:0x026b, B:466:0x0276, B:475:0x028b, B:474:0x0284, B:476:0x0291, B:478:0x029c, B:487:0x02b1, B:486:0x02aa, B:488:0x02b7, B:490:0x02c2, B:499:0x02d7, B:498:0x02d0, B:281:0x0014, B:495:0x02cb, B:387:0x016a, B:435:0x0206, B:483:0x02a5, B:459:0x0254, B:399:0x0191, B:301:0x0051, B:278:0x000f, B:339:0x00ce, B:447:0x022d, B:363:0x011c, B:313:0x0079, B:411:0x01b8, B:351:0x00f5, B:326:0x00a4, B:375:0x0143, B:471:0x027f, B:423:0x01df), top: B:541:0x000a, inners: #0, #1, #2, #3, #4, #5, #6, #7, #8, #9, #10, #11, #12, #13, #14, #15, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x00b3 A[Catch: Exception -> 0x02e4, TryCatch #16 {Exception -> 0x02e4, blocks: (B:277:0x000a, B:282:0x001b, B:290:0x0031, B:291:0x0034, B:292:0x0037, B:294:0x003d, B:296:0x0048, B:305:0x005d, B:304:0x0056, B:306:0x0064, B:308:0x006f, B:318:0x0088, B:316:0x007e, B:319:0x008f, B:321:0x009a, B:331:0x00b3, B:329:0x00a9, B:332:0x00ba, B:334:0x00c5, B:343:0x00da, B:342:0x00d3, B:344:0x00e1, B:346:0x00ec, B:355:0x0101, B:354:0x00fa, B:356:0x0108, B:358:0x0113, B:367:0x0128, B:366:0x0121, B:368:0x012f, B:370:0x013a, B:379:0x014f, B:378:0x0148, B:380:0x0156, B:382:0x0161, B:391:0x0176, B:390:0x016f, B:392:0x017d, B:394:0x0188, B:403:0x019d, B:402:0x0196, B:404:0x01a4, B:406:0x01af, B:415:0x01c4, B:414:0x01bd, B:416:0x01cb, B:418:0x01d6, B:427:0x01eb, B:426:0x01e4, B:428:0x01f2, B:430:0x01fd, B:439:0x0212, B:438:0x020b, B:440:0x0219, B:442:0x0224, B:451:0x0239, B:450:0x0232, B:452:0x0240, B:454:0x024b, B:463:0x0260, B:462:0x0259, B:464:0x026b, B:466:0x0276, B:475:0x028b, B:474:0x0284, B:476:0x0291, B:478:0x029c, B:487:0x02b1, B:486:0x02aa, B:488:0x02b7, B:490:0x02c2, B:499:0x02d7, B:498:0x02d0, B:281:0x0014, B:495:0x02cb, B:387:0x016a, B:435:0x0206, B:483:0x02a5, B:459:0x0254, B:399:0x0191, B:301:0x0051, B:278:0x000f, B:339:0x00ce, B:447:0x022d, B:363:0x011c, B:313:0x0079, B:411:0x01b8, B:351:0x00f5, B:326:0x00a4, B:375:0x0143, B:471:0x027f, B:423:0x01df), top: B:541:0x000a, inners: #0, #1, #2, #3, #4, #5, #6, #7, #8, #9, #10, #11, #12, #13, #14, #15, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0240 A[Catch: Exception -> 0x02e4, FALL_THROUGH, TryCatch #16 {Exception -> 0x02e4, blocks: (B:277:0x000a, B:282:0x001b, B:290:0x0031, B:291:0x0034, B:292:0x0037, B:294:0x003d, B:296:0x0048, B:305:0x005d, B:304:0x0056, B:306:0x0064, B:308:0x006f, B:318:0x0088, B:316:0x007e, B:319:0x008f, B:321:0x009a, B:331:0x00b3, B:329:0x00a9, B:332:0x00ba, B:334:0x00c5, B:343:0x00da, B:342:0x00d3, B:344:0x00e1, B:346:0x00ec, B:355:0x0101, B:354:0x00fa, B:356:0x0108, B:358:0x0113, B:367:0x0128, B:366:0x0121, B:368:0x012f, B:370:0x013a, B:379:0x014f, B:378:0x0148, B:380:0x0156, B:382:0x0161, B:391:0x0176, B:390:0x016f, B:392:0x017d, B:394:0x0188, B:403:0x019d, B:402:0x0196, B:404:0x01a4, B:406:0x01af, B:415:0x01c4, B:414:0x01bd, B:416:0x01cb, B:418:0x01d6, B:427:0x01eb, B:426:0x01e4, B:428:0x01f2, B:430:0x01fd, B:439:0x0212, B:438:0x020b, B:440:0x0219, B:442:0x0224, B:451:0x0239, B:450:0x0232, B:452:0x0240, B:454:0x024b, B:463:0x0260, B:462:0x0259, B:464:0x026b, B:466:0x0276, B:475:0x028b, B:474:0x0284, B:476:0x0291, B:478:0x029c, B:487:0x02b1, B:486:0x02aa, B:488:0x02b7, B:490:0x02c2, B:499:0x02d7, B:498:0x02d0, B:281:0x0014, B:495:0x02cb, B:387:0x016a, B:435:0x0206, B:483:0x02a5, B:459:0x0254, B:399:0x0191, B:301:0x0051, B:278:0x000f, B:339:0x00ce, B:447:0x022d, B:363:0x011c, B:313:0x0079, B:411:0x01b8, B:351:0x00f5, B:326:0x00a4, B:375:0x0143, B:471:0x027f, B:423:0x01df), top: B:541:0x000a, inners: #0, #1, #2, #3, #4, #5, #6, #7, #8, #9, #10, #11, #12, #13, #14, #15, #17, #18 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final qd2.t I2(byte[] r8) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.I2(byte[]):qd2.t");
    }

    public final ms0 J(int i16, LinkedList itemList) {
        com.tencent.mm.protobuf.e au1Var;
        com.tencent.mm.protobuf.e yt1Var;
        kotlin.jvm.internal.o.g(itemList, "itemList");
        ms0 ms0Var = new ms0();
        switch (i16) {
            case 101:
                au1Var = new au1();
                au1Var.set(2, itemList);
                yt1Var = au1Var;
                break;
            case 102:
                au1Var = new zt1();
                au1Var.set(2, itemList);
                yt1Var = au1Var;
                break;
            case 103:
                yt1Var = new yt1();
                yt1Var.set(3, (is5) ph5.n0.X(itemList));
                break;
            default:
                yt1Var = null;
                break;
        }
        if (yt1Var != null) {
            ms0Var.set(0, Integer.valueOf(i16));
            ms0Var.set(1, com.tencent.mm.protobuf.g.b(yt1Var != null ? yt1Var.toByteArray() : null));
        }
        return ms0Var;
    }

    public final int J0(int i16, int i17, int i18) {
        int iE = kc.e();
        int i19 = i17 - iE;
        int i26 = i17 - i16;
        int i27 = (i19 > i26 || i19 > i18) ? i18 : i19;
        if (i19 <= 0) {
            i27 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getLotteryRemainTime serverTime:" + iE + ",beginTime:" + i16 + ",endTime:" + i17 + ",remainTime:" + i18 + ",calRemainTime:" + i19 + ",duration:" + i26 + ",result:" + i27, null);
        return i27;
    }

    public final boolean J1(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        int i16 = ((zd2.v0) buContext.a(zd2.v0.class)).G1;
        boolean zY = i16 != -1 ? ah0.v.y(i16, 2097152) : false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableComment] isDisable = " + zY, null);
        return zY;
    }

    public final qx1 J2(j5 data) {
        qx1 qx1Var;
        kotlin.jvm.internal.o.g(data, "data");
        try {
            if (data instanceof qd2.h0) {
                qx1Var = new qx1();
                qx1Var.set(0, 4);
            } else if (data instanceof qd2.y) {
                qx1Var = new qx1();
                qx1Var.set(0, 1);
            } else if (data instanceof qd2.x) {
                qx1Var = new qx1();
                qx1Var.set(0, 2);
            } else if (data instanceof qd2.z) {
                qx1Var = new qx1();
                qx1Var.set(0, 3);
            } else if (data instanceof qd2.m0) {
                qx1Var = new qx1();
                qx1Var.set(0, 5);
            } else if (data instanceof qd2.i0) {
                qx1Var = new qx1();
                qx1Var.set(0, 21);
            } else if (data instanceof qd2.k0) {
                qx1Var = new qx1();
                qx1Var.set(0, 6);
            } else if (data instanceof qd2.f0) {
                qx1Var = new qx1();
                qx1Var.set(0, 7);
            } else if (data instanceof qd2.v) {
                qx1Var = new qx1();
                qx1Var.set(0, 8);
            } else if (data instanceof qd2.u) {
                qx1Var = new qx1();
                qx1Var.set(0, 11);
            } else if (data instanceof qd2.d0) {
                qx1Var = new qx1();
                qx1Var.set(0, 13);
            } else if (data instanceof qd2.a0) {
                qx1Var = new qx1();
                qx1Var.set(0, 14);
            } else if (data instanceof qd2.b0) {
                qx1Var = new qx1();
                qd2.b0 b0Var = data instanceof qd2.b0 ? (qd2.b0) data : null;
                qx1Var.set(0, Integer.valueOf(b0Var != null ? b0Var.f335570w : 999));
            } else if (data instanceof qd2.g0) {
                qx1Var = new qx1();
                qx1Var.set(0, 19);
            } else if (data instanceof qd2.c0) {
                qx1Var = new qx1();
                qx1Var.set(0, 20);
            } else {
                qx1Var = null;
            }
            if (qx1Var != null) {
                try {
                    qd2.t tVar = data instanceof qd2.t ? (qd2.t) data : null;
                    if (tVar != null) {
                        tVar.f(qx1Var);
                    }
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "e.msg = " + e.getMessage(), null);
                    return qx1Var;
                }
            }
        } catch (Exception e17) {
            e = e17;
            qx1Var = null;
        }
        return qx1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K(tb2.e r10, wq4.iz3 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.K(tb2.e, wq4.iz3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String K0(wq4.or1 r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            java.lang.String r0 = ""
            if (r8 != 0) goto L5
            return r0
        L5:
            r1 = 2
            java.lang.String r2 = r8.getString(r1)
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L24
            int r6 = r2.length()
            if (r6 <= 0) goto L17
            r6 = r4
            goto L18
        L17:
            r6 = r5
        L18:
            if (r6 == 0) goto L1b
            goto L1c
        L1b:
            r2 = r3
        L1c:
            if (r2 == 0) goto L24
            java.lang.String r1 = r8.getString(r1)
            if (r1 != 0) goto L9c
        L24:
            int r1 = r8.getInteger(r5)
            switch(r1) {
                case 1: goto L65;
                case 2: goto L57;
                case 3: goto L65;
                case 4: goto L49;
                case 5: goto L3b;
                case 6: goto L2d;
                default: goto L2b;
            }
        L2b:
            goto L98
        L2d:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131766644(0x7f102d74, float:1.9164484E38)
            java.lang.String r0 = r8.getString(r0)
            goto L98
        L3b:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131766643(0x7f102d73, float:1.9164482E38)
            java.lang.String r0 = r8.getString(r0)
            goto L98
        L49:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131764407(0x7f1024b7, float:1.9159947E38)
            java.lang.String r0 = r8.getString(r0)
            goto L98
        L57:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131764506(0x7f10251a, float:1.9160147E38)
            java.lang.String r0 = r8.getString(r0)
            goto L98
        L65:
            java.lang.String r8 = r8.getString(r4)
            if (r8 == 0) goto L8b
            int r0 = r8.length()
            if (r0 <= 0) goto L72
            goto L73
        L72:
            r4 = r5
        L73:
            if (r4 == 0) goto L76
            r3 = r8
        L76:
            if (r3 == 0) goto L8b
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131764445(0x7f1024dd, float:1.9160024E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r3}
            java.lang.String r0 = r8.getString(r0, r1)
            if (r0 != 0) goto L98
        L8b:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131764501(0x7f102515, float:1.9160137E38)
            java.lang.String r0 = r8.getString(r0)
        L98:
            kotlin.jvm.internal.o.d(r0)
            r1 = r0
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.K0(wq4.or1):java.lang.String");
    }

    public final boolean K1(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = ah0.v.y(((zd2.v0) buContext.a(zd2.v0.class)).G1, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableCommentFakeInsert] isDisable = " + zY, null);
        return zY;
    }

    public final void K2(String scene, hr1 msgInfo) {
        String strC;
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[" + scene + "-preLoadTingBubbleImgAndColor], needPreLoad = " + msgInfo.getBoolean(4), null);
        if (msgInfo.getBoolean(4)) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Na("DEFAULT_TING_COLOR_BG_KEY", null, com.tencent.mm.sdk.platformtools.x.G0(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.ting_image_empty_lightmode, 0)), null);
            m20 m20VarS0 = S0(msgInfo);
            d05.u uVar = d05.u.f207372a;
            if (m20VarS0 != null && (strC = m20VarS0.c()) != null) {
                if (!(strC.length() > 0)) {
                    strC = null;
                }
                if (strC != null) {
                    gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(strC, f40.f119622f));
                    v2 v2Var = new v2(strC);
                    cVarA.getClass();
                    cVarA.f247285d = v2Var;
                    cVarA.f();
                }
            }
            String string = msgInfo.getString(1);
            if (string != null) {
                String str = string.length() > 0 ? string : null;
                if (str != null) {
                    new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str, f40.f119622f)).f();
                }
            }
        }
    }

    public final void L(int i16, Context context, tb2.e buContext) {
        tr1 tr1Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        if (ah0.v.y(i16, 1)) {
            u7.f(context, context.getResources().getString(R.string.dot), g1.f304043a);
            StringBuilder sb6 = new StringBuilder("doPostComment attended lottery success,lotteryId:");
            xd2.x xVar = ((qe2.z2) buContext.a(qe2.z2.class)).f336339m;
            sb6.append((xVar == null || (tr1Var = xVar.f422778d) == null) ? null : tr1Var.getString(0));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", sb6.toString(), null);
            if (!A1()) {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Md((yc2.p0) mVarC, yc2.c4.f433784i, "", null, 0, null, 28, null);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_popup_joined_toast", null, l5.f228148u1.a(), 25561);
            }
        }
        if (ah0.v.y(i16, 8)) {
            u7.f(context, context.getResources().getString(R.string.nmj), h1.f304052a);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "doPostComment MMFinderLiveStatusFlag_AttendedLiveGiftActivity success", null);
        }
        if (ah0.v.y(i16, 2)) {
            u7.f(context, context.getResources().getString(R.string.dot), i1.f304062a);
            zd2.r4 r4Var = (zd2.r4) buContext.a(zd2.r4.class);
            com.tencent.mm.sdk.platformtools.m2.j(r4Var.f444051f, "participateCurrentLottery", null);
            ws1 ws1Var = (ws1) ((kotlinx.coroutines.flow.g3) r4Var.f444054i).getValue();
            r4Var.F3(ws1Var != null ? ws1Var.f413671d : null, null);
        }
        if (ah0.v.y(i16, 4)) {
            u7.makeText(context, context.getResources().getString(R.string.dzd), 0).show();
        }
    }

    public final com.tencent.mm.sdk.platformtools.r4 L0() {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("_finder_live_mmkv" + rg0.j1.b().h());
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final boolean L1(tb2.e buContext, me meVar) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = true;
        if (!((zd2.v0) buContext.a(zd2.v0.class)).W4()) {
            zY = true ^ ah0.v.y((int) rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L), 32768);
        } else if (meVar != null) {
            zY = meVar.f431260t;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableEmojiComment] result = " + zY, null);
        return zY;
    }

    public final void L2(MMActivity activity, tb2.e liveData, sf1 sf1Var, di5.a aVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        if (!(activity instanceof FinderGameLivePostUI) && !X1(liveData)) {
            if (!(di0.b.T1 != null)) {
                if (!(th0.q.Q1 != null)) {
                    return;
                }
            }
        }
        LinkedList list = sf1Var != null ? sf1Var.getList(1) : null;
        if ((list == null || list.isEmpty()) || !((zd2.v0) liveData.a(zd2.v0.class)).N3().f334754e.isEmpty()) {
            return;
        }
        qb2.p pVarN3 = ((zd2.v0) liveData.a(zd2.v0.class)).N3();
        LinkedList list2 = sf1Var != null ? sf1Var.getList(1) : null;
        int i16 = ((zd2.v0) liveData.a(zd2.v0.class)).X1;
        pVarN3.getClass();
        StringBuilder sb6 = new StringBuilder("initSongId liveStatus:");
        sb6.append(i16);
        sb6.append(", size:");
        sb6.append(list2 != null ? Integer.valueOf(list2.size()) : null);
        sb6.append(", curPlayPos:");
        sb6.append(pVarN3.f334753d);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", sb6.toString(), null);
        if (list2 != null) {
            pVarN3.f334754e = list2;
        }
        LinkedList linkedListG = ((zd2.v0) liveData.a(zd2.v0.class)).N3().g(false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "prepareAnchorMusicInfo updateMusicList:" + linkedListG, null);
        new rb2.e0(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) liveData.a(zd2.x0.class)).f444314n, np2.c.e(activity), ((zd2.x0) liveData.a(zd2.x0.class)).f444313m, 1, linkedListG, new w2(liveData, aVar)).j().m(activity);
    }

    public final boolean M(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        nl nlVar = nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) nl.f420495l4).getValue()).p()).booleanValue()) {
            return true;
        }
        ((Number) ((o32.g) ((oh5.n) nl.f420555t0).getValue()).p()).intValue();
        return ((zd2.x0) buContext.a(zd2.x0.class)).M3() ? ((zd2.g2) buContext.a(zd2.g2.class)).f443793o : ((zd2.v0) buContext.a(zd2.v0.class)).f444227u1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final String M0(Context context, LinkedList rewardList) {
        ny1 ny1Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rewardList, "rewardList");
        Iterator it = rewardList.iterator();
        if (it.hasNext()) {
            ?? next = it.next();
            if (it.hasNext()) {
                k4 k4Var = f304092a;
                long jC1 = k4Var.c1((ny1) next);
                do {
                    Object next2 = it.next();
                    long jC12 = k4Var.c1((ny1) next2);
                    next = next;
                    if (jC1 < jC12) {
                        next = next2;
                        jC1 = jC12;
                    }
                } while (it.hasNext());
            }
            ny1Var = next;
        } else {
            ny1Var = null;
        }
        ny1 ny1Var2 = ny1Var;
        return ny1Var2 != null ? b1(ny1Var2, context) : "";
    }

    public final boolean M1(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = ah0.v.y(((zd2.v0) buContext.a(zd2.v0.class)).G1, 8388608);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableLinkMic] isDisable = " + zY, null);
        return zY;
    }

    public final void M2(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j(tag.concat("(Debug)"), msg, null);
        }
    }

    public final boolean N() {
        boolean zO;
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null && x0Var.M3()) {
            zd2.g2 g2Var = (zd2.g2) ncVar.i(zd2.g2.class);
            zO = g2Var != null ? g2Var.f443795q : false;
        } else {
            zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_HAS_SING_SONG_ABILITY_SETTING_BOOLEAN_SYNC, false);
        }
        return zO || ((Number) nl.f420402a.j().p()).intValue() == 1;
    }

    public final oh5.o N0() {
        Date date = new Date(P0());
        Calendar calendar = Calendar.getInstance();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < 90; i16++) {
            calendar.setTime(date);
            calendar.set(5, calendar.get(5) + i16);
            arrayList.add(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e0g, Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("getNoticePicker", (String) it.next(), null);
        }
        if (date.getHours() >= 23 && date.getMinutes() >= 55) {
            arrayList.remove(0);
        }
        ArrayList arrayListX0 = x0(this, arrayList.size(), R.string.e0q, false, null, 12, null);
        return new oh5.o(arrayList, arrayListX0, O0(this, arrayList.size() * arrayListX0.size(), null, 2, null));
    }

    public final boolean N1(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = ah0.v.y(((zd2.v0) buContext.a(zd2.v0.class)).G1, 1048576);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableMicIntercom] isDisable = " + zY, null);
        return zY;
    }

    public final void N2(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.o(tag, msg, new Object[0]);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(tag, msg, null);
        }
    }

    public final boolean O1(boolean z16) {
        int iR = !z16 ? rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GLOBAL_FLAG_INT_SYNC, 0) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_GLOBAL_FLAG_INT_SYNC, 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisablePrivateLive] isGameLive = " + z16 + ", globalFlag = " + iR, null);
        return ah0.v.y(iR, 2);
    }

    public final String O2(String prefix, LinkedList visitorRoleList, int i16, long j16) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(visitorRoleList, "visitorRoleList");
        StringBuilder sb6 = new StringBuilder("[printVisitorRoleInfo]" + prefix + ":curVisitorRoleType:" + i16 + ";visitorRoleModifyTime:" + j16 + ';');
        synchronized (visitorRoleList) {
            int i17 = 0;
            for (Object obj : visitorRoleList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                Object obj2 = (k91) obj;
                StringBuilder sb7 = new StringBuilder();
                sb7.append('[');
                sb7.append(i17);
                sb7.append(':');
                if (obj2 == null) {
                    obj2 = "";
                }
                sb7.append(ah0.b0.g(obj2));
                sb7.append(']');
                sb6.append(sb7.toString());
                i17 = i18;
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void P(JSONObject json, fd msg) throws JSONException {
        kotlin.jvm.internal.o.g(json, "json");
        kotlin.jvm.internal.o.g(msg, "msg");
        json.put("source_type", 1);
        qb2.y4 y4Var = msg instanceof qb2.y4 ? (qb2.y4) msg : null;
        if (y4Var != null) {
            Object objB = y4Var.B();
            ac1 ac1Var = objB instanceof ac1 ? (ac1) objB : null;
            if (ac1Var != null) {
                n6 n6Var = (n6) bv4.n0.c(n6.class);
                String string = ac1Var.getString(0);
                if (string == null) {
                    string = "";
                }
                EmojiInfo emojiInfo = (EmojiInfo) ((com.tencent.mm.feature.emoji.l2) n6Var).fa(string, ac1Var.getByteString(1));
                String str = emojiInfo.field_groupId;
                if (str == null) {
                    str = "";
                }
                json.put("emoji_pid", str);
                String md52 = emojiInfo.getMd5();
                if (md52 == null) {
                    md52 = "";
                }
                json.put("emoji_md5", md52);
                String str2 = emojiInfo.field_designerID;
                if (str2 == null) {
                    str2 = "";
                }
                json.put("emoji_designer_id", str2);
                String str3 = emojiInfo.field_activityid;
                json.put("emoji_activity_id", str3 != null ? str3 : "");
            }
        }
    }

    public final long P0() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.F1).getValue()).p()).intValue() == 1 ? System.currentTimeMillis() : kc.c();
    }

    public final boolean P1(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = ah0.v.y(((zd2.v0) buContext.a(zd2.v0.class)).G1, 4194304);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableSendGift] isDisable = " + zY, null);
        return zY;
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x06ec A[PHI: r14
  0x06ec: PHI (r14v5 int) = (r14v4 int), (r14v6 int) binds: [B:233:0x06ea, B:229:0x06e1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P2(android.view.View r28, z52.h r29) {
        /*
            Method dump skipped, instructions count: 1961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.P2(android.view.View, z52.h):void");
    }

    public final boolean Q(ImageView imageView, String path, int i16, int i17) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(path);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "fillLocalImageToView", "(Landroid/widget/ImageView;Ljava/lang/String;II)Z", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "fillLocalImageToView", "(Landroid/widget/ImageView;Ljava/lang/String;II)Z", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        options.inSampleSize = com.tencent.mm.sdk.platformtools.x.e(options.outWidth, options.outHeight, i16, i17);
        options.inJustDecodeBounds = false;
        options.inMutable = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(path, options);
        imageView.setImageBitmap(bitmapD);
        return bitmapD != null;
    }

    public final void Q0(ArrayList result, int i16) {
        kotlin.jvm.internal.o.g(result, "result");
        for (int i17 = 0; i17 < 24; i17++) {
            result.add(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(i16, j4.f304079a.z(i17)));
        }
    }

    public final boolean Q1(tb2.e eVar) {
        return !ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 268435456);
    }

    public final boolean Q2(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        ViewParent parent = child.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(child);
        }
        return viewGroup != null;
    }

    public final void R(Context context, tb2.e data, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        S(context, data, ((zd2.d) data.a(zd2.d.class)).f443677g, true, 1, lVar);
    }

    public final boolean R0() {
        boolean z16 = (nt0.w1.j() & 1073741824) == 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getPlayDesktopSwitch " + z16, null);
        return z16;
    }

    public final void R2(tb2.e buContext, int i16) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        if (((zd2.v0) buContext.a(zd2.v0.class)).P4()) {
            lf0.g gVar = new lf0.g();
            gVar.o("event_type", i16);
            gVar.o("windows_type", ((zd2.v0) buContext.a(zd2.v0.class)).E4() ? 2 : 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            qa.wf(qaVar, 55L, wk5.i0.r(string, ",", ";", false), null, 4, null);
            com.tencent.mm.sdk.platformtools.m2.j("reportMiniWindowOnLiveBefore", "report = " + gVar, null);
        }
    }

    public final void S(Context context, tb2.e data, String username, boolean z16, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(username, "username");
        if (!(username.length() > 0)) {
            username = null;
        }
        String str = username;
        if (str != null) {
            qo4.a aVar = new qo4.a();
            aVar.f338454b = 215;
            aVar.f338458f = i16;
            aVar.f338459g = false;
            aVar.f338455c = String.valueOf(((zd2.x0) data.a(zd2.x0.class)).f444317q.getLong(0));
            aVar.f338460h = z16;
            qo4.m1 m1Var = (qo4.m1) bv4.n0.c(qo4.m1.class);
            l1 l1Var = new l1(lVar, str);
            ((xp4.p) m1Var).getClass();
            new xp4.o(context, str, 215, l1Var, aVar, true).f();
        }
    }

    public final m20 S0(hr1 hr1Var) {
        kotlin.jvm.internal.o.g(hr1Var, "<this>");
        try {
            com.tencent.mm.protobuf.g byteString = hr1Var.getByteString(0);
            if (byteString != null) {
                return new m20().parseFrom(byteString.g());
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[FinderLiveListenPromoteInfo.getPlayInfo], e = " + e16.getMessage(), null);
            return null;
        }
    }

    public final boolean S1(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true).u2();
    }

    public final void S2(int i16) {
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.C1, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final String T(long j16, int i16) throws Resources.NotFoundException {
        try {
            if (com.tencent.mm.sdk.platformtools.k2.j()) {
                float f16 = j16;
                if (f16 < 10000.0f) {
                    return String.valueOf(j16);
                }
                if (f16 >= 10000.0f && f16 < 1.0E8f) {
                    float fFloatValue = new BigDecimal(j16 / 10000.0f).setScale(1, i16).floatValue();
                    if (fFloatValue % ((float) 1) == 0.0f) {
                        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.es6);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue)}, 1));
                        kotlin.jvm.internal.o.f(str, "format(...)");
                        return str;
                    }
                    String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.es0);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    return str2;
                }
                float fFloatValue2 = new BigDecimal(j16 / 1.0E8f).setScale(2, i16).floatValue();
                if (fFloatValue2 % ((float) 1) == 0.0f) {
                    String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.es9);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue2)}, 1));
                    kotlin.jvm.internal.o.f(str3, "format(...)");
                    return str3;
                }
                if ((100 * fFloatValue2) % 10 > 0.0f) {
                    String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.esd);
                    kotlin.jvm.internal.o.f(string4, "getString(...)");
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue2)}, 1));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    return str4;
                }
                String string5 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.esc);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                String str5 = String.format(string5, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue2)}, 1));
                kotlin.jvm.internal.o.f(str5, "format(...)");
                return str5;
            }
            float f17 = j16;
            if (f17 < 1000.0f) {
                return String.valueOf(j16);
            }
            if (f17 >= 1000.0f && f17 < 1000000.0f) {
                float fFloatValue3 = new BigDecimal(j16 / 1000.0f).setScale(1, i16).floatValue();
                if (fFloatValue3 % ((float) 1) == 0.0f) {
                    String string6 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.es7);
                    kotlin.jvm.internal.o.f(string6, "getString(...)");
                    String str6 = String.format(string6, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue3)}, 1));
                    kotlin.jvm.internal.o.f(str6, "format(...)");
                    return str6;
                }
                String string7 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.es3);
                kotlin.jvm.internal.o.f(string7, "getString(...)");
                String str7 = String.format(string7, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue3)}, 1));
                kotlin.jvm.internal.o.f(str7, "format(...)");
                return str7;
            }
            if (f17 < 1000000.0f || f17 >= 1.0E9f) {
                float fFloatValue4 = new BigDecimal(j16 / 1.0E9f).setScale(1, i16).floatValue();
                if (fFloatValue4 % ((float) 1) == 0.0f) {
                    String string8 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.esh);
                    kotlin.jvm.internal.o.f(string8, "getString(...)");
                    String str8 = String.format(string8, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue4)}, 1));
                    kotlin.jvm.internal.o.f(str8, "format(...)");
                    return str8;
                }
                String string9 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.esg);
                kotlin.jvm.internal.o.f(string9, "getString(...)");
                String str9 = String.format(string9, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue4)}, 1));
                kotlin.jvm.internal.o.f(str9, "format(...)");
                return str9;
            }
            float fFloatValue5 = new BigDecimal(j16 / 1000000.0f).setScale(1, i16).floatValue();
            if (fFloatValue5 % ((float) 1) == 0.0f) {
                String string10 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.es_);
                kotlin.jvm.internal.o.f(string10, "getString(...)");
                String str10 = String.format(string10, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue5)}, 1));
                kotlin.jvm.internal.o.f(str10, "format(...)");
                return str10;
            }
            String string11 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.esa);
            kotlin.jvm.internal.o.f(string11, "getString(...)");
            String str11 = String.format(string11, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue5)}, 1));
            kotlin.jvm.internal.o.f(str11, "format(...)");
            return str11;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[formatNumber] errMsg:" + e16.getMessage(), null);
            return "";
        }
    }

    public final j11.w0 T0(la0 page, int i16) {
        kotlin.jvm.internal.o.g(page, "page");
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = page.getString(0);
        w0Var.f275960f = page.getString(1);
        ge geVar = new ge();
        geVar.f334401f = 1;
        geVar.f334410r = i16;
        w0Var.f275965i = geVar;
        w0Var.f275967k = A1() ? 1176 : 1177;
        w0Var.G = new HalfScreenConfig(true, 10, null, false, null, false, null, null, false, false, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -4, 2047, null);
        w0Var.f275950a = page.getString(4);
        w0Var.f275954c = j4.f304079a.x();
        return w0Var;
    }

    public final boolean T1(hu1 hu1Var) {
        return (hu1Var != null ? hu1Var.getInteger(0) : 0) == 3;
    }

    public final void T2(LinkedList linkedList) {
        try {
            l91 l91Var = new l91();
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            l91Var.set(0, linkedList);
            byte[] byteArray = l91Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ALIAS_LIST1_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "saveAliasInfoList cacheListStr:" + ah0.b0.g(l91Var), null);
        } catch (Exception e16) {
            j42.c.a(e16, "saveAliasInfoList:" + e16.getMessage());
        }
    }

    public final a02 U(Context context, long j16, String tag) {
        String str;
        a04 a04VarF;
        Integer num;
        kotlin.jvm.internal.o.g(tag, "tag");
        a02 a02Var = new a02();
        if (context != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            a02Var.set(0, ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).f126838r);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            a02Var.set(1, strYa);
            a02Var.set(2, Long.valueOf(((yc2.p0) bv4.n0.c(yc2.p0.class)).ma(j16)));
            String str2 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434238z1;
            a02Var.set(4, str2 != null ? wk5.i0.r(str2, ",", ";", false) : "");
            a02Var.set(3, Long.valueOf(System.currentTimeMillis()));
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String str3 = ((jz) ((k9) zVar2.a((AppCompatActivity) context).c(k9.class))).f126840s;
            tb2.e eVar = tb2.e.f363001m;
            a02Var.set(13, Integer.valueOf((eVar == null || (num = ((zd2.x0) eVar.a(zd2.x0.class)).f444312i) == null) ? 0 : num.intValue()));
            boolean z16 = str3 == null || str3.length() == 0;
            k4 k4Var = f304092a;
            a02Var.set(5, z16 ? k4Var.z0(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "exposeType") : k4Var.z0(str3, "exposeType"));
            a02Var.set(10, Integer.valueOf(str3 == null || str3.length() == 0 ? d8.a(k4Var.z0(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "main_page_position")) : d8.a(k4Var.z0(str3, "main_page_position"))));
            String str4 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434209i;
            yc2.m1 m1Var = yc2.m1.f434097d;
            if (kotlin.jvm.internal.o.b(str4, "temp_6") && kotlin.jvm.internal.o.b(((mz.o) ((nz.s) bv4.n0.c(nz.s.class))).aa(), "111")) {
                yc2.m1 m1Var2 = yc2.m1.f434097d;
                str = "temp_7";
            } else {
                ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                str = ex1.a.f224471n;
                if (str == null) {
                    str = "";
                }
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            a02Var.set(8, Long.valueOf(h4Var.e(str, h4Var.I.f434696d)));
            a02Var.set(7, k4Var.z0(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "enter_immerse_type"));
            a02Var.set(19, str);
            tb2.e eVar2 = tb2.e.f363001m;
            a02Var.set(9, Long.valueOf(eVar2 != null ? ((zd2.x0) eVar2.a(zd2.x0.class)).f444311h : 0L));
            com.tencent.mm.sdk.platformtools.m2.j(tag, "FinderLiveCommentScene get " + a02Var.getString(19) + " when genLiveReportObj1 ad_flag: " + a02Var.getInteger(13) + " main_page_position: " + a02Var.getInteger(10), null);
            try {
                a02Var.set(6, Long.valueOf(wk5.n0.I(str, "temp_", 0, false, 6, null) == -1 ? 0L : Long.parseLong(wk5.i0.r(str, "temp_", "", false))));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(tag, "genLiveReportObj err:" + e16.getMessage(), null);
            }
            d05.z zVar3 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((e6) zVar3.a((AppCompatActivity) context).a(e6.class)).E3(a02Var);
            nc ncVar = nc.f334681a;
            xd2.n nVar = nc.D;
            if (nVar != null && (a04VarF = nVar.f()) != null) {
                a02Var.set(15, Integer.valueOf(a04VarF.getInteger(10)));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(tag, "enter_icon_type :" + a02Var.getLong(8) + " chnl_enter_immerse_type: " + a02Var.getString(7) + " chnl_expose_type: " + a02Var.getString(5), null);
        return a02Var;
    }

    public final int U0(tb2.e liveData, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        int i16 = 0;
        boolean z18 = oj.Q() && oj.s0() && (oj.P(com.tencent.mm.sdk.platformtools.a3.f181960a) || oj.O(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver()) || oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a).x > oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a).y);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getRenderMode isFolderOpen: " + z18 + " realX: " + oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a).x, null);
        int iC3 = ((zd2.v0) liveData.a(zd2.v0.class)).C3();
        if (iC3 == 0) {
            i16 = 5;
            if (!z17 && !((zd2.v0) liveData.a(zd2.v0.class)).O4 && (((zd2.v0) liveData.a(zd2.v0.class)).O4() || (!((zd2.v0) liveData.a(zd2.v0.class)).N4() && !z16))) {
                i16 = 2;
            }
        } else if (iC3 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "unknown audienceMode:" + ((zd2.v0) liveData.a(zd2.v0.class)).C3(), null);
        } else if (z18 || z17 || ((zd2.v0) liveData.a(zd2.v0.class)).O4 || (!((zd2.v0) liveData.a(zd2.v0.class)).O4() && (((zd2.v0) liveData.a(zd2.v0.class)).N4() || z16))) {
            i16 = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getRenderMode audienceMode:" + ((zd2.v0) liveData.a(zd2.v0.class)).C3() + ", renderMode:" + i16, null);
        return i16;
    }

    public final boolean U1(tb2.e eVar) {
        return ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 128);
    }

    public final void U2(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "savePlayDesktopSwitch " + z16, null);
        boolean z17 = z16 ^ true;
        long j16 = nt0.w1.j();
        long j17 = z17 ? j16 | 1073741824 : (-1073741825) & j16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "setExtStatus2FlagFromUserInfo flag:" + ah0.v.t(1073741824L) + ", " + ah0.v.t(j16) + ", " + ah0.v.t(j17), null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j17);
        int i16 = z16 ? 2 : 1;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 93;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
    }

    public final Map V(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("finder_username", ((zd2.v0) liveData.a(zd2.v0.class)).f444185n);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[1] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[2] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[3] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        lVarArr[4] = new oh5.l("live_id", Long.valueOf(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0)));
        return ph5.c1.j(lVarArr);
    }

    public final boolean V1(tb2.e buContext) {
        String string;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        j5 j5Var = ((c6) buContext.a(c6.class)).f443668w;
        Boolean boolValueOf = null;
        qd2.f0 f0Var = j5Var instanceof qd2.f0 ? (qd2.f0) j5Var : null;
        if (f0Var == null) {
            return false;
        }
        LinkedList list = f0Var.f335580v.getList(0);
        kotlin.jvm.internal.o.f(list, "getInfos(...)");
        z15 z15Var = (z15) ph5.n0.X(list);
        if (z15Var != null && (string = z15Var.getString(2)) != null) {
            tx1 tx1VarA = ld2.f0.f297609a.a(string);
            StringBuilder sb6 = new StringBuilder("[isGotRedPacket], full:");
            sb6.append(tx1VarA != null ? Integer.valueOf(tx1VarA.getInteger(1)) : null);
            sb6.append(", status:");
            sb6.append(tx1VarA != null ? Boolean.valueOf(tx1VarA.getBoolean(0)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
            boolValueOf = Boolean.valueOf((tx1VarA != null && tx1VarA.getInteger(1) == 0) && tx1VarA.getBoolean(0));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void V2(LinkedList linkedList, int i16, long j16) {
        T2(linkedList);
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        fVar.set(5, Long.valueOf(j16));
        fVar.set(4, Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[saveVisitorRoleInfo] current_alias_role_type:" + fVar.getInteger(4) + ", next_alias_mod_available_time:" + fVar.getLong(5), null);
        bVar.B0(fVar, q12.j.f332233o);
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", O2("saveVisitorRoleInfo USERINFO_FINDER_LIVE_VISITOR_ROLE_INT_SYNC", linkedList, i16, j16), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object W(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            th5.n r0 = new th5.n
            kotlin.coroutines.Continuation r9 = uh5.f.b(r9)
            r0.<init>(r9)
            oh5.f0 r9 = oh5.f0.f319900a
            java.lang.String r1 = "getSecSdkImageInfoBuffers(...)"
            xc3.r r2 = xc3.r.INSTANCE
            r3 = 1
            r4 = 0
            r5 = 0
            if (r8 == 0) goto L4b
            int r6 = r8.length()
            if (r6 <= 0) goto L1c
            r6 = r3
            goto L1d
        L1c:
            r6 = r4
        L1d:
            if (r6 == 0) goto L27
            boolean r6 = com.tencent.mm.vfs.w6.k(r8)
            if (r6 == 0) goto L27
            r6 = r3
            goto L28
        L27:
            r6 = r4
        L28:
            if (r6 == 0) goto L2c
            r6 = r8
            goto L2d
        L2c:
            r6 = r5
        L2d:
            if (r6 == 0) goto L4b
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r8)
            java.util.ArrayList r6 = r2.Pb(r6)
            kotlin.jvm.internal.o.f(r6, r1)
            java.lang.Object r6 = ph5.n0.X(r6)
            java.lang.Object r6 = kotlin.Result.m311constructorimpl(r6)
            r0.resumeWith(r6)
            r6 = r9
            goto L4c
        L4b:
            r6 = r5
        L4c:
            if (r6 != 0) goto Lae
            if (r8 == 0) goto La4
            int r6 = r8.length()
            if (r6 <= 0) goto L57
            goto L58
        L57:
            r3 = r4
        L58:
            if (r3 == 0) goto L5c
            r3 = r8
            goto L5d
        L5c:
            r3 = r5
        L5d:
            if (r3 == 0) goto La4
            oe2.w r3 = new oe2.w
            r6 = 2
            r3.<init>(r8, r5, r6, r5)
            java.lang.String r3 = r3.getPath()
            boolean r6 = com.tencent.mm.vfs.w6.k(r3)
            if (r6 == 0) goto L8a
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r8.add(r3)
            java.util.ArrayList r8 = r2.Pb(r8)
            kotlin.jvm.internal.o.f(r8, r1)
            java.lang.Object r8 = ph5.n0.X(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
            r0.resumeWith(r8)
            goto La5
        L8a:
            vu0.a r1 = vu0.a.b()
            wu0.f r2 = new wu0.f
            r2.<init>()
            r2.f417285f = r3
            r2.f417281b = r4
            wu0.g r2 = r2.a()
            md2.m1 r4 = new md2.m1
            r4.<init>(r0, r8, r3)
            r1.d(r8, r2, r4)
            goto La5
        La4:
            r9 = r5
        La5:
            if (r9 != 0) goto Lae
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r5)
            r0.resumeWith(r8)
        Lae:
            java.lang.Object r8 = r0.a()
            uh5.a r9 = uh5.a.f373049d
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.W(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final oh5.l W0(int i16, jp1 liveInfo, int i17) {
        vz1 vz1Var;
        oh5.l lVar;
        kotlin.jvm.internal.o.g(liveInfo, "liveInfo");
        Boolean bool = Boolean.FALSE;
        oh5.l lVar2 = new oh5.l(bool, null);
        uz1 uz1Var = (uz1) liveInfo.getCustom(44);
        if (uz1Var != null && (vz1Var = (vz1) uz1Var.getCustom(5)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getReplayTransitionInfo source:" + i16 + ",customerChooseVideoLevel:" + i17 + ",supportHevc:" + f304092a.j0() + ",liveInfo:" + liveInfo.hashCode() + ',' + qd2.a.f335566a.m((uz1) liveInfo.getCustom(44)) + '!', null);
            if (vz1Var.getInteger(2) == 1) {
                Y0(vz1Var, vz1Var.getInteger(1));
            } else {
                if (i17 >= 0) {
                    ps psVarY0 = Y0(vz1Var, i17);
                    if (psVarY0 == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveUtil", "getReplayTransitionInfo find info to match customer video level,but result is null!", null);
                        ps psVarY02 = Y0(vz1Var, vz1Var.getInteger(1));
                        if (psVarY02 != null) {
                            lVar = new oh5.l(Boolean.TRUE, psVarY02);
                        } else {
                            ps psVarX0 = X0(vz1Var);
                            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveUtil", "getReplayTransitionInfo find back info!", null);
                            lVar = new oh5.l(bool, psVarX0);
                        }
                    } else {
                        lVar = new oh5.l(Boolean.TRUE, psVarY0);
                    }
                } else {
                    ps psVarY03 = Y0(vz1Var, vz1Var.getInteger(1));
                    if (psVarY03 != null) {
                        lVar = new oh5.l(Boolean.TRUE, psVarY03);
                    } else {
                        ps psVarX02 = X0(vz1Var);
                        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveUtil", "getReplayTransitionInfo find back info!", null);
                        lVar = new oh5.l(bool, psVarX02);
                    }
                }
                lVar2 = lVar;
            }
        }
        StringBuilder sb6 = new StringBuilder("getReplayTransitionInfo source:");
        sb6.append(i16);
        sb6.append(" result:");
        sb6.append(((Boolean) lVar2.f319907d).booleanValue());
        sb6.append(',');
        ps psVar = (ps) lVar2.f319908e;
        sb6.append(psVar != null ? psVar.f407593e : null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        return lVar2;
    }

    public final boolean W1(tb2.e eVar) {
        return !ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 2097152);
    }

    public final void W2(AppCompatActivity appCompatActivity, int i16, int i17) {
        Window window;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "activity:" + appCompatActivity + " set flag:" + i16 + " mask:" + i17, null);
        if (appCompatActivity == null || (window = appCompatActivity.getWindow()) == null) {
            return;
        }
        window.setFlags(i16, i17);
    }

    public final j11.w0 X(ao1 ao1Var) {
        String string;
        String string2;
        j11.w0 w0Var = new j11.w0();
        if (ao1Var != null) {
            gu2 gu2Var = (gu2) ao1Var.getCustom(2);
            String str = "";
            boolean z16 = false;
            if (gu2Var == null || (string = gu2Var.getString(0)) == null) {
                string = "";
            }
            w0Var.f275952b = string;
            gu2 gu2Var2 = (gu2) ao1Var.getCustom(2);
            if (gu2Var2 != null && (string2 = gu2Var2.getString(1)) != null) {
                str = string2;
            }
            w0Var.f275960f = str;
            ge geVar = new ge();
            geVar.f334401f = 1;
            geVar.f334410r = 1;
            w0Var.f275965i = geVar;
            w0Var.f275967k = f304092a.A1() ? 1176 : 1177;
            w0Var.G = new HalfScreenConfig(true, 10, null, false, null, false, null, null, false, false, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -4, 2047, null);
            gu2 gu2Var3 = (gu2) ao1Var.getCustom(2);
            w0Var.f275950a = gu2Var3 != null ? gu2Var3.getString(2) : null;
            j4 j4Var = j4.f304079a;
            if (j4Var.E() && !x8.K0(w0Var.f275950a)) {
                String str2 = w0Var.f275950a;
                if (str2 != null && !wk5.i0.l(str2, "@app", false)) {
                    z16 = true;
                }
                if (z16) {
                    w0Var.f275950a += "@app";
                }
            }
            w0Var.f275954c = j4Var.x();
        }
        return w0Var;
    }

    public final boolean X1(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        nc ncVar = nc.f334681a;
        return !(nc.f334687d instanceof FinderLiveVisitorPluginLayout) && ((zd2.v0) liveData.a(zd2.v0.class)).s4() == 2;
    }

    public final void X2(TextView btn, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(btn, "btn");
        if (z16) {
            if (oj.C() || z17) {
                btn.setTextColor(btn.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
                return;
            } else {
                btn.setTextColor(btn.getContext().getResources().getColor(R.color.an));
                return;
            }
        }
        if (oj.C() || z17) {
            btn.setTextColor(btn.getContext().getResources().getColor(R.color.BW_100_Alpha_0_2));
        } else {
            btn.setTextColor(btn.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
    }

    public final String Y(fd commentData) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(commentData, "commentData");
        if (!(commentData instanceof b7) || commentData.getType() != 20002) {
            return "";
        }
        th1 th1Var = (th1) ((b7) commentData).f334193a.getCustom(0);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    public final boolean Y1(hu1 hu1Var) {
        return (hu1Var != null ? hu1Var.getInteger(0) : 0) == 4;
    }

    public final void Y2(EditText editText, TextView textView, int i16, int i17, boolean z16, com.tencent.mm.ui.tools.o3 chineseMode, di5.a aVar) {
        kotlin.jvm.internal.o.g(chineseMode, "chineseMode");
        InputFilter[] inputFilterArr = {new c3(editText), new d3(i16, chineseMode)};
        if (!z16) {
            inputFilterArr[0] = new b3(Pattern.compile("[^a-zA-Z0-9\u4e00-\u9fa5_]"));
        }
        if (editText != null) {
            editText.setFilters(inputFilterArr);
        }
        e3 e3Var = new e3(textView, i17, aVar);
        if (editText != null) {
            editText.addTextChangedListener(e3Var);
        }
    }

    public final void Z(String avatarUrl, di5.l callback) {
        kotlin.jvm.internal.o.g(avatarUrl, "avatarUrl");
        kotlin.jvm.internal.o.g(callback, "callback");
        qa0.z zVar = (qa0.z) ((HashMap) f304099h).get(avatarUrl);
        if (zVar != null) {
            callback.invoke(Integer.valueOf(zVar.f334044c));
        } else {
            u2(this, avatarUrl, new n1(callback), null, 4, null);
        }
    }

    public final int Z0(ViewGroup parentView, int[] exceptId) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        kotlin.jvm.internal.o.g(exceptId, "exceptId");
        int width = (parentView.getWidth() - parentView.getPaddingLeft()) - parentView.getPaddingRight();
        int childCount = parentView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parentView.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            if (!ph5.z.D(exceptId, childAt.getId()) && childAt.getVisibility() == 0) {
                int width2 = childAt.getWidth();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i17 = width2 + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0);
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                width -= i17 + (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0);
            }
        }
        return width;
    }

    public final boolean Z1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final void a(String str, tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        if (K1(buContext) || str == null) {
            return;
        }
        ((zd2.v0) buContext.a(zd2.v0.class)).f444218s4.add(str);
    }

    public final void a0(String avatarUrl, di5.l callback) {
        kotlin.jvm.internal.o.g(avatarUrl, "avatarUrl");
        kotlin.jvm.internal.o.g(callback, "callback");
        qa0.z zVar = (qa0.z) ((HashMap) f304099h).get(avatarUrl);
        if (zVar != null) {
            callback.invoke(Integer.valueOf(zVar.f334042a));
        } else {
            u2(this, avatarUrl, new o1(callback), null, 4, null);
        }
    }

    public final int a1(int i16) {
        int iB = j4.f304079a.B(i16);
        if (iB >= 0 && iB < 50) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.an);
        }
        if (50 <= iB && iB < 80) {
            return Color.parseColor("#FFE58F");
        }
        if (80 <= iB && iB < 90) {
            return Color.parseColor("#FFE9A1");
        }
        if (90 <= iB && iB < 100) {
            return Color.parseColor("#FFEFBA");
        }
        return 100 <= iB && iB <= Integer.MAX_VALUE ? Color.parseColor("#FFEFB9") : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.an);
    }

    public final boolean a2(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "validVideoSize videoWidth:" + i16 + ",videoHeight:" + i17, null);
        boolean z16 = i16 > 0 && i17 > 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "isLandscapeVideo validVideoSize:" + z16, null);
        return z16 && i16 >= i17;
    }

    public final void a3(TextView textView) {
        if (textView == null) {
            return;
        }
        try {
            textView.setTypeface(Typeface.createFromAsset(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets(), "fonts/SF-Pro-Display-BoldItalic.otf"));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveUtil", "setTypeface() Exception:" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final qb2.b7 b(wq4.xa1 r18, tb2.e r19) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.b(wq4.xa1, tb2.e):qb2.b7");
    }

    public final int b0(LinkedList linkedList) {
        Object next;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                boolean z16 = false;
                if (((tf1) next).getInteger(0) == 1) {
                    z16 = true;
                }
                if (z16) {
                    break;
                }
            }
            tf1 tf1Var = (tf1) next;
            if (tf1Var != null) {
                return tf1Var.getInteger(2);
            }
        }
        return -1;
    }

    public final String b1(ny1 ny1Var, Context context) {
        String string;
        kotlin.jvm.internal.o.g(ny1Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        int integer = ny1Var.getInteger(0);
        if (integer == 1) {
            Object[] objArr = new Object[1];
            objArr[0] = Long.valueOf(((oy1) ny1Var.getCustom(1)) != null ? r7.getInteger(0) : 0L);
            string = context.getString(R.string.mpz, objArr);
        } else if (integer == 2) {
            Object[] objArr2 = new Object[1];
            wq6 wq6Var = (wq6) ny1Var.getCustom(2);
            objArr2[0] = Long.valueOf(wq6Var != null ? wq6Var.getLong(0) : 0L);
            string = context.getString(R.string.mq3, objArr2);
        } else if (integer == 3) {
            Object[] objArr3 = new Object[1];
            mk3 mk3Var = (mk3) ny1Var.getCustom(3);
            objArr3[0] = Long.valueOf(mk3Var != null ? mk3Var.getLong(0) : 0L);
            string = context.getString(R.string.mpy, objArr3);
        } else if (integer != 4) {
            string = "";
        } else {
            Object[] objArr4 = new Object[1];
            sm0 sm0Var = (sm0) ny1Var.getCustom(4);
            objArr4[0] = Long.valueOf(sm0Var != null ? sm0Var.getLong(0) : 0L);
            string = context.getString(R.string.mpx, objArr4);
        }
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public final boolean b2(tb2.e eVar) {
        return !ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 512);
    }

    public final String c0(LinkedList linkedList) {
        Object next;
        String string = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                boolean z16 = false;
                if (((tf1) next).getInteger(0) == 3) {
                    z16 = true;
                }
                if (z16) {
                    break;
                }
            }
            tf1 tf1Var = (tf1) next;
            if (tf1Var != null) {
                string = tf1Var.getString(4);
            }
        }
        return string == null ? "" : string;
    }

    public final long c1(ny1 ny1Var) {
        sm0 sm0Var;
        kotlin.jvm.internal.o.g(ny1Var, "<this>");
        int integer = ny1Var.getInteger(0);
        if (integer == 1) {
            if (((oy1) ny1Var.getCustom(1)) != null) {
                return r6.getInteger(0);
            }
            return 0L;
        }
        if (integer == 2) {
            wq6 wq6Var = (wq6) ny1Var.getCustom(2);
            if (wq6Var != null) {
                return wq6Var.getLong(0);
            }
            return 0L;
        }
        if (integer != 3) {
            if (integer == 4 && (sm0Var = (sm0) ny1Var.getCustom(4)) != null) {
                return sm0Var.getLong(0);
            }
            return 0L;
        }
        mk3 mk3Var = (mk3) ny1Var.getCustom(3);
        if (mk3Var != null) {
            return mk3Var.getLong(0);
        }
        return 0L;
    }

    public final boolean c2(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        LinkedList linkedList = ((zd2.v0) buContext.a(zd2.v0.class)).f444155h;
        Object obj = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((tf1) next).getInteger(0) == 8) {
                    obj = next;
                    break;
                }
            }
            obj = (tf1) obj;
        }
        return obj != null;
    }

    public final void c3(sh0.h hVar) {
        if (!j4.f304079a.E() || hVar == null) {
            return;
        }
        x52.c2 c2Var = x52.c2.f420104a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.c2.f420129z).getValue()).p()).intValue();
        ei0.v0 v0Var = (ei0.v0) hVar;
        lf0.g gVar = new lf0.g();
        try {
            gVar.h(ProviderConstants.API_PATH, "setNetEnv");
            lf0.g gVar2 = new lf0.g();
            gVar2.o("env", iIntValue);
            gVar.h("params", gVar2);
            v0Var.R().callExperimentalAPI(gVar.toString());
        } catch (Exception unused) {
        }
    }

    public final void d(ViewGroup vg6, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(vg6, "vg");
        if (vg6.getLayoutParams() != null && (vg6.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && z16) {
            int dimensionPixelOffset = vg6.getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
            ViewGroup.LayoutParams layoutParams = vg6.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelOffset;
        }
    }

    public final Integer d0() {
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("batterymanager");
        BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
        return Integer.valueOf(batteryManager != null ? batteryManager.getIntProperty(4) : 0);
    }

    public final int d1() {
        int i16;
        View view;
        int i17 = f304101j;
        if (i17 > 0) {
            return i17;
        }
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        boolean z16 = false;
        if (liveRoomControllerStore == null) {
            return 0;
        }
        xu xuVar = (xu) liveRoomControllerStore.controller(xu.class);
        if ((xuVar == null || (view = xuVar.f432195n) == null) ? true : view.isShown()) {
            i16 = 8;
        } else {
            e72.d0 d0Var = (e72.d0) liveRoomControllerStore.controller(e72.d0.class);
            if (d0Var != null && d0Var.R3(20)) {
                z16 = true;
            }
            i16 = z16 ? 10 : 9;
        }
        return i16;
    }

    public final boolean d2(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        j4 j4Var = j4.f304079a;
        return x8.D0(str, nt0.w1.s()) || j42.k.g(str);
    }

    public final void d3() {
        int iB;
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        tb2.e eVar = nc.E;
        if (context == null || eVar == null) {
            return;
        }
        if (((zd2.v0) eVar.a(zd2.v0.class)).O2) {
            u7.m(context, context.getResources().getString(R.string.d22));
            return;
        }
        FinderJumpInfo finderJumpInfo = ((zd2.v0) eVar.a(zd2.v0.class)).M2;
        if (finderJumpInfo != null) {
            b43.x0 x0Var = b43.x0.f11923a;
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            int i16 = x0Var.a(context2).y - oj.m((Activity) context).bottom;
            MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
            int half_page_custom_height = mini_app_info != null ? mini_app_info.getHalf_page_custom_height() : 0;
            boolean zK = oj.k(context);
            if (half_page_custom_height > 0) {
                iB = is4.a.b(context, half_page_custom_height) + (zK ? i16 : 0);
            } else {
                iB = 544;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "half_page_custom_height=" + half_page_custom_height + " navHeight=" + i16 + " isNavigationBarVisibility=" + zK, null);
            ((f5) bv4.n0.c(f5.class)).getClass();
            it3 it3Var = new it3();
            jt3 jt3Var = new jt3();
            jt3Var.set(3, Integer.valueOf(iB));
            Boolean bool = Boolean.FALSE;
            jt3Var.set(0, bool);
            jt3Var.set(1, bool);
            jt3Var.set(2, Boolean.TRUE);
            it3Var.set(2, jt3Var);
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429611c = it3Var;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
    }

    public final void e(com.tencent.mm.plugin.finder.live.plugin.i plugin) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        d(plugin.f106919f, plugin.v0());
    }

    public final int e0(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        if (A1()) {
            return 1;
        }
        return ((zd2.v0) buContext.a(zd2.v0.class)).Q ? 3 : 2;
    }

    public final com.tencent.mm.ui.widget.dialog.i1 e1(Context context, BaseFinderFeed feed, int i16, al2 al2Var, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        String str = i16 == 1005 ? "2" : "5";
        if (i16 == 1005) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.q1 q1Var = yc2.q1.U1;
            oh5.l[] lVarArr = new oh5.l[2];
            jp1 liveInfo = feed.getFeedObject().getLiveInfo();
            lVarArr[0] = new oh5.l("liveId", String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null));
            lVarArr[1] = new oh5.l("feedId", String.valueOf(feed.getFeedObject().getFeedObject().getId()));
            qa.j5(qaVar, q1Var, ph5.c1.k(lVarArr), al2Var != null ? al2Var.getString(1) : null, String.valueOf(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null), null, null, false, 112, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar2 = (qa) mVarC2;
            yc2.q1 q1Var2 = yc2.q1.V1;
            oh5.l[] lVarArr2 = new oh5.l[2];
            jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
            lVarArr2[0] = new oh5.l("liveId", String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null));
            lVarArr2[1] = new oh5.l("feedId", String.valueOf(feed.getFeedObject().getFeedObject().getId()));
            qa.j5(qaVar2, q1Var2, ph5.c1.k(lVarArr2), al2Var != null ? al2Var.getString(1) : null, String.valueOf(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null), null, null, false, 112, null);
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        h0Var2.f292782d = new com.tencent.mm.pluginsdk.forward.m();
        if (h0Var.f292782d == null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 0, true);
            h0Var.f292782d = i1Var;
            i1Var.O1 = false;
            i1Var.L1 = true;
        }
        Object obj = h0Var.f292782d;
        ((com.tencent.mm.ui.widget.dialog.i1) obj).U1 = false;
        ((com.tencent.mm.ui.widget.dialog.i1) obj).o(null);
        Object obj2 = h0Var.f292782d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = (com.tencent.mm.ui.widget.dialog.i1) obj2;
        com.tencent.mm.ui.widget.dialog.i1 sheet = (com.tencent.mm.ui.widget.dialog.i1) obj2;
        kotlin.jvm.internal.o.g(sheet, "sheet");
        i1Var2.f198461i = new q1(feed, context, sheet);
        Object obj3 = h0Var.f292782d;
        ((com.tencent.mm.ui.widget.dialog.i1) obj3).f198463m = new e2(feed, context, al2Var, i16);
        ((com.tencent.mm.ui.widget.dialog.i1) obj3).f198464n = new s1(feed, h0Var, h0Var2, context);
        feed.getFeedObject().setShareScene(ph5.z.E(new Integer[]{135, 182}, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null) ? 2 : 5);
        Object obj4 = h0Var.f292782d;
        ((com.tencent.mm.ui.widget.dialog.i1) obj4).f198469q = new u1(context, feed, str, h0Var, h0Var2);
        ((com.tencent.mm.ui.widget.dialog.i1) obj4).f198475t = new x1(feed, i16, al2Var, context, h0Var, aVar);
        ((com.tencent.mm.ui.widget.dialog.i1) obj4).f198477u = new b2(h0Var2, feed, context, h0Var, str);
        ((com.tencent.mm.ui.widget.dialog.i1) obj4).f198479v = new c2(h0Var, h0Var2);
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = (com.tencent.mm.ui.widget.dialog.i1) obj4;
        if (i1Var3 != null) {
            i1Var3.p(new d2(h0Var2, h0Var));
        }
        return (com.tencent.mm.ui.widget.dialog.i1) h0Var.f292782d;
    }

    public final boolean e2(tb2.e buContext, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        if (linkedList == null) {
            linkedList = ((zd2.v0) buContext.a(zd2.v0.class)).f444155h;
        }
        Object obj = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((tf1) next).getInteger(0) == 10) {
                    obj = next;
                    break;
                }
            }
            obj = (tf1) obj;
        }
        return obj != null;
    }

    public final void e3(Context context, String msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (j4.f304079a.E()) {
            ah0.v.V(new h3(context, msg));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", msg, null);
        }
    }

    public final void f(com.tencent.mm.plugin.finder.live.plugin.i plugin, boolean z16) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        plugin.f106919f.post(new p0(plugin, z16));
    }

    public final long f0(ag2 info) {
        ew0 ew0Var;
        kotlin.jvm.internal.o.g(info, "info");
        int integer = info.getInteger(2);
        if (integer != 1) {
            if (integer == 2 && (ew0Var = (ew0) info.getCustom(1)) != null) {
                return ew0Var.getLong(0);
            }
            return 0L;
        }
        nu0 nu0Var = (nu0) info.getCustom(0);
        if (nu0Var != null) {
            return nu0Var.getLong(0);
        }
        return 0L;
    }

    public final String f1(iz3 iz3Var) {
        kotlin.jvm.internal.o.g(iz3Var, "<this>");
        int integer = iz3Var.getInteger(2);
        if (integer == 0) {
            String string = iz3Var.getString(0);
            return string == null ? "" : string;
        }
        if (integer != 1) {
            return "";
        }
        kc0 kc0Var = (kc0) iz3Var.getCustom(1);
        String string2 = kc0Var != null ? kc0Var.getString(1) : null;
        return string2 == null ? "" : string2;
    }

    public final boolean f2(rv1 noticeInfo) {
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        if (noticeInfo.getInteger(14) == 1) {
            return false;
        }
        xu4 xu4Var = (xu4) noticeInfo.getCustom(10);
        return ((xu4Var != null ? xu4Var.getBoolean(0) : false) || noticeInfo.getInteger(20) == 1) ? false : true;
    }

    public final void f3(Context context, zx2 switchInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(switchInfo, "switchInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        w2Var.f(R.layout.akq);
        TextView textView = (TextView) w2Var.f125216f.findViewById(R.id.kte);
        View viewFindViewById = w2Var.f125216f.findViewById(R.id.kbu);
        View viewFindViewById2 = w2Var.f125216f.findViewById(R.id.a3j);
        Resources resources = context.getResources();
        Object[] objArr = new Object[1];
        String string = switchInfo.getString(1);
        if (string == null) {
            string = "";
        }
        objArr[0] = string;
        textView.setText(resources.getString(R.string.dgr, objArr));
        viewFindViewById.setOnClickListener(new i3(w2Var));
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        viewFindViewById2.setOnClickListener(new j3(c0Var, w2Var, switchInfo));
        w2Var.f125225r = new k3(callback, c0Var);
        w2Var.i();
    }

    public final void g(String tag, View root, boolean z16, boolean z17, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(root, "root");
        if (z16) {
            ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(0, 0, 0, 0);
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            RoundCornerRelativeLayout roundCornerRelativeLayout = root instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) root : null;
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.c(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            return;
        }
        Context context = root.getContext();
        float f16 = nk.b(context).x;
        float f17 = nk.b(context).y;
        int iH = nk.h(context);
        float fA = lk.a(root.getContext(), 16);
        int iA = lk.a(context, 80);
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        int iIntValue = iA + (numValueOf != null ? numValueOf.intValue() : nk.c(context));
        com.tencent.mm.sdk.platformtools.m2.j(tag, "[adjustRootLayout] screenW:" + f16 + " screenH:" + f17 + " factor:1.7777778 statusBarH:" + iH, null);
        if (f17 / f16 <= 1.7777778f) {
            ViewGroup.LayoutParams layoutParams3 = root.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.setMargins(0, 0, 0, 0);
                layoutParams4.width = -1;
                layoutParams4.height = -1;
            }
            RoundCornerRelativeLayout roundCornerRelativeLayout2 = root instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) root : null;
            if (roundCornerRelativeLayout2 != null) {
                roundCornerRelativeLayout2.c(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.tencent.mm.sdk.platformtools.m2.j(tag, "adjustPreviewByScreen fill screen", null);
            return;
        }
        float f18 = f16 * 1.7777778f;
        float f19 = f17 - f18;
        if (f19 <= iH) {
            ViewGroup.LayoutParams layoutParams5 = root.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.topMargin = z17 ? (int) f19 : 0;
                layoutParams6.bottomMargin = 0;
            }
            if (z17) {
                RoundCornerRelativeLayout roundCornerRelativeLayout3 = root instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) root : null;
                if (roundCornerRelativeLayout3 != null) {
                    roundCornerRelativeLayout3.c(fA, fA, 0.0f, 0.0f);
                }
            } else {
                RoundCornerRelativeLayout roundCornerRelativeLayout4 = root instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) root : null;
                if (roundCornerRelativeLayout4 != null) {
                    roundCornerRelativeLayout4.c(fA, fA, 0.0f, 0.0f);
                }
            }
        } else {
            ViewGroup.LayoutParams layoutParams7 = root.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams8 = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.topMargin = z17 ? iH : 0;
                int i17 = ((int) f19) - iH;
                if (i17 > iIntValue) {
                    i17 = iIntValue;
                }
                layoutParams8.bottomMargin = i17;
            }
            if (z17) {
                RoundCornerRelativeLayout roundCornerRelativeLayout5 = root instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) root : null;
                if (roundCornerRelativeLayout5 != null) {
                    roundCornerRelativeLayout5.c(fA, fA, fA, fA);
                }
            } else {
                RoundCornerRelativeLayout roundCornerRelativeLayout6 = root instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) root : null;
                if (roundCornerRelativeLayout6 != null) {
                    roundCornerRelativeLayout6.c(fA, fA, fA, fA);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(tag, "adjustPreviewByScreen fit screen, targetH:" + f18 + " offsetH:" + f19 + " realBottomMargin:" + (((int) f19) - iH) + " mostBottomMargin:" + iIntValue, null);
    }

    public final TXLivePlayConfig g0(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return ld2.g2.c(ld2.g2.f297647a, source, false, null, null, 0, 0, 62, null);
    }

    public final String g1(String msg, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        String strH = com.tencent.mm.ui.tools.q3.h(msg, i16);
        if (z16 && msg.length() > strH.length()) {
            return strH.concat("...");
        }
        kotlin.jvm.internal.o.d(strH);
        return strH;
    }

    public final boolean g2(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        return ah0.v.y(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getInteger(37), 32768);
    }

    public final void g3(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        ah0.v.V(new l3(z16, context));
    }

    public final int h0() {
        k91 k91VarX4;
        if (A1()) {
            return 3;
        }
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        boolean z16 = false;
        if (v0Var != null && v0Var.Q) {
            z16 = true;
        }
        if (z16) {
            return 1;
        }
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var2 == null || (k91VarX4 = v0Var2.x4()) == null) {
            return 4;
        }
        return k91VarX4.getInteger(2);
    }

    public final String h1(Context context, m20 m20Var) {
        kotlin.jvm.internal.o.g(context, "context");
        jx jxVarA = m20Var != null ? x74.l.f421331a.a(m20Var, null) : null;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.m5p);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        String strO = x74.d.o(context2, jxVarA, false);
        String str = true ^ (strO == null || strO.length() == 0) ? strO : null;
        return str != null ? str : string;
    }

    public final boolean h2(tb2.e eVar) {
        return ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 32768);
    }

    public final cj0.d h3(String tag, fw1 svrSession, String str) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        th1 th1Var;
        FinderContact finderContact6;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(svrSession, "svrSession");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[svrSession2DbSession-" + tag + "], svrSession = " + ah0.b0.g(svrSession), null);
        cj0.d dVar = new cj0.d();
        dVar.f23982d = Long.valueOf(svrSession.getLong(1));
        dVar.f23979a = svrSession.getString(0);
        int integer = svrSession.getInteger(5);
        if (integer == 1) {
            th1 th1Var2 = (th1) svrSession.getCustom(2);
            dVar.f23981c = (th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername();
            th1 th1Var3 = (th1) svrSession.getCustom(3);
            dVar.f23980b = (th1Var3 == null || (finderContact = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact.getUsername();
            dVar.f23983e = 3;
        } else if (integer == 2) {
            th1 th1Var4 = (th1) svrSession.getCustom(3);
            dVar.f23981c = (th1Var4 == null || (finderContact4 = (FinderContact) th1Var4.getCustom(0)) == null) ? null : finderContact4.getUsername();
            th1 th1Var5 = (th1) svrSession.getCustom(2);
            dVar.f23980b = (th1Var5 == null || (finderContact3 = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact3.getUsername();
            th1 th1Var6 = (th1) svrSession.getCustom(3);
            dVar.f23983e = th1Var6 != null ? th1Var6.getInteger(7) : 4;
        } else if (integer == 3) {
            LinkedList list = svrSession.getList(4);
            dVar.f23981c = (list == null || (th1Var = (th1) ph5.n0.Y(list, svrSession.getInteger(6))) == null || (finderContact6 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact6.getUsername();
            th1 th1Var7 = (th1) svrSession.getCustom(3);
            dVar.f23980b = (th1Var7 == null || (finderContact5 = (FinderContact) th1Var7.getCustom(0)) == null) ? null : finderContact5.getUsername();
            dVar.f23983e = 1;
        }
        dVar.f23985g = str;
        Long l16 = dVar.f23982d;
        if (l16 == null || l16.longValue() != 0) {
            String str2 = dVar.f23979a;
            if (!(str2 == null || str2.length() == 0)) {
                String str3 = dVar.f23981c;
                if (!(str3 == null || str3.length() == 0)) {
                    String str4 = dVar.f23980b;
                    if (!(str4 == null || str4.length() == 0)) {
                        int i16 = dVar.f23983e;
                        if (1 <= i16 && i16 < 4) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[svrSession2DbSession-" + tag + "], dbSession = " + dVar, null);
                            return dVar;
                        }
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[svrSession2DbSession] return null, " + dVar.f23982d + ", " + dVar.f23979a + ", " + dVar.f23981c + ", " + dVar.f23980b + ", " + dVar.f23983e, null);
        return null;
    }

    public final Size i(l0 type) {
        int iIntValue;
        int iIntValue2;
        boolean z16;
        kotlin.jvm.internal.o.g(type, "type");
        l0 l0Var = l0.f304105f;
        if (type == l0Var) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HEVC_ENC_MAX_WIDTH_INT_SYNC, -1);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) objM).intValue();
        } else {
            Object objM2 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_AVC_ENC_MAX_WIDTH_INT_SYNC, -1);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) objM2).intValue();
        }
        if (type == l0Var) {
            Object objM3 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HEVC_ENC_MAX_WIDTH_INT_SYNC, -1);
            kotlin.jvm.internal.o.e(objM3, "null cannot be cast to non-null type kotlin.Int");
            iIntValue2 = ((Integer) objM3).intValue();
        } else {
            Object objM4 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_AVC_ENC_MAX_WIDTH_INT_SYNC, -1);
            kotlin.jvm.internal.o.e(objM4, "null cannot be cast to non-null type kotlin.Int");
            iIntValue2 = ((Integer) objM4).intValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getMaxEncResolution type:" + type + ", maxWidth:" + iIntValue + ",maxHeight:" + iIntValue2, null);
        boolean z17 = true;
        if (iIntValue == -1) {
            z16 = true;
            iIntValue = 1920;
        } else {
            z16 = false;
        }
        if (iIntValue2 == -1) {
            iIntValue2 = 1920;
        } else {
            z17 = z16;
        }
        if (z17) {
            ((rd5.t0) rd5.t0.f344539d).g(new q0(type));
        }
        return new Size(iIntValue, iIntValue2);
    }

    public final String i0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int integer = k12.b.f285577e.u1().getInteger(4);
        if (integer == 1) {
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.d(strS);
            return strS;
        }
        if (integer == 2) {
            String strL = nt0.w1.l();
            kotlin.jvm.internal.o.d(strL);
            return strL;
        }
        if (integer == 3) {
            return np2.c.e(context);
        }
        String strS2 = nt0.w1.s();
        kotlin.jvm.internal.o.d(strS2);
        return strS2;
    }

    public final String i1(hl4 hl4Var) {
        if ((hl4Var != null ? hl4Var.f400889d : 0) == 1) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.m95);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.m91);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    public final boolean i2(ok1 gameTeamInfo, String str) {
        ly2 ly2Var;
        iy2 iy2Var;
        ly2 ly2Var2;
        LinkedList list;
        jo1 jo1Var;
        kotlin.jvm.internal.o.g(gameTeamInfo, "gameTeamInfo");
        iy2 iy2Var2 = (iy2) gameTeamInfo.getCustom(24);
        if (iy2Var2 == null || (ly2Var = (ly2) iy2Var2.getCustom(0)) == null) {
            return false;
        }
        Object obj = null;
        if (!ly2Var.getBoolean(1)) {
            ly2Var = null;
        }
        if (ly2Var == null || (iy2Var = (iy2) gameTeamInfo.getCustom(24)) == null || (ly2Var2 = (ly2) iy2Var.getCustom(0)) == null || (list = ly2Var2.getList(0)) == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            jo1 jo1Var2 = (jo1) ((wj3) next).getCustom(0);
            if (kotlin.jvm.internal.o.b(jo1Var2 != null ? jo1Var2.getString(0) : null, str)) {
                obj = next;
                break;
            }
        }
        wj3 wj3Var = (wj3) obj;
        if (wj3Var == null || (jo1Var = (jo1) wj3Var.getCustom(0)) == null) {
            return false;
        }
        return ah0.v.y(jo1Var.getInteger(12), 4);
    }

    public final int i3(int i16) {
        if (i16 != 2) {
            return i16 != 3 ? 0 : 1;
        }
        return 2;
    }

    public final boolean j(xd2.p pVar) {
        return pVar != null && pVar.f422730l == 1;
    }

    public final boolean j0() {
        return ((Boolean) ((oh5.n) f304095d).getValue()).booleanValue();
    }

    public final String j1(tb2.e buContext, Long l16) {
        String str;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        String str2 = ((zd2.v0) buContext.a(zd2.v0.class)).f444126b5;
        if (str2 != null) {
            return str2;
        }
        if (l16 != null) {
            str = (String) ((zd2.v0) buContext.a(zd2.v0.class)).f444131c5.get(Long.valueOf(l16.longValue()));
        } else {
            str = null;
        }
        return str;
    }

    public final boolean j2(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        j5 j5Var = ((c6) buContext.a(c6.class)).f443668w;
        qd2.k0 k0Var = j5Var instanceof qd2.k0 ? (qd2.k0) j5Var : null;
        return k0Var != null && k0Var.f335598v.getInteger(21) == 0;
    }

    public final void j3(tb2.e buContext, aj0.c statusMonitor, boolean z16) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        j5 j5Var = ((c6) buContext.a(c6.class)).f443668w;
        if (j5Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1VarJ2 = f304092a.J2(j5Var);
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1VarJ2 != null ? qx1VarJ2.toByteArray() : null);
            bundle.putBoolean("PARAM_FINDER_LIVE_PROMOTE_DELETE_BY_ANCHOR", !z16);
            statusMonitor.statusChange(bVar, bundle);
        }
    }

    public final boolean k() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.F0).getValue()).p()).intValue() == 1;
    }

    public final String k0(Context context) {
        String str;
        byte[] bArrG;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.protobuf.g gVar = ((e6) zVar.a((AppCompatActivity) context).a(e6.class)).f390856h;
        if (gVar != null) {
            bArrG = gVar.g();
        } else {
            nc ncVar = nc.f334681a;
            tb2.e eVar = nc.E;
            if (eVar == null || (str = ((zd2.v0) eVar.a(zd2.v0.class)).f444126b5) == null) {
                str = "";
            }
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            bArrG = new com.tencent.mm.protobuf.g(bytes).g();
        }
        String strEncode = URLEncoder.encode(new String(bArrG, wk5.c.f393260a));
        kotlin.jvm.internal.o.f(strEncode, "encode(...)");
        return strEncode;
    }

    public final String k1(int i16) throws Resources.NotFoundException {
        if (i16 == 1) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eiq);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (i16 != 3) {
            return "";
        }
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eii);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    public final boolean k2(String str) {
        if (!j42.k.g(str)) {
            j4 j4Var = j4.f304079a;
            if (!x8.D0(str, nt0.w1.s()) && !x8.D0(str, nt0.w1.l())) {
                return false;
            }
        }
        return true;
    }

    public final void k3(c65.b bVar, long j16, String userName, int i16, int i17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        if (A0()) {
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Fd(j16, 2, 20000L, bVar, new m3(j16, userName, i16), i17);
        }
    }

    public final void l(View view, String avatarUrl) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(avatarUrl, "avatarUrl");
        Bitmap bitmap = (Bitmap) ((HashMap) f304100i).get(avatarUrl);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "blurAvatarColorToView coverBgBitmap=" + bitmap, null);
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "blurAvatarColorToView no cache, avatarUrl: ".concat(avatarUrl), null);
            u2(this, avatarUrl, null, new r0(view), 2, null);
        } else if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(bitmap);
        } else {
            view.setBackgroundDrawable(new defpackage.a(bitmap));
        }
    }

    public final hj0 l0(tb2.e buContext, int i16, String strvalue, int i17) {
        Map mapD;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(strvalue, "strvalue");
        hj0 hj0Var = new hj0();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        hj0Var.set(1, np2.c.e(context));
        hj0Var.set(0, Long.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444313m));
        if (strvalue.length() == 0) {
            mapD = ph5.b1.d(new oh5.l("feedActionType", Integer.valueOf(i16)));
        } else {
            HashMap map = new HashMap();
            map.put("feedActionType", Integer.valueOf(i16));
            map.put("strValue", strvalue);
            map.put("value", Integer.valueOf(i17));
            mapD = map;
        }
        f304092a.M2("FinderLiveUtil", "getExtState :" + mapD);
        hj0Var.set(3, j42.j.a(mapD));
        hj0Var.set(2, ((zd2.x0) buContext.a(zd2.x0.class)).f444322v);
        return hj0Var;
    }

    public final void l1(Context context, tb2.e liveData, long j16, cu2 productInfo, int i16, String session, String jumpId) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(jumpId, "jumpId");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new g2(h0Var, context, null), 2, null);
        if (nc.f334681a.k(liveData) != null) {
            f2 f2Var = new f2(q2VarD, h0Var, session, productInfo, i16, liveData, j16, jumpId, context);
            ma5.g gVarJ = new rb2.o2(j16).j();
            gVarJ.K(new qb2.a2(f2Var));
            gVarJ.m((MMActivity) context);
        }
    }

    public final boolean l2(iz3 iz3Var) {
        String string;
        kotlin.jvm.internal.o.g(iz3Var, "<this>");
        int integer = iz3Var.getInteger(2);
        if (integer == 0) {
            String string2 = iz3Var.getString(0);
            if (string2 != null) {
                if (string2.length() > 0) {
                    return true;
                }
            }
            return false;
        }
        if (integer != 1) {
            return false;
        }
        kc0 kc0Var = (kc0) iz3Var.getCustom(1);
        if (kc0Var != null && (string = kc0Var.getString(0)) != null) {
            if (string.length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l3(android.view.ViewGroup r18, java.lang.String r19, boolean r20, boolean r21) {
        /*
            r17 = this;
            r0 = r18
            java.lang.String r1 = "root"
            kotlin.jvm.internal.o.g(r0, r1)
            java.lang.String r1 = "tag"
            r2 = r19
            kotlin.jvm.internal.o.g(r2, r1)
            android.content.Context r1 = r18.getContext()
            float r1 = is4.a.q(r1)
            md2.k4 r2 = md2.k4.f304092a
            android.content.Context r3 = r18.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2.u0(r3, r4)
            android.content.Context r3 = r18.getContext()
            float r3 = is4.a.n(r3)
            r5 = 1
            r6 = 0
            if (r20 == 0) goto L5c
            np2.b r7 = np2.b.f313277b
            java.lang.String r8 = "finder_live_input_text_scale"
            int r9 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r9 != 0) goto L3d
            r9 = r5
            goto L3e
        L3d:
            r9 = r6
        L3e:
            if (r9 != 0) goto L4b
            int r9 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r9 != 0) goto L46
            r9 = r5
            goto L47
        L46:
            r9 = r6
        L47:
            if (r9 == 0) goto L4b
            r9 = r5
            goto L4c
        L4b:
            r9 = r6
        L4c:
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            md2.n3 r14 = new md2.n3
            r14.<init>(r1, r2, r3)
            r15 = 60
            r16 = 0
            ah0.z.d(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L5c:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "textScaleSize:"
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r8 = ", widthHeightScale:"
            r7.append(r8)
            r7.append(r2)
            java.lang.String r8 = ", textOriginalScaleSize:"
            r7.append(r8)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            r7 = 0
            java.lang.String r8 = "FinderLiveUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r3, r7)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 > 0) goto L8c
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto L89
            goto L8a
        L89:
            r5 = r6
        L8a:
            if (r5 != 0) goto L96
        L8c:
            md2.p3 r1 = new md2.p3
            r2 = r21
            r1.<init>(r0, r2)
            r0.post(r1)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.l3(android.view.ViewGroup, java.lang.String, boolean, boolean):void");
    }

    public final Map m(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        k4 k4Var = f304092a;
        if (!k4Var.A1()) {
            return ph5.c1.h(new oh5.l("share_scene", String.valueOf(k4Var.d1())), new oh5.l("liveid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0))), new oh5.l("feedid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444313m)));
        }
        oh5.l lVar = new oh5.l("share_scene", String.valueOf(k4Var.d1()));
        oh5.l lVar2 = new oh5.l("liveid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0)));
        oh5.l lVar3 = new oh5.l("feedid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444313m));
        yc2.p1 p1Var = yc2.p1.f434239e;
        return ph5.c1.h(lVar, lVar2, lVar3, new oh5.l("anchor_status", "LIVING"));
    }

    public final void m1(Activity mActivity, int i16) {
        kotlin.jvm.internal.o.g(mActivity, "mActivity");
        if (!rg0.j1.u().l()) {
            u7.k(mActivity, null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_edit_video_max_time_length", 10);
        intent.putExtra("gallery_report_tag", 34);
        intent.putExtra("key_check_third_party_video", true);
        intent.putExtra("record_video_is_sight_capture", true);
        intent.putExtra("max_select_count", 1);
        intent.putExtra("query_source_type", 34);
        intent.putExtra("query_media_type", 3);
        intent.putExtra("show_header_view", false);
        intent.addFlags(67108864);
        intent.setClassName(mActivity, "com.tencent.mm.plugin.finder.feed.ui.FinderLiveAudioBgAlbumUI");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(mActivity, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "goSelectBg", "(Landroid/app/Activity;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final boolean m2(ux1 ux1Var) {
        boolean z16 = false;
        if (ux1Var != null && (((a71) ux1Var.getCustom(0)) != null || ((FinderJumpInfo) ux1Var.getCustom(1)) != null)) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "FinderLivePromotionEntrance.isValid " + z16, null);
        return z16;
    }

    public final ConcurrentLinkedDeque n(int i16, int i17, boolean z16, ConcurrentLinkedDeque concurrentLinkedDeque, int i18) {
        if (concurrentLinkedDeque == null) {
            concurrentLinkedDeque = new ConcurrentLinkedDeque();
        }
        if (i16 >= i17) {
            if (z16) {
                concurrentLinkedDeque.offer(Integer.valueOf(i16));
            }
            return concurrentLinkedDeque;
        }
        int iCeil = (int) Math.ceil((i17 - i16) / i18);
        if (1 >= iCeil) {
            iCeil = 1;
        }
        if (!z16) {
            i16 += iCeil;
        }
        while (i16 < i17) {
            concurrentLinkedDeque.offer(Integer.valueOf(i16));
            i16 += iCeil;
        }
        concurrentLinkedDeque.offer(Integer.valueOf(i17));
        return concurrentLinkedDeque;
    }

    public final String n0(String fieldName) {
        kotlin.jvm.internal.o.g(fieldName, "fieldName");
        try {
            String strOptString = new lf0.g(wk5.i0.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, ";", ",", false, 4, null)).optString(fieldName);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getFieldInChnlExtra " + fieldName + ": " + strOptString, null);
            return strOptString;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveUtil", e16, "getFieldInChnlExtra", new Object[0]);
            return null;
        }
    }

    public final void n1(Context context, tb2.e buContext) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        Intent intent = new Intent();
        intent.setClass(context, FinderLiveAnchorCommentManagerUI.class);
        intent.putExtra("liveid", ((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0));
        intent.putExtra("objectid", ((zd2.x0) buContext.a(zd2.x0.class)).f444313m);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "gotoCommentManagerUI", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "gotoCommentManagerUI", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final boolean n2(hu1 hu1Var) {
        return (hu1Var != null ? hu1Var.getInteger(0) : 0) == 1;
    }

    public final boolean n3(String sdkUserId, int i16, boolean z16, String str) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        ki0.w wVar = ki0.v.f289678a;
        wVar.j(str, sdkUserId, i16, z16);
        ki0.t tVarD = wVar.d(sdkUserId);
        if (tVarD == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "updateRemoteLinkMicUserInfo: user didn't online yet, sdkUserId:" + sdkUserId + ", sdkLiveId:" + i16 + ", isAnchor:" + z16 + ", sessionId:" + str, null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "updateRemoteLinkMicUserInfo: already add, need update, sdkUserId:" + sdkUserId + ", sdkLiveId:" + i16 + ", isAnchor:" + z16 + ", sessionId:" + str, null);
        tVarD.f289675i = String.valueOf(i16);
        tVarD.f289676m = z16;
        return true;
    }

    public final boolean o() {
        kotlinx.coroutines.flow.i2 i2Var;
        ny2 ny2Var;
        zw2 zw2Var;
        kotlinx.coroutines.flow.i2 i2Var2;
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var != null && v0Var.W4()) {
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            if ((v0Var2 != null ? v0Var2.f444247x2 : 0) <= 0) {
                return false;
            }
        } else {
            zd2.z0 z0Var = (zd2.z0) ncVar.i(zd2.z0.class);
            tx2 tx2Var = null;
            if (!T1((z0Var == null || (i2Var2 = z0Var.f444362f) == null) ? null : (hu1) ((kotlinx.coroutines.flow.g3) i2Var2).getValue())) {
                return false;
            }
            zd2.z0 z0Var2 = (zd2.z0) ncVar.i(zd2.z0.class);
            if (z0Var2 != null && (i2Var = z0Var2.f444365i) != null && (ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) != null && (zw2Var = (zw2) ny2Var.getCustom(1)) != null) {
                tx2Var = (tx2) zw2Var.getCustom(11);
            }
            if (tx2Var == null) {
                return false;
            }
        }
        return true;
    }

    public final FinderContact o0(tb2.e liveData) {
        String string;
        String string2;
        String strM;
        String strM2;
        kotlin.jvm.internal.o.g(liveData, "liveData");
        FinderContact finderContact = new FinderContact();
        k4 k4Var = f304092a;
        if (k4Var.A1()) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            finderContact.setUsername(np2.c.e(context));
            b32.s1 s1VarB = b32.h.f11556a.b(finderContact.getUsername());
            finderContact.setNickname(s1VarB != null ? s1VarB.J0() : "");
            finderContact.setHeadUrl(s1VarB != null ? s1VarB.I0() : "");
        } else if (((zd2.v0) liveData.a(zd2.v0.class)).Q) {
            finderContact.setUsername(nt0.w1.s());
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            if (v0Var == null || (strM2 = v0Var.q4()) == null) {
                strM2 = nt0.w1.m();
            }
            finderContact.setNickname(strM2);
            finderContact.setHeadUrl(((zd2.v0) liveData.a(zd2.v0.class)).x4().getString(1));
        } else {
            k91 k91VarX4 = ((zd2.v0) liveData.a(zd2.v0.class)).x4();
            int integer = k91VarX4.getInteger(2);
            if (integer == 2) {
                finderContact.setUsername(nt0.w1.l());
                zd2.v0 v0Var2 = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                if (v0Var2 == null || (string = v0Var2.q4()) == null) {
                    string = k91VarX4.getString(0);
                }
                finderContact.setNickname(string);
                finderContact.setHeadUrl(k91VarX4.getString(1));
            } else if (integer != 3) {
                finderContact.setUsername(nt0.w1.s());
                zd2.v0 v0Var3 = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                if (v0Var3 == null || (strM = v0Var3.q4()) == null) {
                    strM = nt0.w1.m();
                }
                finderContact.setNickname(strM);
                finderContact.setHeadUrl(k91VarX4.getString(1));
            } else {
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                finderContact.setUsername(np2.c.e(context2));
                zd2.v0 v0Var4 = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                if (v0Var4 == null || (string2 = v0Var4.q4()) == null) {
                    string2 = k91VarX4.getString(0);
                }
                finderContact.setNickname(string2);
                finderContact.setHeadUrl(k91VarX4.getString(1));
            }
        }
        if (k4Var.e2(liveData, null)) {
            finderContact.setNickname("***");
        }
        return finderContact;
    }

    public final void o1(Context context, long j16, long j17, String objectNonceId, String username) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(username, "username");
        Intent intent = new Intent();
        intent.setClass(context, FinderLiveAnchorCreateVoteUI.class);
        intent.putExtra("finderlivecreateparamliveid", j16);
        intent.putExtra("finderlivecreateparamobjectid", j17);
        intent.putExtra("finderlivecreateparamnonceobjectid", objectNonceId);
        intent.putExtra("finderlivecreateparamusername", username);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "gotoVoteUI", "(Landroid/content/Context;JJLjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "gotoVoteUI", "(Landroid/content/Context;JJLjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final boolean o2() {
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        return (v0Var != null && !v0Var.Q) && !A1();
    }

    public final void o3(Context context, tb2.e buContext, iz3 liveRoomImg) {
        n82.b bVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(liveRoomImg, "liveRoomImg");
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var != null) {
            kotlinx.coroutines.q2 q2VarD = null;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "liveStart:" + v0Var.W4() + ", liveFinish:" + v0Var.Q4() + ", liveRoomImg:" + ah0.b0.g(liveRoomImg), null);
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            boolean z16 = false;
            if (v0Var2 != null && v0Var2.Y3()) {
                p62.a2.f324612a.a(liveRoomImg.getInteger(2) == 0 ? 3 : 4);
                zd2.v0 v0Var3 = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var3 != null && v0Var3.W4()) {
                    z16 = true;
                }
                if (!z16) {
                    zd2.v0 v0Var4 = (zd2.v0) ncVar.i(zd2.v0.class);
                    if (v0Var4 != null) {
                        v0Var4.f444197p1 = liveRoomImg;
                    }
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                    if (k0Var != null) {
                        aj0.b bVar2 = aj0.b.T3;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", true);
                        k0Var.statusChange(bVar2, bundle);
                        return;
                    }
                    return;
                }
                kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                h0Var.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.ggd), true, 3, null);
                tb2.e eVar = nc.E;
                if (eVar != null && (bVar = eVar.f363005i) != null) {
                    q2VarD = kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.p1.f293216c, null, new w3(buContext, liveRoomImg, context, h0Var, null), 2, null);
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
                if (r3Var != null) {
                    r3Var.setCancelable(true);
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
                if (r3Var2 != null) {
                    r3Var2.setOnDismissListener(new r3(q2VarD, h0Var));
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var3 = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
                if (r3Var3 != null) {
                    r3Var3.show();
                }
            }
        }
    }

    public final boolean p(int i16) {
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.f420503m4).getValue()).p()).intValue() == 1) {
            return false;
        }
        return !ah0.v.y(i16, 65536);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0027, code lost:
    
        if (((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ga((android.app.Activity) r3) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Class p0(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.Class<pp2.b8> r0 = pp2.b8.class
            bv4.m r1 = bv4.n0.c(r0)
            pp2.b8 r1 = (pp2.b8) r1
            com.tencent.mm.plugin.finder.service.l3 r1 = (com.tencent.mm.plugin.finder.service.l3) r1
            boolean r1 = r1.Ca(r3)
            if (r1 != 0) goto L37
            boolean r1 = r3 instanceof android.app.Activity
            if (r1 == 0) goto L2a
            bv4.m r0 = bv4.n0.c(r0)
            pp2.b8 r0 = (pp2.b8) r0
            android.app.Activity r3 = (android.app.Activity) r3
            com.tencent.mm.plugin.finder.service.l3 r0 = (com.tencent.mm.plugin.finder.service.l3) r0
            boolean r3 = r0.ga(r3)
            if (r3 == 0) goto L2a
            goto L37
        L2a:
            zp2.v0 r3 = zp2.v0.f446720a
            oh5.g r3 = zp2.v0.f446734o
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Class r3 = (java.lang.Class) r3
            goto L43
        L37:
            zp2.v0 r3 = zp2.v0.f446720a
            oh5.g r3 = zp2.v0.f446735p
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Class r3 = (java.lang.Class) r3
        L43:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.p0(android.content.Context):java.lang.Class");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0059 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0023 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p1(int r6, int r7, wq4.aj1 r8, android.app.Activity r9, di5.a r10) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.p1(int, int, wq4.aj1, android.app.Activity, di5.a):boolean");
    }

    public final boolean p2(hu1 hu1Var) {
        return (hu1Var != null ? hu1Var.getInteger(0) : 0) == 2;
    }

    public final void p3(boolean z16, boolean z17) {
        ni0.a aVar = ni0.b.T1;
        int size = ni0.b.U1.size();
        if (!z16) {
            if (size > 2) {
                ah0.z.a(np2.b.f313277b, "liveVisitorCoreOverSize", false, null, null, false, false, new y3(size), 60, null);
            }
        } else if (size > 1 || (z17 && size > 0)) {
            ah0.z.a(np2.b.f313277b, "liveVisitorCoreLeak", false, null, null, false, false, new x3(z17, size), 60, null);
            if (z17) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
        }
    }

    public final boolean q(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        if (!((zd2.v0) buContext.a(zd2.v0.class)).L) {
            return false;
        }
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_ASK_PRODUCTION_SETTING_BOOLEAN_SYNC, false);
        StringBuilder sb6 = new StringBuilder("canShowAnchorAskProductRedDot:");
        boolean z16 = !zO;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        return z16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0027, code lost:
    
        if (((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ga((android.app.Activity) r3) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Class q0(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.Class<pp2.b8> r0 = pp2.b8.class
            bv4.m r1 = bv4.n0.c(r0)
            pp2.b8 r1 = (pp2.b8) r1
            com.tencent.mm.plugin.finder.service.l3 r1 = (com.tencent.mm.plugin.finder.service.l3) r1
            boolean r1 = r1.Ca(r3)
            if (r1 != 0) goto L37
            boolean r1 = r3 instanceof android.app.Activity
            if (r1 == 0) goto L2a
            bv4.m r0 = bv4.n0.c(r0)
            pp2.b8 r0 = (pp2.b8) r0
            android.app.Activity r3 = (android.app.Activity) r3
            com.tencent.mm.plugin.finder.service.l3 r0 = (com.tencent.mm.plugin.finder.service.l3) r0
            boolean r3 = r0.ga(r3)
            if (r3 == 0) goto L2a
            goto L37
        L2a:
            zp2.v0 r3 = zp2.v0.f446720a
            oh5.g r3 = zp2.v0.f446724e
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Class r3 = (java.lang.Class) r3
            goto L43
        L37:
            zp2.v0 r3 = zp2.v0.f446720a
            oh5.g r3 = zp2.v0.f446725f
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Class r3 = (java.lang.Class) r3
        L43:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.q0(android.content.Context):java.lang.Class");
    }

    public final void q2(ux1 ux1Var, String tag, Context context) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(ux1Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = true;
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ux1Var.getCustom(1);
        if (finderJumpInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", tag.concat(" FinderLivePromotionEntrance.jump liteapp"), null);
            ((f5) bv4.n0.c(f5.class)).getClass();
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            a71 a71Var = (a71) ux1Var.getCustom(0);
            String string = a71Var != null ? a71Var.getString(0) : null;
            String string2 = a71Var != null ? a71Var.getString(1) : null;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", tag + " FinderLivePromotionEntrance.jump appId:" + string + ", path:" + string2, null);
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                u7.g(context, "\u8bf7\u7a0d\u5019\u91cd\u8bd5");
                return;
            }
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = string;
            w0Var.f275960f = string2;
            w0Var.f275956d = 0;
            w0Var.H = h21.f3.OPAQUE;
            w0Var.f275967k = 1205;
            h21.e3 e3Var = h21.e3.POPUP;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
            w0Var.f275954c = 0;
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
        }
    }

    public final void q3(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (z16 || view.getLayoutParams() == null) {
            view.post(new a4(view));
        } else {
            r3(view);
        }
    }

    public final boolean r() {
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_MORE_COMMENT_SETTING_BOOLEAN_SYNC, false);
        StringBuilder sb6 = new StringBuilder("canShowAnchorMoreCommentSettingRedDot:");
        sb6.append(!zO);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        return !zO;
    }

    public final LinkedList r0(List list) {
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getFinderLiveAndienceFileIdList list is empty!", null);
            return linkedList;
        }
        StringBuilder sb6 = new StringBuilder("AndienceFileIdList:");
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            df1 df1Var = new df1();
            df1Var.parseFrom((byte[]) obj);
            String string = df1Var.getString(0);
            if (string == null || string.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getFinderLiveAndienceFileIdList index:" + i16 + " item:" + df1Var.getString(1) + " is empty!", null);
            } else {
                linkedList.add(string);
                sb6.append("[" + df1Var.getString(1) + ',' + df1Var.getString(0) + ']');
            }
            i16 = i17;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getFinderLiveAndienceFileIdList " + ((Object) sb6), null);
        return linkedList;
    }

    public final void r1(int i16, View view, TextView textView, View view2) {
        int i17;
        int integer;
        w6 w6Var = w6.f335063a;
        xo1 xo1Var = w6.f335078p;
        if (xo1Var != null) {
            integer = xo1Var.getInteger(0);
            i17 = i16;
        } else {
            i17 = i16;
            integer = 0;
        }
        boolean z16 = integer >= i17;
        if (!z16) {
            view.setBackground(view.getContext().getDrawable(R.drawable.a42));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            view.setBackground(view.getContext().getDrawable(R.drawable.a43));
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View viewFindViewById = view.findViewById(R.id.f3h);
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        textView.setText(view.getContext().getString(R.string.di6, Integer.valueOf(i16)));
        int i18 = z16 ? 8 : 0;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i18));
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleRewardTag", "(ILandroid/view/View;Landroid/widget/TextView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void r2(Context context, wq4.h3 adPage, String uxInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(adPage, "adPage");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        int integer = adPage.getInteger(0);
        if (integer == 0) {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = adPage.getString(1);
            w0Var.f275960f = adPage.getString(2);
            w0Var.f275954c = 0;
            w0Var.H = h21.f3.OPAQUE;
            w0Var.f275967k = 1177;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "appId: " + w0Var.f275952b + ", enterPath: " + w0Var.f275960f, null);
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "adPage enter wxa, " + adPage.getString(1) + ", " + adPage.getString(2), null);
            return;
        }
        if (integer == 1) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", adPage.getString(2));
            intent.putExtra("convertActivityFromTranslucent", true);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "adPage enter h5, " + adPage.getString(2), null);
            return;
        }
        if (integer != 2) {
            return;
        }
        String string = adPage.getString(3);
        if (string == null) {
            string = "";
        }
        long jE1 = x8.E1(string);
        cw3.p0 p0Var = new cw3.p0();
        p0Var.f206604e = 24;
        String string2 = adPage.getString(4);
        p0Var.f206606g = string2 != null ? string2 : "";
        ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).aa(context, jE1, uxInfo, p0Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "adPage enter nativePage, pageId=" + string + ", uxInfo=" + uxInfo, null);
        StringBuilder sb6 = new StringBuilder("adPage enter nativePage, adPage.canvas_dynamic_info:");
        sb6.append(adPage.getString(4));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
    }

    public final boolean s() {
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_MORE_FUNCTION_BOOLEAN_SYNC, false);
        StringBuilder sb6 = new StringBuilder("canShowAnchorMoreFunctionRedDot:");
        sb6.append(!zO);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        return !zO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0028, code lost:
    
        if (((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ga((android.app.Activity) r7) != false) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Class s0(android.content.Context r7) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.Class<pp2.b8> r0 = pp2.b8.class
            bv4.m r1 = bv4.n0.c(r0)
            pp2.b8 r1 = (pp2.b8) r1
            com.tencent.mm.plugin.finder.service.l3 r1 = (com.tencent.mm.plugin.finder.service.l3) r1
            boolean r1 = r1.Ca(r7)
            if (r1 != 0) goto Lca
            boolean r1 = r7 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            bv4.m r0 = bv4.n0.c(r0)
            pp2.b8 r0 = (pp2.b8) r0
            r2 = r7
            android.app.Activity r2 = (android.app.Activity) r2
            com.tencent.mm.plugin.finder.service.l3 r0 = (com.tencent.mm.plugin.finder.service.l3) r0
            boolean r0 = r0.ga(r2)
            if (r0 == 0) goto L2c
            goto Lca
        L2c:
            if (r1 == 0) goto Lbd
            java.lang.String r0 = "FinderLiveUtil"
            r1 = 0
            r2 = 0
            java.lang.Class<android.app.ActivityManager> r3 = android.app.ActivityManager.class
            java.lang.Object r4 = u3.j.f369215a     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            java.lang.Object r3 = u3.f.b(r7, r3)     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            r4 = 1
            if (r3 == 0) goto L44
            java.util.List r3 = r3.getRunningTasks(r4)     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            goto L45
        L44:
            r3 = r2
        L45:
            if (r3 == 0) goto L4e
            boolean r5 = r3.isEmpty()     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            if (r5 != r4) goto L4e
            goto L4f
        L4e:
            r4 = r1
        L4f:
            if (r4 == 0) goto L57
            java.lang.String r7 = "running Tasks null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r2)     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            goto La8
        L57:
            if (r3 == 0) goto L64
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            android.app.ActivityManager$RunningTaskInfo r3 = (android.app.ActivityManager.RunningTaskInfo) r3     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            if (r3 == 0) goto L64
            android.content.ComponentName r3 = r3.baseActivity     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L89
            goto L65
        L64:
            r3 = r2
        L65:
            if (r3 == 0) goto L73
            android.content.pm.PackageManager r7 = r7.getPackageManager()     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L8a
            r4 = 128(0x80, float:1.8E-43)
            android.content.pm.ActivityInfo r7 = r7.getActivityInfo(r3, r4)     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L8a
            java.lang.String r2 = r7.taskAffinity     // Catch: java.lang.Exception -> L76 android.content.pm.PackageManager.NameNotFoundException -> L8a
        L73:
            if (r2 != 0) goto Laa
            goto La8
        L76:
            r7 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getTaskAffinity, get exception:"
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r2)
            goto La8
        L89:
            r3 = r2
        L8a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r4 = "componentName:"
            r7.<init>(r4)
            if (r3 == 0) goto L98
            java.lang.String r3 = r3.toString()
            goto L99
        L98:
            r3 = r2
        L99:
            r7.append(r3)
            java.lang.String r3 = ",trigger PackageManager.NameNotFoundException"
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r2)
        La8:
            java.lang.String r2 = ""
        Laa:
            java.lang.String r7 = "com.tencent.mm.topStory"
            boolean r7 = wk5.i0.w(r2, r7, r1)
            if (r7 == 0) goto Lbd
            oh5.g r7 = zp2.v0.f446722c
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            java.lang.Class r7 = (java.lang.Class) r7
            goto Ld6
        Lbd:
            zp2.v0 r7 = zp2.v0.f446720a
            oh5.g r7 = zp2.v0.f446721b
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            java.lang.Class r7 = (java.lang.Class) r7
            goto Ld6
        Lca:
            zp2.v0 r7 = zp2.v0.f446720a
            oh5.g r7 = zp2.v0.f446723d
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            java.lang.Class r7 = (java.lang.Class) r7
        Ld6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.s0(android.content.Context):java.lang.Class");
    }

    public final void s1(String str, View view, View view2, TextView textView) {
        view.setBackground(view.getContext().getDrawable(R.drawable.a42));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleSkinTag", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleSkinTag", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        textView.setText(str);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleSkinTag", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil", "handleSkinTag", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void s2(Context context, m20 info, vc0 tingScene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(tingScene, "tingScene");
        jx jxVarA = x74.l.f421331a.a(info, null);
        com.tencent.mm.sdk.platformtools.m2.j("JumpTingCategory", "item = " + jxVarA.c(), null);
        h9.e(((k8) ((i9) bv4.n0.c(i9.class))).Ka(), context, jxVarA, tingScene, new x74.e(null, 0, tingScene.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null), null, 16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(tb2.e r9) {
        /*
            r8 = this;
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            r1 = 1
            r2 = 0
            if (r9 == 0) goto L12
            androidx.lifecycle.c1 r3 = r9.a(r0)
            zd2.v0 r3 = (zd2.v0) r3
            boolean r3 = r3.P4
            if (r3 != r1) goto L12
            r3 = r1
            goto L13
        L12:
            r3 = r2
        L13:
            r4 = 0
            if (r3 == 0) goto L26
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC
            long r3 = r3.t(r6, r4)
            goto L34
        L26:
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC
            long r3 = r3.t(r6, r4)
        L34:
            boolean r5 = r8.A1()
            if (r5 == 0) goto L53
            if (r9 == 0) goto L4e
            androidx.lifecycle.c1 r9 = r9.a(r0)
            zd2.v0 r9 = (zd2.v0) r9
            wq4.ux1 r9 = r9.U
            if (r9 == 0) goto L4e
            boolean r9 = r8.m2(r9)
            if (r9 != r1) goto L4e
            r9 = r1
            goto L4f
        L4e:
            r9 = r2
        L4f:
            if (r9 == 0) goto L53
            r9 = r1
            goto L54
        L53:
            r9 = r2
        L54:
            int r0 = (int) r3
            r5 = 2
            boolean r0 = ah0.v.y(r0, r5)
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_PROMOTION_BOOLEAN_SYNC
            boolean r5 = r5.o(r6, r2)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "canShowAnchorPromotionRedDot: "
            r6.<init>(r7)
            r6.append(r9)
            java.lang.String r7 = ", flag:"
            r6.append(r7)
            r6.append(r3)
            r3 = 44
            r6.append(r3)
            r6.append(r0)
            java.lang.String r3 = ", "
            r6.append(r3)
            r6.append(r5)
            java.lang.String r3 = r6.toString()
            r4 = 0
            java.lang.String r6 = "FinderLiveUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r3, r4)
            if (r9 == 0) goto L9b
            if (r0 == 0) goto L9b
            if (r5 != 0) goto L9b
            goto L9c
        L9b:
            r1 = r2
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.t(tb2.e):boolean");
    }

    public final int t0(List list) {
        Object next;
        j4 j4Var = j4.f304079a;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                boolean z16 = false;
                if (((tf1) next).getInteger(0) == 2) {
                    z16 = true;
                }
                if (z16) {
                    break;
                }
            }
            tf1 tf1Var = (tf1) next;
            if (tf1Var != null) {
                return tf1Var.getInteger(2);
            }
        }
        return -1;
    }

    public final boolean t1(String sentence) {
        kotlin.jvm.internal.o.g(sentence, "sentence");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((w90.e) xVar).getClass();
        Object[] spans = com.tencent.mm.pluginsdk.ui.span.a0.i(context, sentence).getSpans(0, sentence.length(), com.tencent.mm.smiley.q0.class);
        kotlin.jvm.internal.o.f(spans, "getSpans(...)");
        return !(spans.length == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t2(tb2.e r5, di5.l r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof md2.j2
            if (r0 == 0) goto L13
            r0 = r7
            md2.j2 r0 = (md2.j2) r0
            int r1 = r0.f304075f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f304075f = r1
            goto L18
        L13:
            md2.j2 r0 = new md2.j2
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f304073d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f304075f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2b:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Class<zd2.v0> r7 = zd2.v0.class
            androidx.lifecycle.c1 r5 = r5.a(r7)
            zd2.v0 r5 = (zd2.v0) r5
            kotlinx.coroutines.flow.i2 r5 = r5.f444225t5
            if (r5 == 0) goto L54
            md2.k2 r7 = new md2.k2
            r7.<init>(r6)
            r0.f304075f = r3
            kotlinx.coroutines.flow.g3 r5 = (kotlinx.coroutines.flow.g3) r5
            java.lang.Object r5 = r5.a(r7, r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            oh5.d r5 = new oh5.d
            r5.<init>()
            throw r5
        L54:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.t2(tb2.e, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean u(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        nl nlVar = nl.f420402a;
        oh5.g gVar = nl.F;
        return ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() > 0 ? ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1 : ((zd2.v0) buContext.a(zd2.v0.class)).f444201p5;
    }

    public final float u0(Context context, float f16) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((f16 * 1.0f) * js4.e.g()) / 400;
    }

    public final boolean u1(tb2.e data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (((dz0.d2) ((pa) bv4.n0.c(pa.class))).lb(((zd2.v0) data.a(zd2.v0.class)).f444185n)) {
            return true;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(((zd2.d) data.a(zd2.d.class)).f443677g, true);
        return d3VarN != null && d3VarN.u2();
    }

    public final boolean v(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        nl nlVar = nl.f420402a;
        oh5.g gVar = nl.F;
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() > 0) {
            return ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1;
        }
        oh5.g gVar2 = nl.f420573v2;
        return ((Number) ((o32.g) ((oh5.n) gVar2).getValue()).p()).intValue() > 0 ? ((Number) ((o32.g) ((oh5.n) gVar2).getValue()).p()).intValue() == 1 : ((zd2.v0) buContext.a(zd2.v0.class)).G;
    }

    public final int v0() {
        if (!j4.f304079a.E()) {
            return 0;
        }
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.C2).getValue()).p()).intValue();
        int i16 = 1;
        if (iIntValue != 1) {
            i16 = 2;
            if (iIntValue != 2) {
                return 0;
            }
        }
        return i16;
    }

    public final void v1(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            Context context = currentFocus.getContext();
            InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        }
    }

    public final boolean v2() {
        String str = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).f63097o;
        return !(str == null || str.length() == 0);
    }

    public final void w(Activity context, tb2.e eVar, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        xb xbVar;
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = context.getResources().getConfiguration().orientation;
        if (i16 == 1) {
            if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).E4()) {
                if ((eVar == null || ((zd2.v0) eVar.a(zd2.v0.class)).f444204q2) ? false : true) {
                    if (k0Var != null && (xbVar = (xb) k0Var.getController(xb.class)) != null) {
                        xbVar.N3();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "checkAnchorScreenOrientation curOrientation:" + i16 + ",requestOrientation:" + context.getRequestedOrientation(), null);
                }
            }
        }
    }

    public final String w0(xo1 xo1Var) {
        String string;
        String str;
        jp1 jp1Var;
        if (xo1Var == null || (string = xo1Var.getString(3)) == null) {
            string = "https://channels.weixin.qq.com/live-support/pages/user-side/level-rights";
        }
        Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
        kotlin.jvm.internal.o.f(builderBuildUpon, "buildUpon(...)");
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null && (jp1Var = x0Var.f444317q) != null) {
            builderBuildUpon.appendQueryParameter("live_id", String.valueOf(jp1Var.getLong(0)));
        }
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var != null && (str = v0Var.f444185n) != null) {
            builderBuildUpon.appendQueryParameter("finder_username", str);
        }
        builderBuildUpon.appendQueryParameter("pack_entrance", "1");
        builderBuildUpon.appendQueryParameter("disable_privacy", "1");
        zd2.b2 b2Var = (zd2.b2) ncVar.i(zd2.b2.class);
        if (b2Var != null && b2Var.G3()) {
            builderBuildUpon.appendQueryParameter("float_msg", "1");
        }
        String string2 = builderBuildUpon.build().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434381s2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "1");
        gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "3");
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        return string2;
    }

    public final boolean w1(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        if (X1(liveData)) {
            return (((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getInteger(12) == 1) && ((zd2.v0) liveData.a(zd2.v0.class)).W4();
        }
        return false;
    }

    public final boolean w2(long j16) {
        return ah0.v.y((int) j16, 4);
    }

    public final boolean x(Context context, String configKey, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(configKey, "configKey");
        kotlin.jvm.internal.o.g(callback, "callback");
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d(configKey);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[checkGiftLegalArgeement] config:" + strD, null);
        if (strD == null) {
            return false;
        }
        try {
            lf0.g gVar = new lf0.g(strD);
            String strOptString = gVar.optString("legal_title");
            String strOptString2 = gVar.optString("legal_url");
            int iOptInt = gVar.optInt("legal_type");
            int iOptInt2 = gVar.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (!(1 <= iOptInt && iOptInt < 3)) {
                return false;
            }
            com.tencent.mm.storage.y2 y2Var = (iOptInt == 1 || iOptInt != 2) ? com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PKG_GIFT_AGREEMENT_VERSION_INT_SYNC : com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_POPULAR_GIFT_AGREEMENT_VERSION_INT_SYNC;
            int iR = rg0.j1.u().d().r(y2Var, -1);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[checkGiftLegalArgeement] currentVersion:" + iR, null);
            if (j4.f304079a.E()) {
                u7.makeText(context, "checkGiftLegalArgeement type:" + iOptInt + ", version:" + iOptInt2 + ", currentVersion:" + iR, 0).show();
            }
            if (iR >= iOptInt2) {
                return false;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            View viewInflate = View.inflate(context, R.layout.arm, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            roundedCornerFrameLayout.b(lk.a(context, 12), lk.a(context, 12), 0.0f, 0.0f);
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.eb4);
            kotlin.jvm.internal.o.d(textView);
            sj.a(textView);
            textView2.setText(strOptString);
            textView.setText(iOptInt != 1 ? iOptInt != 2 ? "" : context.getString(R.string.d0d) : context.getString(R.string.d0e));
            Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
            Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
            kotlin.jvm.internal.o.d(button);
            sj.a(button);
            kotlin.jvm.internal.o.d(button2);
            sj.a(button2);
            textView2.setOnClickListener(new s0(strOptString2, context));
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            button.setOnClickListener(new w0(context, iOptInt, iOptInt2, y2Var, c0Var, i1Var));
            button2.setOnClickListener(new x0(i1Var));
            i1Var.f198453d = new y0(callback, c0Var);
            i1Var.f198461i = new z0(i1Var, roundedCornerFrameLayout);
            i1Var.e(true);
            i1Var.u();
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[checkGiftLegalArgeement] errMsg:" + e16.getMessage(), null);
            return false;
        }
    }

    public final boolean x1(tb2.e eVar) {
        return !ah0.v.y(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444195p : 0, 536870912);
    }

    public final boolean x2(long j16) {
        return ah0.v.y((int) j16, 2);
    }

    public final boolean y(Context context, fd commentData) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(commentData, "commentData");
        if (!(commentData instanceof b7) || commentData.getType() != 20002) {
            return false;
        }
        xa1 xa1Var = ((b7) commentData).f334193a;
        th1 th1Var = (th1) xa1Var.getCustom(0);
        String username = null;
        if (!kotlin.jvm.internal.o.b((th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact3.getUsername(), nt0.w1.s())) {
            th1 th1Var2 = (th1) xa1Var.getCustom(0);
            if (!kotlin.jvm.internal.o.b((th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername(), np2.c.e(context))) {
                th1 th1Var3 = (th1) xa1Var.getCustom(0);
                if (th1Var3 != null && (finderContact = (FinderContact) th1Var3.getCustom(0)) != null) {
                    username = finderContact.getUsername();
                }
                if (!kotlin.jvm.internal.o.b(username, nt0.w1.l())) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean y1(ry1 ry1Var) {
        Object next;
        kotlin.jvm.internal.o.g(ry1Var, "<this>");
        LinkedList list = ry1Var.getList(5);
        kotlin.jvm.internal.o.f(list, "getStage_items(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            g06 g06Var = (g06) next;
            kotlin.jvm.internal.o.d(g06Var);
            if (!(g06Var.getInteger(3) == 3 || g06Var.getInteger(3) == 4)) {
                break;
            }
        }
        return next == null;
    }

    public final boolean y2(long j16) {
        return ah0.v.y((int) j16, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean z(qb2.fd r8) {
        /*
            r7 = this;
            java.lang.String r0 = "commentData"
            kotlin.jvm.internal.o.g(r8, r0)
            boolean r0 = r7.A1()
            r1 = 0
            if (r0 != 0) goto Lbe
            boolean r0 = r8 instanceof qb2.b7
            if (r0 == 0) goto Lbe
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r0.i(r2)
            zd2.v0 r0 = (zd2.v0) r0
            r2 = 1
            if (r0 == 0) goto L2c
            wq4.k91 r0 = r0.x4()
            if (r0 == 0) goto L2c
            r3 = 2
            int r0 = r0.getInteger(r3)
            if (r0 != r2) goto L2c
            r0 = r2
            goto L2d
        L2c:
            r0 = r1
        L2d:
            if (r0 == 0) goto Lbe
            r0 = r8
            qb2.b7 r0 = (qb2.b7) r0
            wq4.xa1 r0 = r0.f334193a
            r3 = 13
            com.tencent.mm.protobuf.f r4 = r0.getCustom(r3)
            wq4.th1 r4 = (wq4.th1) r4
            java.lang.String r5 = ""
            if (r4 == 0) goto L4e
            com.tencent.mm.protobuf.f r4 = r4.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderContact r4 = (com.tencent.mm.protocal.protobuf.FinderContact) r4
            if (r4 == 0) goto L4e
            java.lang.String r4 = r4.getUsername()
            if (r4 != 0) goto L4f
        L4e:
            r4 = r5
        L4f:
            java.lang.String r6 = nt0.w1.s()
            boolean r4 = kotlin.jvm.internal.o.b(r4, r6)
            if (r4 != 0) goto L7f
            int r4 = r8.getType()
            r6 = 20032(0x4e40, float:2.8071E-41)
            if (r4 != r6) goto L7f
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r3)
            wq4.th1 r0 = (wq4.th1) r0
            if (r0 == 0) goto L79
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderContact r0 = (com.tencent.mm.protocal.protobuf.FinderContact) r0
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.getUsername()
            if (r0 != 0) goto L78
            goto L79
        L78:
            r5 = r0
        L79:
            boolean r0 = r7.S1(r5)
            if (r0 != 0) goto Lbd
        L7f:
            int r0 = r8.getType()
            r3 = 20034(0x4e42, float:2.8074E-41)
            if (r0 != r3) goto Lbe
            java.lang.Object r8 = r8.B()
            java.lang.String r0 = "null cannot be cast to non-null type java.util.LinkedList<com.tencent.mm.protocal.protobuf.FinderLiveContact>"
            kotlin.jvm.internal.o.e(r8, r0)
            java.util.LinkedList r8 = (java.util.LinkedList) r8
            java.util.Iterator r8 = r8.iterator()
        L96:
            boolean r0 = r8.hasNext()
            r3 = 0
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r8.next()
            r4 = r0
            wq4.th1 r4 = (wq4.th1) r4
            com.tencent.mm.protobuf.f r4 = r4.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderContact r4 = (com.tencent.mm.protocal.protobuf.FinderContact) r4
            if (r4 == 0) goto Lb0
            java.lang.String r3 = r4.getUsername()
        Lb0:
            java.lang.String r4 = nt0.w1.s()
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)
            if (r3 == 0) goto L96
            r3 = r0
        Lbb:
            if (r3 == 0) goto Lbe
        Lbd:
            r1 = r2
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.k4.z(qb2.fd):boolean");
    }

    public final String z0(String str, String str2) {
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return "";
        }
        try {
            Object objOpt = new JSONObject(wk5.i0.r(str, ";", ",", false)).opt(str2);
            if (objOpt == null) {
                return "";
            }
            String string = objOpt.toString();
            return string == null ? "" : string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", String.valueOf(e16.getMessage()), null);
            return "";
        }
    }

    public final boolean z1(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        return B1() && root.getContext().getResources().getConfiguration().orientation == 2;
    }

    public final boolean z2(long j16) {
        return ah0.v.y((int) j16, 128);
    }
}
