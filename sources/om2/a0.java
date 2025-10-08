package om2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import wq4.q04;

/* loaded from: classes13.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f320905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var) {
        super(0);
        this.f320905d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        d0 d0Var = this.f320905d;
        linkedList.addAll(d0Var.f320919m.getMediaList());
        Iterator<T> it = d0Var.f320919m.getClipListExt().iterator();
        while (it.hasNext()) {
            linkedList.addAll(((FinderItem) it.next()).getMediaList());
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            String strA = z2.a(((q04) it5.next()).getString(0));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            String strQ = d0Var.q(strA);
            if (!x8.K0(strQ)) {
                m2.j(d0Var.f320918i, "draftModifyListener cancelSendTask " + strQ, null);
                ((wv.l) ((xv.z) n0.c(xv.z.class))).ma(strQ);
            }
        }
        return f0.f319900a;
    }
}
