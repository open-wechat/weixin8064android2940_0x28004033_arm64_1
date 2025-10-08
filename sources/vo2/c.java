package vo2;

import com.tencent.mm.protobuf.f;
import di5.p;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import qb2.y8;
import wq4.tx3;
import wq4.wp2;

/* loaded from: classes3.dex */
public final class c extends y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f385274b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar, Class cls) {
        super(cls);
        this.f385274b = pVar;
    }

    @Override // qb2.y8
    public void b(f fVar) {
        tx3 tx3Var;
        Object next;
        wp2 result = (wp2) fVar;
        o.g(result, "result");
        LinkedList list = result.getList(0);
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((tx3) next).getInteger(0) == 1) {
                        break;
                    }
                }
            }
            tx3Var = (tx3) next;
        } else {
            tx3Var = null;
        }
        LinkedList list2 = result.getList(1);
        if (list2 != null) {
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((tx3) next2).getInteger(0) == 1) {
                    obj = next2;
                    break;
                }
            }
            obj = (tx3) obj;
        }
        p pVar = this.f385274b;
        if (pVar != null) {
            pVar.invoke(tx3Var, obj);
        }
    }
}
