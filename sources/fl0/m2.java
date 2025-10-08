package fl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Map;

/* loaded from: classes11.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f231116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f231117e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(Long l16, long j16) {
        super(1);
        this.f231116d = l16;
        this.f231117e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.put("enable", Integer.valueOf(w3.f231231a.b() ? 1 : 0));
        it.put("uid-collect-min", Long.valueOf(this.f231116d.longValue() / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
        it.put("uid-collect-ratio", Long.valueOf(this.f231117e > 0 ? fi5.d.c((r0.longValue() * 100.0f) / r1) : -1L));
        return oh5.f0.f319900a;
    }
}
