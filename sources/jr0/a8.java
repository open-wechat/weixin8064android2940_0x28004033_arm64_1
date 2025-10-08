package jr0;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class a8 {

    /* renamed from: a */
    public final ArrayList f282444a = new ArrayList();

    /* renamed from: b */
    public int f282445b;

    public final void a(int i16) {
        ArrayList arrayList = this.f282444a;
        ByteBuffer byteBuffer = (ByteBuffer) ph5.n0.X(arrayList);
        if (byteBuffer != null && byteBuffer.capacity() == i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateCorePlugin", "checkInit size:" + i16, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ByteBuffer) it.next()).clear();
        }
        arrayList.clear();
        for (int i17 = 0; i17 < 6; i17++) {
            arrayList.add(ByteBuffer.allocateDirect(i16));
        }
    }
}
