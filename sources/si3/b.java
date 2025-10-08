package si3;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f356521a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f356522b;

    public final void a(int i16) {
        ArrayList arrayList = this.f356521a;
        ByteBuffer byteBuffer = (ByteBuffer) ph5.n0.X(arrayList);
        if (byteBuffer != null && byteBuffer.capacity() == i16) {
            return;
        }
        m2.j("MicroMsg.ImproveRecordTemplateCorePlugin", "checkInit size:" + i16, null);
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
