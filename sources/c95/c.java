package c95;

import android.util.SparseArray;
import com.tencent.mm.plugin.voipmp.platform.f0;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final l95.b f21101a;

    /* renamed from: b */
    public final b f21102b;

    /* renamed from: c */
    public final f0 f21103c;

    /* renamed from: d */
    public final SparseArray f21104d;

    public c(l95.b bufferManager, b resultHandler) {
        o.g(bufferManager, "bufferManager");
        o.g(resultHandler, "resultHandler");
        this.f21101a = bufferManager;
        this.f21102b = resultHandler;
        this.f21103c = f0.f167272b;
        this.f21104d = new SparseArray();
    }

    public final void a(ByteBuffer data, int i16, int i17, int i18, l ret) {
        o.g(data, "data");
        o.g(ret, "ret");
        ret.invoke(Integer.valueOf(this.f21103c.A(data, data.remaining(), i16, i17, i18)));
    }

    public final int b(int i16, ByteBuffer parameter, int i17) {
        o.g(parameter, "parameter");
        return this.f21103c.C(i16, parameter, i17);
    }
}
