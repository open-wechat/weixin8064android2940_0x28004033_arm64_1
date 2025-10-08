package r12;

import com.tencent.mm.protocal.protobuf.FinderContact;
import di5.l;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.ju0;
import wq4.o61;

/* loaded from: classes9.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o61 f341475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o61 o61Var) {
        super(1);
        this.f341475d = o61Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q12.b bVar = (q12.b) obj;
        LinkedList list = this.f341475d.getList(23);
        o.f(list, "getContacts(...)");
        Iterator it = list.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            FinderContact finderContact = (FinderContact) ((ju0) it.next()).getCustom(0);
            if (o.b(finderContact != null ? finderContact.getUsername() : null, bVar.field_username)) {
                break;
            }
            i16++;
        }
        return Boolean.valueOf(i16 >= 0);
    }
}
