package a02;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.n;
import ug0.o;
import vz1.a4;

/* loaded from: classes3.dex */
public final class l extends ug0.g implements a4 {

    /* renamed from: g */
    public static final r4 f95g = r4.H("fav_tags_service");

    /* renamed from: f */
    public final oh5.g f96f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f96f = oh5.h.a(new k(service));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object I3(java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.l.I3(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void J3(List list, di5.l callback) {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(callback, "callback");
        us4.i.d(N3(), null, new d(this, list, callback, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object K3(java.util.List r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.l.K3(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object L3(List list, Continuation continuation) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVarF = b.f63a.f((String) it.next());
            if (aVarF != null) {
                linkedList.add(new Integer(aVarF.field_id));
            }
        }
        return K3(linkedList, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object M3(java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.l.M3(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final LifecycleScope N3() {
        return (LifecycleScope) ((n) this.f96f).getValue();
    }
}
