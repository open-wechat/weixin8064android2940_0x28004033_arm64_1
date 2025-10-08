package x35;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.aa;
import gl.cb;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lt4.i0;
import wq4.s96;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: d */
    public static final s f419946d = new s(null);

    /* renamed from: e */
    public static final i0 f419947e = cb.f248776h;

    /* renamed from: f */
    public static final oh5.g f419948f = oh5.h.a(r.f419944d);

    /* renamed from: a */
    public final String f419949a;

    /* renamed from: b */
    public final String f419950b;

    /* renamed from: c */
    public final oh5.g f419951c;

    public u(String chatRoomName) {
        kotlin.jvm.internal.o.g(chatRoomName, "chatRoomName");
        this.f419949a = chatRoomName;
        this.f419950b = "TopMsg.TopMsgInfoRecordHelper@" + chatRoomName;
        this.f419951c = oh5.h.a(new t(this));
    }

    public final void a(long j16) {
        Object next;
        Iterator it = b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((aa) next).F0().f409741f == j16) {
                    break;
                }
            }
        }
        aa aaVar = (aa) next;
        String str = this.f419950b;
        if (aaVar == null) {
            m2.e(str, "cancelBySrvId() called can not find :%s", Long.valueOf(j16));
            return;
        }
        aaVar.J0(true);
        aaVar.updateToDB(f419946d.a().L2(), true);
        m2.j(str, "cancelBySrvId() succeed :%s", Long.valueOf(j16));
    }

    public final List b() {
        return (List) ((oh5.n) this.f419951c).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001e A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:23:0x0007, B:25:0x000b, B:28:0x0010, B:29:0x001e), top: B:35:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.util.List r3, wq4.nh5 r4) {
        /*
            r2 = this;
            java.lang.String r0 = "cache"
            kotlin.jvm.internal.o.g(r3, r0)
            if (r4 == 0) goto L1e
            com.tencent.mm.protobuf.g r4 = r4.f405660f     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L1e
            byte[] r4 = r4.f181696a     // Catch: java.lang.Throwable -> L27
            if (r4 != 0) goto L10
            goto L1e
        L10:
            wq4.r96 r0 = new wq4.r96     // Catch: java.lang.Throwable -> L27
            r0.<init>()     // Catch: java.lang.Throwable -> L27
            r0.parseFrom(r4)     // Catch: java.lang.Throwable -> L27
            java.util.LinkedList r4 = r0.f408911d     // Catch: java.lang.Throwable -> L27
            r2.d(r3, r4)     // Catch: java.lang.Throwable -> L27
            goto L33
        L1e:
            java.util.LinkedList r4 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L27
            r4.<init>()     // Catch: java.lang.Throwable -> L27
            r2.d(r3, r4)     // Catch: java.lang.Throwable -> L27
            goto L33
        L27:
            r3 = move-exception
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r0 = r2.f419950b
            java.lang.String r1 = "updateTopMsgInfoItemsByServer err"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r3, r1, r4)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x35.u.c(java.util.List, wq4.nh5):void");
    }

    public final void d(List list, List list2) {
        boolean z16;
        Object next;
        boolean z17;
        Object obj;
        if (list2 != null) {
            StringBuilder sb6 = new StringBuilder("size:" + list2.size());
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                sb6.append(com.tencent.mm.ui.tipsbar.t.a((s96) it.next()));
            }
            kotlin.jvm.internal.o.f(sb6.toString(), "toString(...)");
        }
        List<s96> linkedList = list2 == null ? new LinkedList() : list2;
        s sVar = f419946d;
        ht4.i0 i0VarL2 = sVar.a().L2();
        kotlin.jvm.internal.o.e(i0VarL2, "null cannot be cast to non-null type com.tencent.mm.sdk.storage.ISQLiteDatabase");
        long jB = ((xu4.a0) i0VarL2).b(Thread.currentThread().getId());
        LinkedList linkedList2 = new LinkedList();
        Iterator it5 = list.iterator();
        while (true) {
            z16 = true;
            if (!it5.hasNext()) {
                break;
            }
            aa aaVar = (aa) it5.next();
            Iterator it6 = linkedList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    obj = null;
                    break;
                }
                Object next2 = it6.next();
                if (((s96) next2).f409739d == aaVar.D0()) {
                    obj = next2;
                    break;
                }
            }
            if (((s96) obj) == null) {
                linkedList2.add(aaVar);
                it5.remove();
                aaVar.deleteFromDB(sVar.a().L2(), true);
                int i16 = aaVar.F0().f409739d;
            }
        }
        for (s96 s96Var : linkedList) {
            Iterator it7 = list.iterator();
            while (true) {
                if (it7.hasNext()) {
                    next = it7.next();
                    if (((aa) next).D0() == s96Var.f409739d ? z16 : false) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            aa aaVar2 = (aa) next;
            if (aaVar2 == null) {
                aa aaVar3 = new aa();
                aaVar3.I0(s96Var.f409739d);
                aaVar3.K0(s96Var);
                aaVar3.G0(this.f419949a);
                list.add(aaVar3);
                ht4.i0 i0VarL22 = sVar.a().L2();
                kt4.c cVar = new kt4.c(kt4.b.f294020c, String.valueOf(aaVar3.getPrimaryKeyValue()), "MicroMsg.SDK.BaseTopMsgInfoRecord");
                cVar.f294028d = aaVar3;
                new it4.c(aaVar3, true, cVar, cb.f248785t, "MicroMsg.SDK.BaseTopMsgInfoRecord").a(i0VarL22);
                z17 = true;
            } else {
                aaVar2.K0(s96Var);
                z17 = true;
                aaVar2.updateToDB(sVar.a().L2(), true);
                int i17 = aaVar2.F0().f409739d;
            }
            z16 = z17;
        }
        ht4.i0 i0VarL23 = sVar.a().L2();
        if (i0VarL23 != null) {
            ((xu4.a0) i0VarL23).h(jB);
        }
        StringBuilder sb7 = new StringBuilder("size:" + list.size());
        Iterator it8 = list.iterator();
        while (it8.hasNext()) {
            aa aaVar4 = (aa) it8.next();
            kotlin.jvm.internal.o.g(aaVar4, "<this>");
            StringBuilder sb8 = new StringBuilder("item{id=");
            sb8.append(aaVar4.D0());
            sb8.append(" isCancel =");
            sb8.append(aaVar4.E0());
            sb8.append(" item=");
            s96 s96VarF0 = aaVar4.F0();
            kotlin.jvm.internal.o.f(s96VarF0, "getTopMsgInfoItem(...)");
            sb8.append(com.tencent.mm.ui.tipsbar.t.a(s96VarF0));
            sb8.append('}');
            sb7.append(sb8.toString());
        }
        kotlin.jvm.internal.o.f(sb7.toString(), "toString(...)");
    }
}
