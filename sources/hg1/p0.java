package hg1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p0 extends i {

    /* renamed from: u, reason: collision with root package name */
    public final qg1.l f261410u;

    /* renamed from: v, reason: collision with root package name */
    public final qg1.m f261411v;

    public p0(LinkedList linkedList, long j16, long j17) {
        qg1.l lVar = new qg1.l();
        this.f261410u = lVar;
        this.f261411v = new qg1.m();
        m2.j("MicroMsg.BackupRequestSessionScene", "init sessionName[%d], startTime[%d], endTime[%d]", Integer.valueOf(linkedList.size()), Long.valueOf(j16), Long.valueOf(j17));
        lVar.f336800d = linkedList;
        lVar.f336801e = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            this.f261410u.f336801e.add(Long.valueOf(j16));
            this.f261410u.f336801e.add(Long.valueOf(j17));
        }
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f R() {
        return this.f261410u;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f S() {
        return this.f261411v;
    }

    @Override // hg1.i
    public void U(int i16) {
        qg1.m mVar = this.f261411v;
        LinkedList linkedList = mVar.f336806d;
        if (linkedList != null && mVar.f336807e != null && !linkedList.isEmpty() && mVar.f336806d.size() * 2 == mVar.f336807e.size()) {
            m2.j("MicroMsg.BackupRequestSessionScene", "onSceneEnd sessionName size[%d], name:%s", Integer.valueOf(mVar.f336806d.size()), mVar.f336806d.toString());
            m2.j("MicroMsg.BackupRequestSessionScene", "onSceneEnd requestsession resp, TimeInterval:%s", mVar.f336807e.toString());
            N(0, 0, "BackupRequestSession success");
        } else {
            LinkedList linkedList2 = mVar.f336806d;
            if (linkedList2 != null && mVar.f336807e != null) {
                m2.e("MicroMsg.BackupRequestSessionScene", "onSceneEnd sessionName and TimeInterval size error. sessionName size[%d], timeInterval size[%d]", Integer.valueOf(linkedList2.size()), Integer.valueOf(mVar.f336807e.size()));
            }
            N(4, -1, "BackupRequestSession failed");
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11;
    }
}
