package r12;

import com.tencent.mm.protocal.protobuf.FinderContact;
import di5.l;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.ic2;
import wq4.tz4;

/* loaded from: classes9.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic2 f341479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ic2 ic2Var) {
        super(1);
        this.f341479d = ic2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q12.b bVar = (q12.b) obj;
        LinkedList list = this.f341479d.getList(20);
        o.f(list, "getFinder_list(...)");
        Iterator it = list.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            FinderContact finderContact = (FinderContact) ((tz4) it.next()).getCustom(1);
            if (o.b(finderContact != null ? finderContact.getUsername() : null, bVar.field_username)) {
                break;
            }
            i16++;
        }
        return Boolean.valueOf(i16 >= 0);
    }
}
