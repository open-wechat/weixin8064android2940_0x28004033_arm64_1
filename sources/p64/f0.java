package p64;

import android.graphics.drawable.ColorDrawable;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusShowLuckyMoneyButtonIconId;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import dl.ux;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import tq4.lf;

/* loaded from: classes10.dex */
public final class f0 extends f {

    /* renamed from: b */
    public static Long f325332b;

    /* renamed from: c */
    public static String f325333c;

    /* renamed from: d */
    public static e64.e1 f325334d;

    /* renamed from: h */
    public static int f325338h;

    /* renamed from: a */
    public static final f0 f325331a = new f0();

    /* renamed from: e */
    public static e64.p1 f325335e = new e64.p1();

    /* renamed from: f */
    public static e64.x0 f325336f = new e64.x0();

    /* renamed from: g */
    public static e64.k0 f325337g = new e64.k0();

    /* renamed from: i */
    public static LinkedList f325339i = new LinkedList();

    @Override // p64.f
    public boolean A(b64.f fVar) {
        String strB;
        e64.x xVarE;
        if (s44.r1.k()) {
            String str = fVar != null ? fVar.field_UserName : null;
            if (str == null ? false : kotlin.jvm.internal.o.b(str, tf1.a.a())) {
                return true;
            }
        }
        if (fVar == null || (strB = b64.c.b(fVar)) == null) {
            strB = "";
        }
        if (wk5.n0.K(strB)) {
            return false;
        }
        e64.o1 o1VarJ = j(strB);
        LinkedList linkedList = o1VarJ != null ? o1VarJ.f219280f : (fVar == null || (xVarE = b64.c.e(ja0.i0.x(fVar, false, 1, null))) == null) ? null : xVarE.f219373e;
        return (linkedList != null ? g0.h(linkedList) : null) != null;
    }

    @Override // p64.f
    public boolean B() {
        return true;
    }

