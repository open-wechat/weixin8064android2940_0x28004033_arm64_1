package tm2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.q04;
import wv.l;
import xv.z;

/* loaded from: classes9.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f365871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f365871d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        j jVar = this.f365871d;
        linkedList.addAll(jVar.f365873h.getMediaList());
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String strA = z2.a(((q04) it.next()).getString(0));
            o.f(strA, "getMD5String(...)");
            String strN = jVar.n(strA);
            if (!x8.K0(strN)) {
                m2.j(jVar.f365874i, "feedDeleteListener cancelSendTask " + strN, null);
                ((l) ((z) n0.c(z.class))).ma(strN);
            }
        }
        return f0.f319900a;
    }
}
