package ob4;

import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import oh5.f0;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar) {
        super(2);
        this.f317731d = yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        kotlin.jvm.internal.o.g(byteBuffer, "byteBuffer");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        StringBuilder sb6 = new StringBuilder("writeH264Data  ,bufferInfo.size : ");
        sb6.append(bufferInfo.size);
        sb6.append("  frameCount :");
        y yVar = this.f317731d;
        int i16 = yVar.f317742g;
        yVar.f317742g = i16 + 1;
        sb6.append(i16);
        sb6.append("  presentationTimeUs:");
        sb6.append(bufferInfo.presentationTimeUs);
        m2.j("MicroMsg.VLogRemuxer", sb6.toString(), null);
        yVar.f317753r.e(byteBuffer, bufferInfo);
        return f0.f319900a;
    }
}
