package p64;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import nt0.kc;

/* loaded from: classes10.dex */
public final class y extends f {

    /* renamed from: c, reason: collision with root package name */
    public static v f325506c;

    /* renamed from: a, reason: collision with root package name */
    public static final y f325504a = new y();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f325505b = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final Map f325507d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final Map f325508e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final Map f325509f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f325510g = {"zh_CN", "en", "zh_HK", "zh_TW"};

    @Override // p64.f
    public boolean A(b64.f fVar) {
        return true;
    }

    @Override // p64.f
    public boolean B() {
        return false;
    }

    @Override // p64.f
    public boolean C() {
        return false;
    }

    @Override // p64.f
    public boolean D() {
        return false;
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
        return false;
    }

    @Override // p64.f
    public void L() throws Throwable {
        i.f325344b.alive();
        i.f325345c.alive();
        long jC = kc.c();
        String str = vj0.b.e() + "textstatus/icon";
        if (!w6.k(str)) {
            w6.v(str);
        }
        int iV = V(str);
        byte[] bArrO = w6.O("assets:///text_status_res/TextStatus.zip", 0, -1);
        r6 r6Var = new r6(a3.f181960a.getCacheDir(), "TextStatus");
        w6.v(r6Var.o());
        r6 r6Var2 = new r6(r6Var, "asset.zip");
        if (r6Var2.m()) {
            r6Var2.l();
        }
        w6.S(r6Var2.o(), bArrO);
        String strO = r6Var2.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        int iX = X(strO);
        if (iX > iV) {
            ql3.f.INSTANCE.idkeyStat(1629L, 14L, 1L, false);
            String strO2 = r6Var2.o();
            kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
            Z(strO2, iX);
        } else {
            ql3.f.INSTANCE.idkeyStat(1629L, 15L, 1L, false);
            Y();
            m2.j("MicroMsg.TextStatus.StatusIconHelper", "initTextStatusResource no need to updateVersion currentVersion:" + iV + " assetVersion:" + iX, null);
        }
        r6Var2.l();
        m2.j("MicroMsg.TextStatus.StatusIconHelper", "initTextStatusResource cost:" + (kc.c() - jC), null);
    }

    @Override // p64.f
    public void M() {
        i.f325344b.dead();
        i.f325345c.dead();
    }

    @Override // p64.f
    public void O(Integer num) {
    }

    @Override // p64.f
    public void P(ImageView imageView, String str, s44.d iconType, s44.b iconColor, b64.f fVar) {
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
    }

    @Override // p64.f
    public void R(long j16) {
    }

    @Override // p64.f
    public void S(String iconId) {
        kotlin.jvm.internal.o.g(iconId, "iconId");
    }

    @Override // p64.f
    public void T(ImageView imageView, String str, s44.d iconType, s44.b iconColor, b64.f fVar, boolean z16, boolean z17) throws Throwable {
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        Drawable drawableW = W(str, s44.d.FILLED, s44.b.DEFAULT);
        if (imageView != null) {
            imageView.setImageDrawable(drawableW);
        }
    }

