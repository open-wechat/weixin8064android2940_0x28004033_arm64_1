package al;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class a implements y91.d {

    /* renamed from: a */
    public final /* synthetic */ d f4106a;

    public a(d dVar) {
        this.f4106a = dVar;
    }

    @Override // y91.d
    public void a(byte[] bArr, int i16, boolean z16) {
        c cVar = this.f4106a.f4119l;
        if (cVar != null) {
            y71.c cVar2 = (y71.c) cVar;
            cVar2.getClass();
            System.arraycopy(bArr, 0, new byte[i16], 0, i16);
            Iterator it = ((ConcurrentHashMap) cVar2.f432693a.f432691d).values().iterator();
            while (it.hasNext()) {
                ((ra0.g) ((y71.f) it.next())).getClass();
                m2.j("MicroMsg.TingAudioRecorder", "onRecorderStateChange onFrameRecorded,isLastFrame: " + z16 + ",length: " + i16, null);
            }
        }
    }
}