    @Override // p64.f
    public boolean C() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_status_expt_custom_status_switch_and, v55.y.RepairerConfig_TextStatus_CustomStatusSwitch_Int, 0) == 1;
    }

    @Override // p64.f
    public boolean D() {
        return true;
    }

    @Override // p64.f
    public boolean E() {
        return false;
    }

    @Override // p64.f
    public boolean F() {
        return false;
    }

    @Override // p64.f
    public boolean G() {
        return false;
    }

    @Override // p64.f
    public boolean H() {
        return false;
    }

    @Override // p64.f
    public boolean I() {
        return false;
    }

    @Override // p64.f
    public boolean J() {
        return false;
    }

    @Override // p64.f
    public boolean K(String str) {
        if (x8.K0(str)) {
            return false;
        }
        String strE = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().e(new RepairerConfigTextStatusShowLuckyMoneyButtonIconId());
        kotlin.jvm.internal.o.d(strE);
        return vk5.d0.m(wk5.n0.c0(strE, new char[]{','}, false, 0, 6, null), str) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x006c A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #2 {all -> 0x0075, blocks: (B:117:0x0061, B:120:0x006c), top: B:179:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00a0 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #3 {all -> 0x00a9, blocks: (B:131:0x0095, B:134:0x00a0), top: B:181:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00d9 A[Catch: all -> 0x0105, TryCatch #1 {all -> 0x0105, blocks: (B:145:0x00cf, B:147:0x00d9, B:148:0x00df, B:150:0x00ef, B:155:0x00f9), top: B:178:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00df A[Catch: all -> 0x0105, TryCatch #1 {all -> 0x0105, blocks: (B:145:0x00cf, B:147:0x00d9, B:148:0x00df, B:150:0x00ef, B:155:0x00f9), top: B:178:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    @Override // p64.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L() {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.f0.L():void");
    }

    @Override // p64.f
    public void M() {
    }

    @Override // p64.f
    public void O(Integer num) {
        int i16 = 0;
        boolean z16 = rg0.j1.u().d().r(y2.USERINFO_TEXT_STATUS_LAST_CLIENT_VERSION_INT, 0) != lf.f366626g;
        boolean z17 = z16 || v55.c1.f378898a.i(v55.y.RepairerConfig_TextStatus_PullNewConfigSwitch_Int, 0) == 1;
        long j16 = z17 ? 0L : f325335e.f219301d;
        long j17 = z17 ? 0L : f325336f.f219378d;
        long j18 = z17 ? 0L : f325337g.f219203d;
        long j19 = z17 ? 0L : b().f219301d;
        if (num != null && num.intValue() == 1) {
            i16 = 5;
        } else if (z16) {
            i16 = 2;
        } else if (num != null && num.intValue() == 2) {
            i16 = 16;
        } else if (num != null && num.intValue() == 3) {
            i16 = 8;
        } else if (num != null && num.intValue() == 4) {
            i16 = 4;
        }
        m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "[reqNewestIconConfig] key:" + j16 + " coverAgendaKey:" + j17 + " keyValueConfigKey:" + j18 + " appbrandConfigKey:" + j19 + " flag:" + i16 + " isClientVersionChange:" + z16, null);
        rg0.j1.d().g(new t54.e(j16, Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Integer.valueOf(i16)));
    }

    @Override // p64.f
    public void P(ImageView imageView, String str, s44.d iconType, s44.b iconColor, b64.f fVar) {
        e64.g0 g0VarA;
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        if (i.a().I()) {
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        if (i.a().I()) {
            str = "1080";
        }
        k kVarW = W(imageView, str, iconType, iconColor, fVar, false);
        if (kVarW == null || (g0VarA = kVarW.a()) == null) {
            return;
        }
        kVarW.b(g0VarA.f219098p, g0.j(g0VarA));
    }

    @Override // p64.f
    public void R(long j16) {
        f325332b = Long.valueOf(j16);
        rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_COVER_AGENDA_LAST_CLICK_TIME_LONG, Long.valueOf(j16));
        m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "setCoverAgendaClickTime:  clickTime:" + j16, null);
    }

    @Override // p64.f
    public void S(String iconId) {
        kotlin.jvm.internal.o.g(iconId, "iconId");
        f325333c = iconId;
    }

    @Override // p64.f
    public void T(ImageView imageView, String str, s44.d iconType, s44.b iconColor, b64.f fVar, boolean z16, boolean z17) {
        e64.g0 g0VarA;
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        k kVarW = W(imageView, str, iconType, iconColor, fVar, z17);
        if (kVarW == null || (g0VarA = kVarW.a()) == null) {
            return;
        }
        kVarW.b(g0VarA.f219089d, g0.j(g0VarA));
    }

    public final void V(e64.o1 o1Var, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e64.r1 r1Var = (e64.r1) it.next();
            if (kotlin.jvm.internal.o.b(r1Var.f219324d.f219315d, str)) {
                r1Var.f219325e.add(o1Var);
            }
        }
    }

    public final k W(ImageView imageView, String str, s44.d dVar, s44.b bVar, b64.f fVar, boolean z16) {
        if ((str == null || wk5.n0.K(str)) || imageView == null) {
            return null;
        }
        return new k(imageView, j(str), dVar, bVar, fVar, z16);
    }

    public final e64.p1 X(LinkedList linkedList) {
        if (!(linkedList == null || linkedList.isEmpty())) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                e64.p1 p1Var = (e64.p1) it.next();
                String str = p1Var.f219302e;
                String str2 = p1Var.f219302e;
                if (str2 != null && str2.equals("weapp_panel")) {
                    return p1Var;
                }
            }
        }
        m2.s("MicroMsg.TextStatus.StatusIconHelperV2", "getAppBrandPanelConfig: can't find right config ,return curConfig. iconConfigs.size:%s", Integer.valueOf(linkedList.size()));
        return new e64.p1();
    }

    public final int Y(e64.k0 k0Var) {
        String str;
        int i16;
        LinkedList<e64.l0> linkedList = k0Var.f219204e;
        if (linkedList != null) {
            for (e64.l0 l0Var : linkedList) {
                if (l0Var.f219219d.equals("textstatus_post_explore_param_202207") || l0Var.f219219d.equals("textstatus_customtitle_expt_param_202208")) {
                    str = l0Var.f219219d + l0Var.f219220e;
                    break;
                }
            }
            str = null;
        } else {
            str = null;
        }
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1576802596:
                if (!str.equals("textstatus_customtitle_expt_param_202208fullscreen_title_icon")) {
                    return 0;
                }
                i16 = 6;
                break;
            case -1025813249:
                if (!str.equals("textstatus_post_explore_param_202207default")) {
                    return 0;
                }
                i16 = 5;
                break;
            case -682472626:
                if (!str.equals("textstatus_post_explore_param_202207expt_emoji_or_smiley")) {
                    return 0;
                }
                i16 = 3;
                break;
            case -231679503:
                if (!str.equals("textstatus_post_explore_param_202207expt_no_icon")) {
                    return 0;
                }
                i16 = 1;
                break;
            case 406916073:
                if (!str.equals("textstatus_post_explore_param_202207expt_legacy_icon")) {
                    return 0;
                }
                i16 = 2;
                break;
            case 622069136:
                if (!str.equals("textstatus_post_explore_param_202207expt_browse")) {
                    return 0;
                }
                i16 = 4;
                break;
            case 1136985625:
                if (!str.equals("textstatus_customtitle_expt_param_202208default")) {
                    return 0;
                }
                i16 = 8;
                break;
            case 1406151676:
                if (!str.equals("textstatus_customtitle_expt_param_202208fullscreen_title")) {
                    return 0;
                }
                i16 = 7;
                break;
            default:
                return 0;
        }
        return i16;
    }

    public final void Z(String url, di5.l callback) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (wk5.n0.K(url)) {
            callback.invoke(null);
            return;
        }
        fj0.d dVar = m54.e.f302734a;
        gj0.c cVarA = m54.e.f302734a.a(new m54.b(url));
        e0 e0Var = new e0(callback);
        cVarA.getClass();
        cVarA.f247285d = e0Var;
        cVarA.a();
    }

    @Override // p64.f
    public boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (!kotlin.jvm.internal.o.b(str, "userdefine")) {
            e64.o1 o1VarJ = f325331a.j(str);
            if (1 != (o1VarJ != null ? o1VarJ.f219282h : 0L)) {
                return false;
            }
        }
        return true;
    }

    @Override // p64.f
    public e64.p1 b() {
        return X(f325339i);
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x00cd  */
    @Override // p64.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c(e64.o0 r8, int r9, java.lang.String r10, int r11) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.f0.c(e64.o0, int, java.lang.String, int):java.lang.String");
    }

    @Override // p64.f
    public e64.p1 d() {
        return f325335e;
    }

    @Override // p64.f
    public String e() {
        String str;
        LinkedList linkedList;
        LinkedList<e64.y0> linkedList2;
        oh5.f0 f0Var;
        if (!i.a().D()) {
            m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "getCoverAgendaIconId: isTextStatusEditorDefault , return AgendaIconId is null ", null);
            return null;
        }
        long jA = kc.a() / 1000;
        e64.x0 x0Var = f325336f;
        if (x0Var == null || (linkedList2 = x0Var.f219379e) == null) {
            str = null;
        } else {
            str = null;
            for (e64.y0 y0Var : linkedList2) {
                if (y0Var.f219392e > jA || y0Var.f219393f < jA) {
                    m2.s("MicroMsg.TextStatus.StatusIconHelperV2", "getCoverAgendaIconId Out of time range : begin_time:" + y0Var.f219392e + " end_time:" + y0Var.f219393f + " nowTime:" + jA, null);
                } else {
                    m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "getCoverAgendaIconId: begin_time:" + y0Var.f219392e + " end_time:" + y0Var.f219393f + " nowTime:" + jA, null);
                    Long l16 = f325332b;
                    if (l16 != null) {
                        long jLongValue = l16.longValue();
                        if (jLongValue < y0Var.f219392e || jLongValue > y0Var.f219393f) {
                            str = y0Var.f219391d;
                            m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "getCoverAgendaIconId: lastAgendaClickTime:" + jLongValue, null);
                        } else {
                            m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "getCoverAgendaIconId: Has been clicked", null);
                        }
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        str = y0Var.f219391d;
                    }
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("getCoverAgendaIconId: nowTime:");
        sb6.append(jA);
        sb6.append(" lastAgendaClickTime:");
        sb6.append(f325332b);
        sb6.append(" coverAgenda.cover_icons.size:");
        e64.x0 x0Var2 = f325336f;
        sb6.append((x0Var2 == null || (linkedList = x0Var2.f219379e) == null) ? null : Integer.valueOf(linkedList.size()));
        sb6.append(" iconId:");
        sb6.append(str);
        m2.j("MicroMsg.TextStatus.StatusIconHelperV2", sb6.toString(), null);
        return str;
    }

    @Override // p64.f
    public String f() {
        String str = f325333c;
        f325333c = null;
        return str == null ? "" : str;
    }

    @Override // p64.f
    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a64.c(a3.f181960a.getString(R.string.jwg)));
        e64.p1 p1Var = f325335e;
        if (p1Var != null) {
            LinkedList linkedList = new LinkedList();
            Iterator it = p1Var.f219303f.iterator();
            while (it.hasNext()) {
                e64.q1 q1Var = (e64.q1) it.next();
                e64.r1 r1Var = new e64.r1();
                r1Var.f219324d = q1Var;
                linkedList.add(r1Var);
            }
            Iterator it5 = p1Var.f219304g.iterator();
            while (true) {
                boolean z16 = true;
                if (!it5.hasNext()) {
                    break;
                }
                e64.o1 o1Var = (e64.o1) it5.next();
                kotlin.jvm.internal.o.d(o1Var);
                e64.g0 g0VarE = g0.e(o1Var, true);
                String str = g0VarE != null ? g0VarE.f219095m : null;
                if (str != null && !wk5.n0.K(str)) {
                    z16 = false;
                }
                if (!z16) {
                    f325331a.V(o1Var, str, linkedList);
                }
            }
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                e64.r1 r1Var2 = (e64.r1) it6.next();
                if (r1Var2.f219325e.size() > 0) {
                    LinkedList icons = r1Var2.f219325e;
                    kotlin.jvm.internal.o.f(icons, "icons");
                    if (icons.size() > 1) {
                        ph5.g0.t(icons, new a0());
                    }
                    e64.q1 iconGroup = r1Var2.f219324d;
                    kotlin.jvm.internal.o.f(iconGroup, "iconGroup");
                    LinkedList iconGroupDescriptions = iconGroup.f219316e;
                    kotlin.jvm.internal.o.f(iconGroupDescriptions, "iconGroupDescriptions");
                    String strC = g0.c(iconGroupDescriptions);
                    if (strC == null) {
                        strC = "";
                    }
                    arrayList.add(new a64.b(strC));
                    Iterator it7 = icons.iterator();
                    while (it7.hasNext()) {
                        e64.o1 o1Var2 = (e64.o1) it7.next();
                        kotlin.jvm.internal.o.d(o1Var2);
                        arrayList.add(new a64.d(g0.b(o1Var2), o1Var2.f219278d));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // p64.f
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        if (!((ArrayList) r.f325408a.c()).isEmpty()) {
            arrayList.add(new a64.f());
        }
        e64.p1 p1Var = f325335e;
        if (p1Var != null) {
            LinkedList linkedList = new LinkedList();
            Iterator it = p1Var.f219303f.iterator();
            while (it.hasNext()) {
                e64.q1 q1Var = (e64.q1) it.next();
                e64.r1 r1Var = new e64.r1();
                r1Var.f219324d = q1Var;
                linkedList.add(r1Var);
            }
            Iterator it5 = p1Var.f219304g.iterator();
            while (it5.hasNext()) {
                e64.o1 o1Var = (e64.o1) it5.next();
                kotlin.jvm.internal.o.d(o1Var);
                e64.g0 g0VarE = g0.e(o1Var, true);
                String str = g0VarE != null ? g0VarE.f219095m : null;
                if (!(str == null || wk5.n0.K(str))) {
                    f325331a.V(o1Var, str, linkedList);
                }
            }
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                e64.r1 r1Var2 = (e64.r1) it6.next();
                if (r1Var2.f219325e.size() > 0) {
                    LinkedList icons = r1Var2.f219325e;
                    kotlin.jvm.internal.o.f(icons, "icons");
                    if (icons.size() > 1) {
                        ph5.g0.t(icons, new b0());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it7 = icons.iterator();
                    while (it7.hasNext()) {
                        e64.o1 o1Var2 = (e64.o1) it7.next();
                        if (!kotlin.jvm.internal.o.b(o1Var2.f219278d, "userdefine")) {
                            arrayList2.add(new a64.d(g0.b(o1Var2), o1Var2.f219278d));
                        }
                    }
                    e64.q1 iconGroup = r1Var2.f219324d;
                    kotlin.jvm.internal.o.f(iconGroup, "iconGroup");
                    LinkedList iconGroupDescriptions = iconGroup.f219316e;
                    kotlin.jvm.internal.o.f(iconGroupDescriptions, "iconGroupDescriptions");
                    String strC = g0.c(iconGroupDescriptions);
                    if (strC == null) {
                        strC = "";
                    }
                    arrayList.add(new a64.e(strC, arrayList2));
                }
            }
        }
        return arrayList;
    }

    @Override // p64.f
    public e64.o1 j(String str) {
        e64.o1 o1VarD = g0.d(f325335e, str);
        return o1VarD == null ? g0.d(b(), str) : o1VarD;
    }

    @Override // p64.f
    public ImageSpan k(View view, String str, s44.d iconType, s44.b iconColor, s44.c cVar, int i16, b64.f fVar) {
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        String str2 = i.a().J() ? "1080" : str;
        int i17 = 0;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setBounds(0, 0, 0, 0);
        int i18 = cVar == null ? -1 : z.f325516a[cVar.ordinal()];
        if (i18 != 1 && i18 != 2 && i18 != 3 && i18 != 4) {
            int i19 = u0.f325454s;
            i17 = u0.f325454s;
        }
        return new u0(view, colorDrawable, str2, 1, fVar, cVar, iconType, iconColor, i16, i17);
    }

    @Override // p64.f
    public String l(String str) {
        e64.o1 o1VarJ = j(str);
        return o1VarJ != null ? g0.b(o1VarJ) : "";
    }

    @Override // p64.f
    public String m(e64.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        String str = o0Var.f219268i;
        if (str == null || str.length() == 0) {
            return l(o0Var.f219264e);
        }
        String str2 = o0Var.f219268i;
        kotlin.jvm.internal.o.d(str2);
        return str2;
    }

    @Override // p64.f
    public String n(String str) {
        b64.f fVarM = r44.f0.f341985a.M(str);
        return m(fVarM != null ? ja0.i0.x(fVarM, false, 1, null) : null);
    }

    @Override // p64.f
    public long o() {
        return f325335e.f219301d;
    }

    @Override // p64.f
    public e64.k0 p() {
        return f325337g;
    }

    @Override // p64.f
    public void q(e64.e1 rsp) {
        kotlin.jvm.internal.o.g(rsp, "rsp");
        e64.x0 cover_agenda = rsp.f219075e;
        if (cover_agenda == null) {
            m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "handleCoverAgendaResult nochange", null);
            return;
        }
        kotlin.jvm.internal.o.f(cover_agenda, "cover_agenda");
        f325336f = cover_agenda;
        StringBuilder sb6 = new StringBuilder("handleCoverAgendaResult:");
        LinkedList linkedList = f325336f.f219379e;
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        sb6.append(' ');
        m2.j("MicroMsg.TextStatus.StatusIconHelperV2", sb6.toString(), null);
        w6.S(n.i(n.f325388a, null, 1, null), f325336f.toByteArray());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0018  */
    @Override // p64.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(e64.e1 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "rsp"
            kotlin.jvm.internal.o.g(r10, r0)
            java.util.LinkedList r10 = r10.f219077g
            r0 = 0
            r1 = 1
            if (r10 == 0) goto L15
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L13
            goto L15
        L13:
            r2 = r0
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L1a
        L18:
            r2 = r0
            goto L30
        L1a:
            e64.p1 r2 = r9.X(r10)
            java.util.LinkedList r3 = r2.f219303f
            int r3 = r3.size()
            if (r3 == 0) goto L18
            java.util.LinkedList r2 = r2.f219304g
            int r2 = r2.size()
            if (r2 != 0) goto L2f
            goto L18
        L2f:
            r2 = r1
        L30:
            java.lang.String r3 = "MicroMsg.TextStatus.StatusIconHelperV2"
            r4 = 0
            if (r2 != 0) goto L3b
            java.lang.String r10 = "handleIconConfigListResult nochange"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
            return
        L3b:
            java.lang.String r2 = "icon_configs"
            kotlin.jvm.internal.o.f(r10, r2)
            p64.f0.f325339i = r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "handleIconConfigListResult:"
            r10.<init>(r2)
            java.util.LinkedList r2 = p64.f0.f325339i
            int r2 = r2.size()
            r10.append(r2)
            r2 = 32
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
            java.util.LinkedList r10 = p64.f0.f325339i
            if (r10 == 0) goto L6b
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L69
            goto L6b
        L69:
            r10 = r0
            goto L6c
        L6b:
            r10 = r1
        L6c:
            if (r10 != 0) goto Lc2
            java.util.LinkedList r10 = p64.f0.f325339i
            java.util.Iterator r10 = r10.iterator()
            java.lang.String r2 = ""
        L76:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto Lb1
            java.lang.Object r5 = r10.next()
            e64.p1 r5 = (e64.p1) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = "index:"
            r6.append(r2)
            r6.append(r0)
            java.lang.String r2 = " , key:"
            r6.append(r2)
            long r7 = r5.f219301d
            r6.append(r7)
            java.lang.String r2 = " , configId:"
            r6.append(r2)
            java.lang.String r2 = r5.f219302e
            r6.append(r2)
            java.lang.String r2 = " .    "
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            int r0 = r0 + r1
            goto L76
        Lb1:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "handleIconConfigListResult: "
            r10.<init>(r0)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
        Lc2:
            e64.m r10 = new e64.m
            r10.<init>()
            java.util.LinkedList r0 = p64.f0.f325339i
            r10.f219224d = r0
            p64.n r0 = p64.n.f325388a
            java.lang.String r0 = p64.n.d(r0, r4, r1, r4)
            byte[] r10 = r10.toByteArray()
            com.tencent.mm.vfs.w6.S(r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.f0.r(e64.e1):void");
    }

    @Override // p64.f
    public void s(e64.e1 rsp) {
        kotlin.jvm.internal.o.g(rsp, "rsp");
        e64.p1 p1Var = rsp.f219074d;
        if (p1Var == null || p1Var.f219303f.size() == 0 || rsp.f219074d.f219304g.size() == 0) {
            m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "handleIconConfigResult nochange", null);
            return;
        }
        long j16 = f325335e.f219301d;
        e64.p1 icon_config = rsp.f219074d;
        long j17 = icon_config.f219301d;
        kotlin.jvm.internal.o.f(icon_config, "icon_config");
        f325335e = icon_config;
        boolean z16 = true;
        int iS = w6.S(n.e(n.f325388a, null, 1, null), icon_config.toByteArray());
        StringBuilder sb6 = new StringBuilder("res:");
        sb6.append(iS);
        sb6.append(" icon_configs.isNullOrEmpty():");
        LinkedList linkedList = rsp.f219077g;
        if (linkedList != null && !linkedList.isEmpty()) {
            z16 = false;
        }
        sb6.append(z16);
        sb6.append(" handleIconConfigResult:");
        e64.p1 icon_config2 = rsp.f219074d;
        kotlin.jvm.internal.o.f(icon_config2, "icon_config");
        sb6.append(g0.l(icon_config2));
        sb6.append(' ');
        m2.j("MicroMsg.TextStatus.StatusIconHelperV2", sb6.toString(), null);
        if (iS == 0) {
            rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_REQ_ICON_CONFIG_LONG, Long.valueOf(kc.a()));
            rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_LAST_CLIENT_VERSION_INT, Integer.valueOf(lf.f366626g));
        }
        StatusIconConfigUpdateEvent statusIconConfigUpdateEvent = new StatusIconConfigUpdateEvent();
        Long lValueOf = Long.valueOf(j16);
        ux uxVar = statusIconConfigUpdateEvent.f52206g;
        uxVar.f214301a = lValueOf;
        uxVar.f214302b = Long.valueOf(j17);
        statusIconConfigUpdateEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e6  */
    @Override // p64.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean t(e64.e1 r10, t54.e r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.f0.t(e64.e1, t54.e):boolean");
    }

    @Override // p64.f
    public void u() {
        e64.k0 k0Var;
        e64.p1 p1Var;
        Object[] objArr = new Object[2];
        e64.e1 e1Var = f325334d;
        Object objValueOf = "";
        objArr[0] = (e1Var == null || (p1Var = e1Var.f219074d) == null) ? "" : Long.valueOf(p1Var.f219301d);
        e64.e1 e1Var2 = f325334d;
        if (e1Var2 != null && (k0Var = e1Var2.f219076f) != null) {
            objValueOf = Long.valueOf(k0Var.f219203d);
        }
        objArr[1] = objValueOf;
        m2.j("MicroMsg.TextStatus.StatusIconHelperV2", "lastRsp: icon_config.key: %s  key_value_config?.key:%s", objArr);
        e64.e1 e1Var3 = f325334d;
        if (e1Var3 != null) {
            ah0.v.N("TextStatusThread", new c0(e1Var3));
        }
    }

    @Override // p64.f
    public boolean v() {
        return true;
    }

    @Override // p64.f
    public boolean w() {
        return false;
    }

    @Override // p64.f
    public boolean x() {
        return true;
    }

    @Override // p64.f
    public boolean y() {
        return false;
    }

    @Override // p64.f
    public boolean z(String str) {
        if (str == null || wk5.n0.K(str)) {
            return false;
        }
        e64.o1 o1VarJ = j(str);
        return (o1VarJ != null ? g0.e(o1VarJ, false) : null) != null;
    }
}
