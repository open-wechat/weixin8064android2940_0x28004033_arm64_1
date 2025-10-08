package gm0;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes9.dex */
public final class d implements n3 {

    /* renamed from: d */
    public final /* synthetic */ d0 f254314d;

    public d(d0 d0Var) {
        this.f254314d = d0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what != 1024) {
            return false;
        }
        Object obj = it.obj;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.media.codec.MediaCodecAACCodec.EncoderData");
        c cVar = (c) obj;
        d0 d0Var = this.f254314d;
        d0Var.getClass();
        StringBuilder sb6 = new StringBuilder("start encode data ");
        sb6.append(cVar.f254310a.length);
        sb6.append(", pts:");
        long j16 = cVar.f254311b;
        sb6.append(j16);
        sb6.append(", isLast: ");
        boolean z16 = cVar.f254312c;
        sb6.append(z16);
        m2.j("MicroMsg.MediaCodecAACCodec", sb6.toString(), null);
        jm0.a aVar = d0Var.f254321g;
        if (aVar != null) {
            aVar.c(cVar.f254310a, j16, z16);
            return false;
        }
        kotlin.jvm.internal.o.o("mAudioEncoder");
        throw null;
    }
}
