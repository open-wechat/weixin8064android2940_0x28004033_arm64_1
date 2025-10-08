package om2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import wq4.q04;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f320980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar) {
        super(0);
        this.f320980d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        r rVar = this.f320980d;
        linkedList.addAll(rVar.f320985m.getMediaList());
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String strA = z2.a(((q04) it.next()).getString(0));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            String strConcat = "uploaddraft_".concat(strA);
            if (!x8.K0(strConcat)) {
                m2.j(rVar.f320984i, "feedDeleteListener cancelSendTask " + strConcat, null);
                ((wv.l) ((xv.z) n0.c(xv.z.class))).ma(strConcat);
            }
        }
        return f0.f319900a;
    }
}
