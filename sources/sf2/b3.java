package sf2;

import android.os.Message;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.q72;
import wq4.w74;

/* loaded from: classes2.dex */
public final class b3 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public static final b3 f355272d = new b3();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) throws Throwable {
        int i16;
        Iterator it5;
        Object[] objArr;
        oh5.f0 f0Var;
        Object[] objArr2;
        oh5.f0 f0Var2;
        x5 x5Var;
        kotlin.jvm.internal.o.g(it, "it");
        int i17 = it.what;
        int i18 = 3;
        int i19 = 1;
        if (i17 == 0) {
            Object obj = it.obj;
            if (obj instanceof LinkedList) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.LinkedList<com.tencent.mm.protocal.protobuf.MarkReadStat>");
                Iterator it6 = ((LinkedList) obj).iterator();
                int i26 = 0;
                while (it6.hasNext()) {
                    w74 w74Var = (w74) it6.next();
                    c3 c3Var = c3.f355288d;
                    int integer = w74Var.getInteger(i19);
                    long j16 = w74Var.getLong(0);
                    int integer2 = w74Var.getInteger(11);
                    long j17 = w74Var.getLong(14);
                    Iterator it7 = c3.f355290f.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            i16 = 0;
                            break;
                        }
                        w74 w74Var2 = (w74) it7.next();
                        if (w74Var2.getInteger(i19) == integer && w74Var2.getLong(0) == j16 && w74Var2.getInteger(11) == integer2 && w74Var2.getLong(14) == j17) {
                            i16 = i19;
                            break;
                        }
                    }
                    oh5.f0 f0Var3 = oh5.f0.f319900a;
                    if (i16 == 0) {
                        i26++;
                        c3.f355290f.add(w74Var);
                        HashMap map = (HashMap) c3.f355294m.get(Integer.valueOf((w74Var.getInteger(i18) == 156 || w74Var.getInteger(i18) == 155 || w74Var.getInteger(i18) == 171) ? 17 : w74Var.getInteger(i18)));
                        if (map != null && (x5Var = (x5) map.get(Long.valueOf(w74Var.getLong(0)))) != null) {
                            x5Var.f355654e = true;
                            x5Var.f355656g = w74Var;
                        }
                        FinderItem finderItemH = cl2.k.f24702a.h(w74Var.getLong(0));
                        if (finderItemH != null) {
                            objArr2 = null;
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "mark read scene:" + w74Var.getInteger(1) + ", subScene:" + w74Var.getInteger(2) + ", commScene:" + w74Var.getInteger(3) + ", " + ah0.v.t(w74Var.getLong(0)) + ", nickname:" + finderItemH.getNickName() + ", desc:" + j42.i0.k(finderItemH.getFeedObject()) + ", expose:" + w74Var.getInteger(5) + ", actionType=" + w74Var.getInteger(11) + ", area_id=" + w74Var.getLong(14), null);
                            f0Var2 = f0Var3;
                        } else {
                            objArr2 = null;
                            f0Var2 = null;
                        }
                        if (f0Var2 == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "mark read ".concat(ah0.v.t(w74Var.getLong(0))), objArr2);
                        }
                        it5 = it6;
                    } else {
                        it5 = it6;
                        int i27 = i26;
                        FinderItem finderItemH2 = cl2.k.f24702a.h(w74Var.getLong(0));
                        if (finderItemH2 != null) {
                            objArr = null;
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "contains read scene:" + w74Var.getInteger(1) + ", subScene:" + w74Var.getInteger(2) + ", commScene:" + w74Var.getInteger(3) + ", " + ah0.v.t(w74Var.getLong(0)) + ", nickname:" + finderItemH2.getNickName() + ", desc:" + j42.i0.k(finderItemH2.getFeedObject()) + "}, expose:" + w74Var.getInteger(5) + ", actionType=" + w74Var.getInteger(11) + ", area_id=" + w74Var.getLong(14), null);
                            f0Var = f0Var3;
                        } else {
                            objArr = null;
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            c3 c3Var2 = c3.f355288d;
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "contains read ".concat(ah0.v.t(w74Var.getLong(0))), objArr);
                        }
                        i26 = i27;
                    }
                    it6 = it5;
                    i18 = 3;
                    i19 = 1;
                }
                int i28 = i26;
                int size = c3.f355290f.size();
                int i29 = 1000;
                if (size > 1000 && 1000 <= size) {
                    while (true) {
                        c3.f355290f.removeFirst();
                        if (i29 == size) {
                            break;
                        }
                        i29++;
                    }
                }
                StringBuilder sb6 = new StringBuilder("final add ");
                sb6.append(i28);
                sb6.append(' ');
                sb6.append(size);
                sb6.append(' ');
                c3 c3Var3 = c3.f355288d;
                sb6.append(c3.f355290f.size());
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", sb6.toString(), null);
                c3.a(c3Var3);
                if (i28 > 0) {
                    StringBuilder sb7 = new StringBuilder("checkSend: size = ");
                    sb7.append(c3.f355290f.size());
                    sb7.append(" feedCountThreshold\uff1a");
                    oh5.g gVar = c3.f355291g;
                    sb7.append(((Number) ((oh5.n) gVar).getValue()).intValue());
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", sb7.toString(), null);
                    if (c3.f355290f.size() >= ((Number) ((oh5.n) gVar).getValue()).intValue()) {
                        com.tencent.mm.sdk.platformtools.q3 q3Var = c3.f355292h;
                        q3Var.removeMessages(1);
                        q3Var.sendEmptyMessage(1);
                    }
                }
            }
        } else if (i17 == 1) {
            StringBuilder sb8 = new StringBuilder("SEND markReadItemList size: ");
            c3 c3Var4 = c3.f355288d;
            sb8.append(c3.f355290f.size());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", sb8.toString(), null);
            if (c3.f355290f.size() > 0) {
                c3.b(c3Var4);
                c3Var4.h();
            }
        } else if (i17 == 2) {
            Object obj2 = it.obj;
            if (obj2 instanceof LinkedList) {
                c3 c3Var5 = c3.f355288d;
                LinkedList linkedList = c3.f355290f;
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type java.util.LinkedList<com.tencent.mm.protocal.protobuf.MarkReadStat>");
                linkedList.removeAll((LinkedList) obj2);
                c3.a(c3Var5);
            }
        } else if (i17 == 3) {
            c3 c3Var6 = c3.f355288d;
            String str = j9.f96811l + "markread.info";
            if (w6.k(str)) {
                byte[] bArrO = w6.O(str, 0, -1);
                q72 q72Var = new q72();
                try {
                    q72Var.parseFrom(bArrO);
                    LinkedList list = q72Var.getList(2);
                    kotlin.jvm.internal.o.f(list, "getReadStats(...)");
                    c3.f355290f = list;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderMarkReadLogic", e16, "read", new Object[0]);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "readFromFile " + str, null);
            }
        } else if (i17 == 4) {
            c3.a(c3.f355288d);
        } else if (i17 == 5) {
            c3.b(c3.f355288d);
            c3.f355294m = new HashMap();
        }
        return false;
    }
}
