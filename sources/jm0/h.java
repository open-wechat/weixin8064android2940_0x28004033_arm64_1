package jm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ph5.n0;
import vn.i1;

/* loaded from: classes13.dex */
public final class h extends a {

    /* renamed from: i, reason: collision with root package name */
    public final List f280970i;

    /* renamed from: j, reason: collision with root package name */
    public final List f280971j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f280972k;

    /* renamed from: l, reason: collision with root package name */
    public final e f280973l;

    /* renamed from: m, reason: collision with root package name */
    public final di5.a f280974m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MediaFormat mediaFormat, di5.q frameEncodeCallback, di5.a frameEncodeEndCallback) {
        super(mediaFormat, frameEncodeCallback, frameEncodeEndCallback);
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        kotlin.jvm.internal.o.g(frameEncodeCallback, "frameEncodeCallback");
        kotlin.jvm.internal.o.g(frameEncodeEndCallback, "frameEncodeEndCallback");
        this.f280970i = Collections.synchronizedList(new ArrayList());
        this.f280971j = Collections.synchronizedList(new ArrayList());
        e eVar = new e(this);
        this.f280973l = eVar;
        try {
            this.f280949c.f384831a.setCallback(eVar);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecAACEncoderAsync", e16, "", new Object[0]);
        }
        this.f280974m = new g(this);
    }

    @Override // jm0.a
    public void c(byte[] data, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f280970i.add(new d(data, j16, z16));
        List list = this.f280971j;
        int size = list.size();
        i1 i1Var = this.f280949c;
        if (size > 0) {
            Integer num = (Integer) n0.V(list);
            list.remove(num);
            MediaCodec mediaCodec = i1Var.f384831a;
            kotlin.jvm.internal.o.f(mediaCodec, "getMediaCodecImpl(...)");
            kotlin.jvm.internal.o.d(num);
            this.f280973l.onInputBufferAvailable(mediaCodec, num.intValue());
        }
        if (this.f280972k) {
            return;
        }
        i1Var.x();
        this.f280972k = true;
    }
}
