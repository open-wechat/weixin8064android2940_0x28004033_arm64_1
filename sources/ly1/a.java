package ly1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import my1.b;
import my1.c;
import my1.d;
import wq4.t73;
import wq4.y15;
import wq4.z40;
import wq4.zs;
import wq4.zs3;

/* loaded from: classes4.dex */
public abstract class a {
    public static final void a(t73 resp) throws NumberFormatException {
        LinkedList linkedList;
        LinkedList linkedList2;
        boolean z16;
        LinkedList jsonPackages;
        o.g(resp, "resp");
        c cVar = d.f307718a;
        t73 t73Var = null;
        m2.j("HABBYGE-MALI.HellResponseDao", "setResp...", null);
        byte[] bArrA = gx1.c.a("hell_resp_mkv_key");
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                t73 t73Var2 = new t73();
                try {
                    t73Var2.parseFrom(bArrA);
                    t73Var = t73Var2;
                } catch (Exception e16) {
                    m2.n("HABBYGE-MALI.HellResponseDao", e16, "HellResponseDao, read: " + e16.getMessage(), new Object[0]);
                }
            }
        }
        my1.a aVar = b.f307717a;
        LinkedList linkedList3 = resp.f410530f;
        if (t73Var == null) {
            t73 t73Var3 = new t73();
            t73Var3.f410528d = resp.f410528d;
            t73Var3.f410529e = resp.f410529e;
            Iterator it = linkedList3.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                jsonPackages = t73Var3.f410530f;
                if (!zHasNext) {
                    break;
                }
                zs3 zs3Var = (zs3) it.next();
                if (zs3Var != null && zs3Var.f416360e != 1) {
                    jsonPackages.add(zs3Var);
                    z40 z40Var = zs3Var.f416359d;
                    aVar.c(z40Var.f415725d, z40Var.f415727f, z40Var.f415728g, zs3Var.f416361f, zs3Var.f416362g);
                }
            }
            o.f(jsonPackages, "jsonPackages");
            if (!jsonPackages.isEmpty()) {
                cVar.a(t73Var3);
                return;
            }
            return;
        }
        t73Var.f410528d = resp.f410528d;
        t73Var.f410529e = resp.f410529e;
        ArrayList arrayList = new ArrayList();
        Iterator it5 = linkedList3.iterator();
        while (true) {
            boolean zHasNext2 = it5.hasNext();
            linkedList = t73Var.f410530f;
            if (!zHasNext2) {
                break;
            }
            zs3 zs3Var2 = (zs3) it5.next();
            if (zs3Var2 != null) {
                int size = linkedList.size() - 1;
                while (true) {
                    linkedList2 = zs3Var2.f416362g;
                    if (-1 >= size) {
                        z16 = true;
                        break;
                    }
                    Object obj = linkedList.get(size);
                    o.f(obj, "get(...)");
                    zs3 zs3Var3 = (zs3) obj;
                    if (o.b(zs3Var2.f416359d.f415725d, zs3Var3.f416359d.f415725d)) {
                        if (zs3Var2.f416360e == 1) {
                            linkedList.remove(size);
                            z40 z40Var2 = zs3Var3.f416359d;
                            String str = z40Var2.f415725d;
                            int i16 = z40Var2.f415727f;
                            if (str != null) {
                                zs zsVarA = aVar.a();
                                if (zsVarA != null) {
                                    LinkedList linkedList4 = zsVarA.f416356d;
                                    Iterator it6 = linkedList4.iterator();
                                    while (true) {
                                        if (!it6.hasNext()) {
                                            break;
                                        }
                                        y15 y15Var = (y15) it6.next();
                                        if (o.b(str, y15Var.f414837d)) {
                                            linkedList4.remove(y15Var);
                                            aVar.b(zsVarA);
                                            break;
                                        }
                                    }
                                }
                                if (i16 == 3) {
                                    aVar.d(str, "", null, true, false);
                                }
                            }
                        } else {
                            linkedList.set(size, zs3Var2);
                            z40 z40Var3 = zs3Var2.f416359d;
                            aVar.c(z40Var3.f415725d, z40Var3.f415727f, z40Var3.f415728g, zs3Var2.f416361f, linkedList2);
                        }
                        z16 = false;
                    } else {
                        size--;
                    }
                }
                if (z16) {
                    arrayList.add(zs3Var2);
                    z40 z40Var4 = zs3Var2.f416359d;
                    aVar.c(z40Var4.f415725d, z40Var4.f415727f, z40Var4.f415728g, zs3Var2.f416361f, linkedList2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            linkedList.addAll(arrayList);
        }
        if (!linkedList.isEmpty()) {
            cVar.a(t73Var);
            return;
        }
        gx1.c.d("hell_resp_mkv_key", new byte[0]);
        gx1.c.d("hell_cgi_cc_dat", new byte[0]);
        aVar.d("-100", "", null, true, false);
    }
}
