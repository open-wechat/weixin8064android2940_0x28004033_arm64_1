package jx4;

import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.d0;
import ph5.n0;
import zu4.o;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f284609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f284609d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        List list = this.f284609d.f284613d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((i8) obj) != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            StringBuilder sb6 = new StringBuilder("{\"msgid\":");
            Long lValueOf = null;
            sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
            sb6.append(";\"msg_type\":");
            sb6.append(i8Var != null ? Integer.valueOf(o.d(i8Var)) : null);
            sb6.append(";\"inner_msg_type\":");
            sb6.append(i8Var != null ? Integer.valueOf(o.a(i8Var)) : null);
            sb6.append(";\"send_time\":");
            if (i8Var != null) {
                lValueOf = Long.valueOf(i8Var.getCreateTime());
            }
            sb6.append(lValueOf);
            sb6.append('}');
            arrayList2.add(sb6.toString());
        }
        return n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null);
    }
}
