package dl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.h2;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import rg0.j1;
import wq4.nd2;
import wq4.od2;
import wq4.pd2;
import wq4.qy4;
import wq4.ry4;
import wq4.xd2;
import wq4.yd2;

/* loaded from: classes2.dex */
public final class c0 {

    /* renamed from: a */
    public static final c0 f214813a = new c0();

    /* renamed from: b */
    public static final HashMap f214814b = new HashMap();

    /* renamed from: c */
    public static LinkedList f214815c = new LinkedList();

    /* renamed from: d */
    public static LinkedList f214816d = new LinkedList();

    /* renamed from: e */
    public static LinkedList f214817e = new LinkedList();

    /* renamed from: f */
    public static final HashMap f214818f = new HashMap();

    /* renamed from: g */
    public static yd2 f214819g = new yd2();

    static {
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_OBJECT_WORDING_CONFIG_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        try {
            f214819g.parseFrom(x8.h((String) objM));
        } catch (Exception e16) {
            m2.m("safeParser", "", e16);
        }
        f214813a.i("ConfigStorage", f214819g, false, Boolean.FALSE);
    }

    public final nd2 a(String key) {
        Object next;
        kotlin.jvm.internal.o.g(key, "key");
        Iterator it = f214815c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((nd2) next).getString(3), key)) {
                break;
            }
        }
        return (nd2) next;
    }

    public final nd2 b(int i16) {
        Object next;
        Iterator it = f214815c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((nd2) next).getInteger(0) == i16) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        return (nd2) next;
    }

    public final pd2 c(String key) {
        Object next;
        kotlin.jvm.internal.o.g(key, "key");
        Iterator it = f214816d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((pd2) next).getString(0), key)) {
                break;
            }
        }
        return (pd2) next;
    }

    public final String d(String key) {
        Object next;
        kotlin.jvm.internal.o.g(key, "key");
        Iterator it = f214817e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((od2) next).getString(4), key)) {
                break;
            }
        }
        od2 od2Var = (od2) next;
        if (od2Var == null) {
            return null;
        }
        int integer = od2Var.getInteger(1);
        String string = integer != 1 ? integer != 2 ? null : od2Var.getString(3) : od2Var.getString(2);
        if (x8.K0(string)) {
            return null;
        }
        return string;
    }

    public final xd2 e(int i16) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118957b2).getValue()).p()).intValue() == 1) {
            i16 = 1;
        }
        return (xd2) f214814b.get(Integer.valueOf(i16));
    }

    public final qy4 f(String appid) {
        kotlin.jvm.internal.o.g(appid, "appid");
        return (qy4) f214818f.get(appid);
    }

    public final String g() {
        String strD = f214813a.d("FinderObjectDynamicItemKey_FinderFav");
        if (strD != null) {
            return strD;
        }
        String string = a3.f181960a.getString(R.string.f5u);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void h(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        p1 p1Var = p1.f319052a;
        p1Var.e().b(new z3(str, f40.f119621e), p1Var.h(o1.f319025d));
    }

    public final void i(String source, yd2 infoList, boolean z16, Boolean bool) {
        LinkedList<qy4> list;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(infoList, "infoList");
        StringBuilder sb6 = new StringBuilder("resetConfig: source=");
        sb6.append(source);
        sb6.append(", needUpdateMemory=");
        sb6.append(z16);
        sb6.append(", needRefreshStorage=");
        sb6.append(bool);
        sb6.append(", objectExtInfoListSize=");
        int i16 = 0;
        sb6.append(infoList.getList(0).size());
        sb6.append(", imagesSize=");
        int i17 = 5;
        sb6.append(infoList.getList(5).size());
        sb6.append(", wordsSize=");
        sb6.append(infoList.getList(6).size());
        Object[] objArr = null;
        m2.j("FinderObjectWordingConfig", sb6.toString(), null);
        HashMap map = f214814b;
        map.clear();
        LinkedList<xd2> list2 = infoList.getList(0);
        c0 c0Var = f214813a;
        int i18 = 7;
        if (list2 != null) {
            for (xd2 xd2Var : list2) {
                StringBuilder sb7 = new StringBuilder("resetConfig: source=");
                sb7.append(source);
                sb7.append(", objectExtInfo=");
                kotlin.jvm.internal.o.d(xd2Var);
                sb7.append(ah0.b0.g(xd2Var));
                m2.j("FinderObjectWordingConfig", sb7.toString(), objArr);
                map.put(Integer.valueOf(xd2Var.getInteger(i16)), xd2Var);
                p1 p1Var = p1.f319052a;
                fj0.d dVarE = p1Var.e();
                String string = xd2Var.getString(i18);
                f40 f40Var = f40.f119621e;
                z3 z3Var = new z3(string, f40Var);
                o1 o1Var = o1.C;
                dVarE.b(z3Var, p1Var.h(o1Var));
                p1Var.e().b(new z3(xd2Var.getString(8), f40Var), p1Var.h(o1Var));
                p1Var.e().b(new z3(xd2Var.getString(9), f40Var), p1Var.h(o1Var));
                p1Var.e().b(new z3(xd2Var.getString(10), f40Var), p1Var.h(o1Var));
                map = map;
                i16 = 0;
                i17 = 5;
                i18 = 7;
                objArr = null;
            }
        }
        LinkedList<nd2> list3 = infoList.getList(i17);
        kotlin.jvm.internal.o.f(list3, "getImages(...)");
        for (nd2 nd2Var : list3) {
            StringBuilder sb8 = new StringBuilder("resetConfig: source=");
            sb8.append(source);
            sb8.append(", image=");
            kotlin.jvm.internal.o.d(nd2Var);
            sb8.append(ah0.b0.g(nd2Var));
            m2.j("FinderObjectWordingConfig", sb8.toString(), null);
        }
        LinkedList<od2> list4 = infoList.getList(6);
        kotlin.jvm.internal.o.f(list4, "getWords(...)");
        for (od2 od2Var : list4) {
            StringBuilder sb9 = new StringBuilder("resetConfig: source=");
            sb9.append(source);
            sb9.append(", word=");
            kotlin.jvm.internal.o.d(od2Var);
            sb9.append(ah0.b0.g(od2Var));
            m2.j("FinderObjectWordingConfig", sb9.toString(), null);
        }
        LinkedList<nd2> list5 = infoList.getList(5);
        if (list5 == null) {
            list5 = new LinkedList();
        }
        f214815c = list5;
        for (nd2 nd2Var2 : list5) {
            if (oj.C()) {
                c0Var.h(nd2Var2.getString(2));
            } else {
                c0Var.h(nd2Var2.getString(1));
            }
        }
        LinkedList list6 = infoList.getList(6);
        if (list6 == null) {
            list6 = new LinkedList();
        }
        f214817e = list6;
        LinkedList list7 = infoList.getList(7);
        if (list7 == null) {
            list7 = new LinkedList();
        }
        f214816d = list7;
        kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new a0(null), 2, null);
        HashMap map2 = f214818f;
        map2.clear();
        if (((Number) ((o32.g) ((oh5.n) a20.f119089k0).getValue()).p()).intValue() == 1) {
            qy4 qy4Var = new qy4();
            qy4Var.set(8, "https://miaojian.weixin.qq.com/download/apps?channel=1104");
            qy4Var.set(9, "com.tencent.phoenix");
            qy4Var.set(7, "miaojian://createVideo?scene=channels&from=channels-samestyle&miaojianExtInfo=");
            qy4Var.set(10, "A24DC0755072F64C480DC06DCD3412BF");
            qy4Var.set(6, "https://apps.apple.com/app/apple-store/id1530922601?pt=69276&ct=channels1&mt=8");
            qy4Var.set(2, null);
            qy4Var.set(1, "http://dldir1v6.qq.com/weixin/checkresupdate/outlined_miaojian_658e3fe317814fc8a1c209e9a5937e01.png");
            qy4Var.set(0, "\u79d2\u526a\u505a\u540c\u6b3e");
            qy4Var.set(3, 0);
            qy4Var.set(5, "https://v.vuevideo.net/vfromwx/createvideo?scene=channels");
            qy4Var.set(4, "ConstantsProtocal.MAAS_APPID");
            qy4Var.set(11, "http://dldir1v6.qq.com/weixin/checkresupdate/outlined_miaojian_dark_6b87f03b481440249680c17b73dac97b.png");
            map2.put("wxa5e0de08d96cc09d", qy4Var);
        }
        ry4 ry4Var = (ry4) infoList.getCustom(4);
        if (ry4Var != null && (list = ry4Var.getList(0)) != null) {
            for (qy4 qy4Var2 : list) {
                StringBuilder sb10 = new StringBuilder("resetConfig: source=");
                sb10.append(source);
                sb10.append(", sheet=");
                kotlin.jvm.internal.o.d(qy4Var2);
                sb10.append(ah0.b0.g(qy4Var2));
                m2.j("FinderObjectWordingConfig", sb10.toString(), null);
                String string2 = qy4Var2.getString(4);
                if (!(string2 == null || string2.length() == 0)) {
                    map2.put(string2, qy4Var2);
                    c0Var.h(qy4Var2.getString(1));
                    c0Var.h(qy4Var2.getString(11));
                }
            }
        }
        if (z16) {
            f214819g = infoList;
        }
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            ah0.v.N("FinderObjectWordingConfig", new b0(infoList));
        }
    }
}
