package w63;

import android.media.MediaCodec;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class p extends u {

    /* renamed from: J */
    public final ArrayList f389313J;

    public p(int i16, int i17, int i18, boolean z16) {
        super(i16, i17, i18, null, z16);
        this.f389313J = new ArrayList();
    }

    @Override // w63.u, w63.j
    public int c(int i16, String str) {
        ArrayList arrayList = this.f389313J;
        arrayList.clear();
        arrayList.add(Integer.valueOf(i16));
        return super.c(i16, str);
    }

    @Override // w63.u
    public boolean j() {
        return true;
    }

    @Override // w63.u
    public void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ArrayList arrayList = this.f389313J;
        if (arrayList.size() <= 0 || byteBuffer == null || this.f389342u) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SightVideoJNI.writeAACDataLock(((Integer) it.next()).intValue(), byteBuffer, bufferInfo.size, bufferInfo.presentationTimeUs);
        }
    }

    @Override // w63.u
    public void l(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i16, int i17, int i18) {
        ArrayList arrayList = this.f389313J;
        if (arrayList.size() <= 0 || byteBuffer == null || this.f389342u) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SightVideoJNI.writeAACDataWithADTSLock(((Integer) it.next()).intValue(), byteBuffer, bufferInfo.size, bufferInfo.presentationTimeUs, i16, i17, i18);
        }
    }
}
