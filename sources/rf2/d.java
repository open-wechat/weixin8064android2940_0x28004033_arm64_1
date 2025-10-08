package rf2;

import ah0.v;
import android.util.Base64;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import di5.p;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import nt0.kc;
import oh5.f0;
import oh5.n;
import ph5.z;
import vh5.l;
import wq4.o3;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public Object f344913d;

    /* renamed from: e */
    public Object f344914e;

    /* renamed from: f */
    public Object f344915f;

    /* renamed from: g */
    public int f344916g;

    /* renamed from: h */
    public final /* synthetic */ LinkedList f344917h;

    /* renamed from: i */
    public final /* synthetic */ e f344918i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LinkedList linkedList, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f344917h = linkedList;
        this.f344918i = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f344917h, this.f344918i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        e eVar;
        LinkedList<cj0.c> linkedList;
        oh5.l lVar;
        Object next;
        FinderContact finderContact;
        FinderContact finderContact2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344916g;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList2 = new LinkedList();
            it = this.f344917h.iterator();
            eVar = this.f344918i;
            linkedList = linkedList2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f344915f;
            eVar = (e) this.f344914e;
            linkedList = (LinkedList) this.f344913d;
            ResultKt.throwOnFailure(obj);
        }
        while (true) {
            String username = null;
            if (!it.hasNext()) {
                e eVar2 = this.f344918i;
                String str = eVar2.f344920b;
                try {
                    Iterator it5 = linkedList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                        if (!eVar2.e((cj0.c) next)) {
                            break;
                        }
                    }
                    cj0.c cVar = (cj0.c) next;
                    if (cVar != null) {
                        m2.j(str, "[insertMsg] msg invalid, " + cVar, null);
                        lVar = new oh5.l(Boolean.FALSE, null);
                    } else {
                        LinkedList linkedList3 = new LinkedList();
                        for (cj0.c cVar2 : linkedList) {
                            cVar2.f23976i = kc.e();
                            Table table = eVar2.f344922d;
                            if (table == null) {
                                o.o("msgTable");
                                throw null;
                            }
                            if (table.getFirstObject(cj0.a.f23958m.eq(cVar2.f23978k)) == 0) {
                                m2.j(str, "[insertMsg] msg on receive = " + cVar2, null);
                                table.insertObject(cVar2);
                                linkedList3.add(cVar2);
                            }
                        }
                        lVar = new oh5.l(Boolean.TRUE, linkedList3);
                    }
                } catch (Exception e16) {
                    m2.j(str, "[insertMsg] e:" + e16.getMessage(), null);
                    lVar = new oh5.l(Boolean.FALSE, null);
                }
                if ((!linkedList.isEmpty()) && ((Boolean) lVar.f319907d).booleanValue()) {
                    Collection collection = (Collection) lVar.f319908e;
                    if (collection != null && !collection.isEmpty()) {
                        z16 = false;
                    }
                    if (!z16) {
                        v.V(new c(lVar));
                    }
                }
                return f0.f319900a;
            }
            o3 o3Var = (o3) it.next();
            byte[] bArrDecode = Base64.decode(o3Var.f406211d.f395287h.f406577d, 0);
            xa1 xa1Var = new xa1();
            if (bArrDecode == null) {
                xa1Var = null;
            } else {
                try {
                    xa1Var.parseFrom(bArrDecode);
                } catch (Exception e17) {
                    m2.m("safeParser", "", e17);
                }
            }
            if (xa1Var != null && z.D((int[]) ((n) eVar.f344925g).getValue(), xa1Var.getInteger(1))) {
                cj0.c cVar3 = new cj0.c();
                cVar3.f23969b = o3Var.f406212e;
                cVar3.f23972e = new Long(xa1Var.getLong(16));
                cVar3.f23973f = bArrDecode;
                th1 th1Var = (th1) xa1Var.getCustom(13);
                cVar3.f23971d = (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername();
                th1 th1Var2 = (th1) xa1Var.getCustom(0);
                if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null) {
                    username = finderContact.getUsername();
                }
                cVar3.f23970c = username;
                cVar3.f23978k = xa1Var.getString(14);
                cVar3.f23975h = Boolean.FALSE;
                cVar3.f23977j = 0;
                linkedList.add(cVar3);
                this.f344913d = linkedList;
                this.f344914e = eVar;
                this.f344915f = it;
                this.f344916g = 1;
                if (e.a(eVar, o3Var, this) == aVar) {
                    return aVar;
                }
            }
        }
    }
}
