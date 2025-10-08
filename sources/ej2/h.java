package ej2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oe2.p4;
import ph5.d0;
import sf2.d3;
import wq4.q04;
import wq4.v72;
import wq4.y51;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f221756a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f221757b = oh5.h.a(c.f221751d);

    /* renamed from: c, reason: collision with root package name */
    public static final float f221758c = ((w6) n0.c(w6.class)).Qd().M;

    public static final boolean b(String str, int i16) {
        if (i16 == 1) {
            return kotlin.jvm.internal.o.b(str, "h264");
        }
        if (i16 == 2) {
            return kotlin.jvm.internal.o.b(str, "h265");
        }
        if (i16 != 3) {
            return false;
        }
        return kotlin.jvm.internal.o.b(str, "h266");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    public final p4 a(q04 q04Var) {
        Object next;
        com.tencent.mm.protobuf.f next2;
        com.tencent.mm.protobuf.f next3;
        Object next4;
        com.tencent.mm.protobuf.f next5;
        com.tencent.mm.protobuf.f next6;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a()) {
            return null;
        }
        String str2 = ((w6) n0.c(w6.class)).Qd().E;
        if (!TextUtils.isEmpty(str2)) {
            LinkedList list = q04Var.getList(44);
            kotlin.jvm.internal.o.f(list, "getHdr_spec(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((v72) next).getString(0), str2) && !TextUtils.isEmpty(str2)) {
                    break;
                }
            }
            com.tencent.mm.protobuf.f fVar = (v72) next;
            if (fVar == null) {
                LinkedList list2 = q04Var.getList(43);
                kotlin.jvm.internal.o.f(list2, "getHls_spec(...)");
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = 0;
                        break;
                    }
                    next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(((y51) next2).getString(0), str2) && !TextUtils.isEmpty(str2)) {
                        break;
                    }
                }
                fVar = (y51) next2;
                if (fVar == null) {
                    LinkedList list3 = q04Var.getList(15);
                    kotlin.jvm.internal.o.f(list3, "getSpec(...)");
                    Iterator it6 = list3.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next3 = 0;
                            break;
                        }
                        next3 = it6.next();
                        if (kotlin.jvm.internal.o.b(((v72) next3).getString(0), str2) && !TextUtils.isEmpty(str2)) {
                            break;
                        }
                    }
                    fVar = (v72) next3;
                }
            }
            if (fVar == null) {
                return null;
            }
            com.tencent.mm.protobuf.f from = new v72().parseFrom(fVar.toByteArray());
            v72 v72Var = from instanceof v72 ? (v72) from : null;
            if (v72Var != null) {
                return new p4(q04Var, zi2.l.X.c(v72Var.getString(0)), v72Var.getString(0), zi2.m.a(v72Var), v72Var.getInteger(4), null, fVar instanceof y51, v72Var, 32, null);
            }
            return null;
        }
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.Mb).getValue()).p()).intValue();
        if (iIntValue == 0) {
            return null;
        }
        LinkedList list4 = q04Var.getList(44);
        kotlin.jvm.internal.o.f(list4, "getHdr_spec(...)");
        Iterator it7 = list4.iterator();
        while (true) {
            if (!it7.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it7.next();
            if (b(((v72) next4).getString(3), iIntValue)) {
                break;
            }
        }
        com.tencent.mm.protobuf.f fVar2 = (v72) next4;
        if (fVar2 == null) {
            LinkedList list5 = q04Var.getList(43);
            kotlin.jvm.internal.o.f(list5, "getHls_spec(...)");
            Iterator it8 = list5.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    next5 = 0;
                    break;
                }
                next5 = it8.next();
                if (b(((y51) next5).getString(3), iIntValue)) {
                    break;
                }
            }
            fVar2 = (y51) next5;
            if (fVar2 == null) {
                LinkedList list6 = q04Var.getList(15);
                kotlin.jvm.internal.o.f(list6, "getSpec(...)");
                Iterator it9 = list6.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        next6 = 0;
                        break;
                    }
                    next6 = it9.next();
                    if (b(((v72) next6).getString(3), iIntValue)) {
                        break;
                    }
                }
                fVar2 = (v72) next6;
            }
        }
        if (fVar2 == null) {
            return null;
        }
        com.tencent.mm.protobuf.f from2 = new v72().parseFrom(fVar2.toByteArray());
        v72 v72Var2 = from2 instanceof v72 ? (v72) from2 : null;
        if (v72Var2 != null) {
            return new p4(q04Var, zi2.l.X.c(v72Var2.getString(0)), v72Var2.getString(0), zi2.m.a(v72Var2), v72Var2.getInteger(4), null, fVar2 instanceof y51, null, 160, null);
        }
        return null;
    }

    public final p4 c(long j16, q04 media, boolean z16) {
        kotlin.jvm.internal.o.g(media, "media");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            p4 p4VarA = a(media);
            if (p4VarA == null) {
                try {
                    p4VarA = f(((zi2.l) ((oh5.n) f221757b).getValue()).b(j16, media), media, z16);
                } catch (Throwable th6) {
                    th = th6;
                    m2.j("FinderMediaSpecSelector", "quickFindBestVideoToPlay: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms feedId=" + ah0.v.t(j16) + " mediaCache:" + dl2.w.c(dl2.w.f214876a, "", false, false, false, 14, null).P0(), null);
                    throw th;
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            dl2.w wVar = dl2.w.f214876a;
            String strM = p4VarA.m();
            if (strM == null) {
                strM = "";
            }
            m2.j("FinderMediaSpecSelector", "quickFindBestVideoToPlay: " + jCurrentTimeMillis2 + "ms feedId=" + ah0.v.t(j16) + " mediaCache:" + dl2.w.c(wVar, strM, false, false, false, 14, null).P0(), null);
            return p4VarA;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oe2.p4 d(wq4.q04 r17, di5.l r18) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ej2.h.d(wq4.q04, di5.l):oe2.p4");
    }

    public final p4 e(q04 q04Var, di5.l lVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(q04Var.getList(15));
        LinkedList list = q04Var.getList(43);
        kotlin.jvm.internal.o.f(list, "getHls_spec(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.tencent.mm.protobuf.f from = new v72().parseFrom(((y51) it.next()).toByteArray());
            v72 v72Var = from instanceof v72 ? (v72) from : null;
            if (v72Var != null) {
                v72Var.set(16, Boolean.TRUE);
                linkedList.add(v72Var);
            }
        }
        linkedList.addAll(q04Var.getList(44));
        for (v72 v72Var2 : ph5.n0.D0(linkedList, new b())) {
            kotlin.jvm.internal.o.g(v72Var2, "<this>");
            boolean z16 = false;
            String strL = j9.f96800a.l(v72Var2.getString(0), q04Var.getString(9), q04Var.getString(0));
            d3 d3VarC = dl2.w.c(dl2.w.f214876a, strL, false, false, false, 14, null);
            boolean zBooleanValue = ((Boolean) lVar.invoke(d3VarC)).booleanValue();
            String field_mediaId = d3VarC.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            p4 p4Var = cj2.f.f24071c;
            boolean zB = kotlin.jvm.internal.o.b(field_mediaId, p4Var != null ? p4Var.m() : null);
            boolean zK = com.tencent.mm.vfs.w6.k(d3VarC.D0());
            if ((zBooleanValue || zB) && zK) {
                z16 = true;
            }
            m2.j("FinderMediaSpecSelector", "findCacheSpecFromSvr: mediaId=" + strL + "} ret:" + z16 + " isPreloadComplete=" + zBooleanValue + " isPlayerPreloaded=" + zB + " cachePercent=" + d3VarC.G0() + " isExist:" + zK + " maxPercent:" + f221758c, null);
            if (z16) {
                StringBuilder sb6 = new StringBuilder("findCacheSpecFromSvr: hit cache:");
                sb6.append(d3VarC);
                sb6.append(" svrSpec:");
                ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    arrayList.add(zi2.m.b((v72) it5.next()));
                }
                sb6.append(arrayList);
                m2.s("FinderMediaSpecSelector", sb6.toString(), null);
                return new p4(q04Var, zi2.l.X.c(d3VarC.field_fileFormat), d3VarC.field_fileFormat, d3VarC.field_reqFormat, d3VarC.field_dynamicRangeType, null, d3VarC.field_isHlsSpec, v72Var2, 32, null);
            }
            if (z16) {
                break;
            }
        }
        return null;
    }

    public final p4 f(p4 result, q04 media, boolean z16) {
        p4 p4VarD;
        p4 p4VarD2;
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(media, "media");
        d3 d3VarC = dl2.w.c(dl2.w.f214876a, result.m(), false, false, false, 14, null);
        float fG0 = d3VarC.G0();
        boolean zL0 = d3VarC.L0();
        float f16 = f221758c;
        if (f16 == -1.0f) {
            if (zL0) {
                return result;
            }
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119250ub).getValue()).p()).intValue() == 1) {
                p4VarD2 = e(media, new d(z16));
                if (p4VarD2 == null) {
                    return result;
                }
            } else {
                p4VarD2 = d(media, new e(z16));
                if (p4VarD2 == null) {
                    return result;
                }
            }
            return p4VarD2;
        }
        if (fG0 >= f16) {
            return result;
        }
        a20 a20Var2 = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119250ub).getValue()).p()).intValue() == 1) {
            p4VarD = e(media, new f(z16));
            if (p4VarD == null) {
                return result;
            }
        } else {
            p4VarD = d(media, new g(z16));
            if (p4VarD == null) {
                return result;
            }
        }
        return p4VarD;
    }
}
