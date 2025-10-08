package o73;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f317140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f317140d = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f317140d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bitmap bitmap = this.f317140d;
        if (bitmap == null) {
            return new oh5.l(null, null);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i16 = length * 3;
        byte[] bArr = new byte[i16];
        Iterator it = ji5.p.l(0, length).iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = bArrArray[i18];
            bArr[i17 + 1] = bArrArray[i18 + 1];
            bArr[i17 + 2] = bArrArray[i18 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.put(bArr);
        m2.j("MicroMsg.MMFGWrapper", Thread.currentThread().getName() + ", buffer stop", null);
        return new oh5.l(byteBufferAllocateDirect, bitmap);
    }
}
