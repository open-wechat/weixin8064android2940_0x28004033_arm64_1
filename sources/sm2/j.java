package sm2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.q04;
import xv.z;

/* loaded from: classes13.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f357465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar) {
        super(0);
        this.f357465d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        m mVar = this.f357465d;
        linkedList.addAll(mVar.f357468h.getMediaList());
        Iterator<T> it = mVar.f357468h.getClipListExt().iterator();
        while (it.hasNext()) {
            linkedList.addAll(((FinderItem) it.next()).getMediaList());
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            String strA = z2.a(((q04) it5.next()).getString(0));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            String strQ = mVar.q(strA);
            if (!x8.K0(strQ)) {
                m2.j("LogPost.MvUploadStage", "feedDeleteListener cancelSendTask " + strQ, null);
                ((wv.l) ((z) n0.c(z.class))).ma(strQ);
            }
        }
        return f0.f319900a;
    }
}
