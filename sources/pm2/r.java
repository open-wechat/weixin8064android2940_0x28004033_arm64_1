package pm2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import wq4.q04;
import xv.z;

/* loaded from: classes13.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f328862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar) {
        super(0);
        this.f328862d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f328862d.f328866h.getMediaList());
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String strA = z2.a(((q04) it.next()).getString(0));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            qm2.j jVar = qm2.j.f338101a;
            String strConcat = "upload_".concat(strA);
            if (!x8.K0(strConcat)) {
                m2.j("LogPost.FinderUploadStage", "feedDeleteListener cancelSendTask " + strConcat, null);
                ((wv.l) ((z) n0.c(z.class))).ma(strConcat);
            }
        }
        return f0.f319900a;
    }
}
