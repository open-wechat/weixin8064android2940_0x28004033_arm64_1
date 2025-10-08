package co0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import go0.k;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f25542d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = new k();
        kVar.f254776a = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        kVar.f254777b = 16000;
        kVar.f254778c = 1;
        kVar.f254779d = 16000;
        kVar.f254780e = "wav";
        kVar.f254782g = -1;
        kVar.f254783h = 8.0d;
        kVar.f254785j = 1;
        kVar.f254784i = 20;
        return kVar;
    }
}
