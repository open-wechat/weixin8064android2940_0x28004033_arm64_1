package q8;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import j9.p;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p8.e;

/* loaded from: classes15.dex */
public final class b implements p8.b {
    @Override // p8.b
    public Metadata a(e eVar) {
        ByteBuffer byteBuffer = eVar.f219617f;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        p pVar = new p(bArrArray, iLimit);
        String strI = pVar.i();
        String strI2 = pVar.i();
        long jN = pVar.n();
        pVar.x(4);
        return new Metadata(new EventMessage(strI, strI2, (pVar.n() * 1000) / jN, pVar.n(), Arrays.copyOfRange(bArrArray, pVar.f278622b, iLimit)));
    }
}