    public final int V(String folderPath) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(folderPath, "folderPath");
        String strConcat = folderPath.concat("/TextStateIconConfig.xml");
        if (!w6.k(strConcat)) {
            StringBuilder sb6 = new StringBuilder("getFolderResVersion fail not exist configPath:");
            sb6.append(folderPath);
            sb6.append(' ');
            Iterable iterableT = w6.t(folderPath, false);
            if (iterableT != null) {
                arrayList = new ArrayList(ph5.d0.q(iterableT, 10));
                Iterator it = iterableT.iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.tencent.mm.vfs.x1) it.next()).f199918b);
                }
            } else {
                arrayList = null;
            }
            sb6.append(arrayList);
            m2.j("MicroMsg.TextStatus.StatusIconHelper", sb6.toString(), null);
            return -1;
        }
        Map mapC = da.c(w6.N(new r6(strConcat).o()), "textStateResource", "");
        if (mapC != null) {
            int iD1 = x8.D1((String) mapC.get(".textStateResource.version"), 0);
            m2.j("MicroMsg.TextStatus.StatusIconHelper", "getFolderResVersion unzipVersion " + iD1, null);
            return iD1;
        }
        StringBuilder sb7 = new StringBuilder("getFolderResVersion fail xmlMap is null:");
        sb7.append(folderPath);
        sb7.append(' ');
        Iterable iterableT2 = w6.t(folderPath, false);
        if (iterableT2 != null) {
            arrayList2 = new ArrayList(ph5.d0.q(iterableT2, 10));
            Iterator it5 = iterableT2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((com.tencent.mm.vfs.x1) it5.next()).f199918b);
            }
        } else {
            arrayList2 = null;
        }
        sb7.append(arrayList2);
        m2.j("MicroMsg.TextStatus.StatusIconHelper", sb7.toString(), null);
        return -1;
    }

    public final Drawable W(String str, s44.d iconType, s44.b iconColor) throws Throwable {
        oh5.f0 f0Var;
        String str2;
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        if (str != null) {
            String str3 = str.length() > 0 ? str : null;
            if (str3 != null) {
                HashMap map = f325505b;
                u uVar = (u) map.get(str3);
                if (uVar != null) {
                    long j16 = uVar.f325447b;
                    if (j16 < 0) {
                        j16 = 0;
                    }
                    long jE = kc.e();
                    if (!(j16 <= jE && jE <= Database.DictDefaultMatchValue)) {
                        return null;
                    }
                    str2 = uVar.f325446a;
                    for (x xVar : uVar.f325453h.f325474a) {
                        long j17 = xVar.f325478b;
                        long j18 = j17 < 0 ? 0L : j17;
                        long j19 = xVar.f325479c;
                        if (j19 <= 0 || j19 <= j17) {
                            j19 = Database.DictDefaultMatchValue;
                        }
                        long jE2 = kc.e();
                        if (j18 <= jE2 && jE2 <= j19) {
                            str2 = str2 + '_' + xVar.f325477a;
                        }
                    }
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                    str2 = str3;
                }
                if (f0Var == null) {
                    return null;
                }
                y yVar = f325504a;
                u uVar2 = (u) map.get(str3);
                boolean zD0 = x8.D0(uVar2 != null ? uVar2.f325449d : null, "1");
                s44.d dVar = s44.d.READ;
                s44.d dVar2 = (zD0 && iconColor == s44.b.GREY) ? dVar : iconType;
                int iOrdinal = dVar2.ordinal();
                Map map2 = f325508e;
                Map map3 = f325509f;
                Map map4 = f325507d;
                Bitmap bitmapF = iOrdinal != 0 ? iOrdinal != 2 ? (Bitmap) ((LinkedHashMap) map2).get(str2) : (Bitmap) ((LinkedHashMap) map3).get(str2) : (Bitmap) ((LinkedHashMap) map4).get(str2);
                if (bitmapF == null || bitmapF.isRecycled()) {
                    String str4 = vj0.b.e() + "textstatus/icon";
                    if (!w6.k(str4)) {
                        w6.v(str4);
                    }
                    r6 r6Var = new r6(z7.a(String.valueOf(str4)));
                    if (!TextUtils.isEmpty(str2) && r6Var.m()) {
                        int iOrdinal2 = dVar2.ordinal();
                        bitmapF = com.tencent.mm.sdk.platformtools.x.F(new r6(r6Var, str2 + (iOrdinal2 != 1 ? iOrdinal2 != 2 ? "_filled" : "_read" : "_outlined") + ".png").o(), null);
                        if (bitmapF != null) {
                            bitmapF.setDensity(km.f31538e);
                            if (dVar2 == s44.d.FILLED) {
                                map4.put(str2, bitmapF);
                            } else if (dVar2 == dVar) {
                                map3.put(str2, bitmapF);
                            } else {
                                map2.put(str2, bitmapF);
                            }
                        }
                    }
                } else {
                    m2.j("MicroMsg.TextStatus.StatusIconHelper", "cache icon " + str2, null);
                }
                if (bitmapF == null) {
                    return null;
                }
                u uVar3 = (u) map.get(str3);
                return yVar.i(bitmapF, x8.D0(uVar3 != null ? uVar3.f325449d : null, "1"), iconType, iconColor);
            }
        }
        return null;
    }

    public final int X(String filePath) throws Throwable {
        int iV;
        kotlin.jvm.internal.o.g(filePath, "filePath");
        r6 r6Var = new r6(a3.f181960a.getCacheDir(), "TextStatus/temp");
        if (r6Var.m()) {
            w6.f(r6Var.o());
        }
        w6.v(r6Var.o());
        int iR = w6.R(filePath, r6Var.o());
        if (iR == 0) {
            String strO = r6Var.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            iV = V(strO);
        } else {
            m2.j("MicroMsg.TextStatus.StatusIconHelper", "getZipVersion unzip fail " + iR + ' ' + filePath, null);
            iV = -1;
        }
        w6.f(r6Var.o());
        return iV;
    }

    public final void Y() {
        if (i.f325343a) {
            f325505b.clear();
            ((LinkedHashMap) f325507d).clear();
            ((LinkedHashMap) f325508e).clear();
            ((LinkedHashMap) f325509f).clear();
            StringBuilder sb6 = new StringBuilder();
            String str = vj0.b.e() + "textstatus/icon";
            if (!w6.k(str)) {
                w6.v(str);
            }
            sb6.append(str);
            sb6.append("/TextStateIconConfig.xml");
            String string = sb6.toString();
            if (!w6.k(string)) {
                m2.j("MicroMsg.TextStatus.StatusIconHelper", "initTextStatusResItem fail config path not exist " + string, null);
                ql3.f.INSTANCE.idkeyStat(1629L, 7L, 1L, false);
                return;
            }
            Map mapC = da.c(w6.N(new r6(string).o()), "textStateResource", "");
            if (mapC != null) {
                v vVar = new v(mapC);
                for (u uVar : vVar.f325471c) {
                    if (uVar.f325450e == 1) {
                        String strV = rg0.j1.u().d().v(y2.USERINFO_TEXT_STATUS_RESIDENT_CONFIG_STRING, "");
                        String str2 = "<" + uVar.f325446a + ":1>";
                        kotlin.jvm.internal.o.d(strV);
                        if (wk5.n0.y(strV, str2, false) && uVar.b()) {
                            Iterator it = vVar.f325470b.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    t tVar = (t) it.next();
                                    if (kotlin.jvm.internal.o.b(tVar.f325438a, uVar.f325451f)) {
                                        ((LinkedList) tVar.f325439b).add(uVar);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                f325506c = vVar;
            }
            StringBuilder sb7 = new StringBuilder("initTextStatusResItem version:");
            v vVar2 = f325506c;
            sb7.append(vVar2 != null ? vVar2.f325469a : -1);
            m2.j("MicroMsg.TextStatus.StatusIconHelper", sb7.toString(), null);
            ql3.f.INSTANCE.idkeyStat(1629L, 8L, 1L, false);
        }
    }

    public final void Z(String filePath, int i16) throws Throwable {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        String str = vj0.b.e() + "textstatus/icon";
        if (!w6.k(str)) {
            w6.v(str);
        }
        w6.f(str);
        if (!w6.k(str)) {
            w6.v(str);
        }
        int iR = w6.R(filePath, str);
        StringBuilder sb6 = new StringBuilder("replaceTextStatusResource updateVersion currentVersion:");
        v vVar = f325506c;
        sb6.append(vVar != null ? Integer.valueOf(vVar.f325469a) : null);
        sb6.append(" updateVersion:");
        sb6.append(i16);
        sb6.append(" unzipRet:");
        sb6.append(iR);
        m2.j("MicroMsg.TextStatus.StatusIconHelper", sb6.toString(), null);
        if (iR != 0) {
            ql3.f.INSTANCE.idkeyStat(1629L, 13L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1629L, 12L, 1L, false);
            Y();
        }
    }

    @Override // p64.f
    public boolean a(String str) {
        return false;
    }

    public final void a0(Map valuesMap, Map xmlMap, String prefix) {
        kotlin.jvm.internal.o.g(valuesMap, "valuesMap");
        kotlin.jvm.internal.o.g(xmlMap, "xmlMap");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        for (String str : f325510g) {
            String str2 = (String) xmlMap.get(prefix + '.' + str);
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            String strZ1 = x8.z1(str2, "");
            kotlin.jvm.internal.o.f(strZ1, "safeFormatString(...)");
            valuesMap.put(str, strZ1);
        }
    }

    @Override // p64.f
    public e64.p1 b() {
        return new e64.p1();
    }

    public final void b0(String filePath) throws Throwable {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j("MicroMsg.TextStatus.StatusIconHelper", "updateTextStatusResource " + filePath + ' ' + w6.l(filePath), null);
        int iX = X(filePath);
        v vVar = f325506c;
        if ((vVar != null ? vVar.f325469a : -1) < iX) {
            ql3.f.INSTANCE.idkeyStat(1629L, 10L, 1L, false);
            Z(filePath, iX);
        } else {
            ql3.f.INSTANCE.idkeyStat(1629L, 11L, 1L, false);
            m2.j("MicroMsg.TextStatus.StatusIconHelper", "updateTextStatusResource no need to updateVersion currentVersion:-1 updateVersion:" + iX, null);
        }
    }

    @Override // p64.f
    public String c(e64.o0 o0Var, int i16, String name, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(name, "name");
        if (i17 == 1) {
            String string = a3.f181960a.getResources().getString(R.string.jvt, Integer.valueOf(i16), name);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (i17 != 2) {
            return "";
        }
        String string2 = a3.f181960a.getResources().getString(R.string.jvs, Integer.valueOf(i16), name);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    @Override // p64.f
    public e64.p1 d() {
        return new e64.p1();
    }

    @Override // p64.f
    public String e() {
        return null;
    }

    @Override // p64.f
    public String f() {
        return "";
    }

    @Override // p64.f
    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a64.c(a3.f181960a.getString(R.string.jwg)));
        v vVar = f325506c;
        if (vVar != null) {
            for (t tVar : vVar.f325470b) {
                LinkedList linkedList = new LinkedList();
                for (u uVar : tVar.f325439b) {
                    if (uVar.b()) {
                        linkedList.add(uVar);
                    }
                }
                if (linkedList.size() > 0) {
                    String strF = k2.f(a3.f181960a);
                    HashMap map = (HashMap) tVar.f325440c;
                    String str = (String) map.get(strF);
                    boolean z16 = false;
                    if (str != null) {
                        if (str.length() > 0) {
                            z16 = true;
                        }
                    }
                    if (!z16) {
                        str = (String) map.get("en");
                    }
                    arrayList.add(new a64.b(str));
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        u uVar2 = (u) it.next();
                        arrayList.add(new a64.d(uVar2.a(), uVar2.f325446a));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // p64.f
    public ArrayList h() {
        return new ArrayList();
    }

    @Override // p64.f
    public e64.o1 j(String str) {
        return null;
    }

    @Override // p64.f
    public ImageSpan k(View view, String str, s44.d iconType, s44.b iconColor, s44.c cVar, int i16, b64.f fVar) throws Throwable {
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        Drawable drawableW = W(str, iconType, iconColor);
        if (drawableW == null) {
            return null;
        }
        drawableW.setBounds(0, 0, i16, i16);
        return new r0(drawableW, 1, fVar, cVar);
    }

    @Override // p64.f
    public String l(String str) {
        String strA;
        u uVar = (u) f325505b.get(str);
        return (uVar == null || (strA = uVar.a()) == null) ? "" : strA;
    }

    @Override // p64.f
    public String m(e64.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        if (!kotlin.jvm.internal.o.b(o0Var.f219264e, "userdefine")) {
            return l(o0Var.f219264e);
        }
        String str = o0Var.f219268i;
        return str == null ? "" : str;
    }

    @Override // p64.f
    public String n(String str) {
        b64.f fVarM = r44.f0.f341985a.M(str);
        return m(fVarM != null ? ja0.i0.x(fVarM, false, 1, null) : null);
    }

    @Override // p64.f
    public long o() {
        return f325506c != null ? r0.f325469a : -1;
    }

    @Override // p64.f
    public e64.k0 p() {
        return new e64.k0();
    }

    @Override // p64.f
    public void q(e64.e1 rsp) {
        kotlin.jvm.internal.o.g(rsp, "rsp");
    }

    @Override // p64.f
    public void r(e64.e1 rsp) {
        kotlin.jvm.internal.o.g(rsp, "rsp");
    }

    @Override // p64.f
    public void s(e64.e1 rsp) {
        kotlin.jvm.internal.o.g(rsp, "rsp");
    }

    @Override // p64.f
    public boolean t(e64.e1 rsp, t54.e eVar) {
        kotlin.jvm.internal.o.g(rsp, "rsp");
        return false;
    }

    @Override // p64.f
    public void u() {
    }

    @Override // p64.f
    public boolean v() {
        return false;
    }

    @Override // p64.f
    public boolean w() {
        return false;
    }

    @Override // p64.f
    public boolean x() {
        return false;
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
        u uVar = (u) f325505b.get(str);
        return uVar != null && uVar.b();
    }
}
