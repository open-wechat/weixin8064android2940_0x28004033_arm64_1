package fw0;

import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;
import dw0.f0;
import ew0.m;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;

/* loaded from: classes13.dex */
public final class e implements ew0.d {

    /* renamed from: g, reason: collision with root package name */
    public static int f233909g;

    /* renamed from: h, reason: collision with root package name */
    public static int f233910h;

    /* renamed from: a, reason: collision with root package name */
    public final b f233911a;

    /* renamed from: b, reason: collision with root package name */
    public final String f233912b;

    /* renamed from: c, reason: collision with root package name */
    public int f233913c;

    /* renamed from: d, reason: collision with root package name */
    public f0 f233914d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f233915e;

    /* renamed from: f, reason: collision with root package name */
    public long f233916f;

    public e(b dataSource) {
        o.g(dataSource, "dataSource");
        this.f233911a = dataSource;
        int i16 = f233909g;
        f233909g = i16 + 1;
        String str = "MicroMsg.MSP.StreamSilkDecoder-" + i16;
        this.f233912b = str;
        this.f233915e = new byte[100];
        synchronized (i0.a(e.class)) {
            f233910h++;
            m2.j(str, "Increment reference count: " + f233910h, null);
        }
    }

    @Override // ew0.d
    public m a() {
        return (m) l.f(null, new c(this, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fw0.e.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c() {
        m2.j(this.f233912b, "uninit", null);
        synchronized (i0.a(e.class)) {
            f233910h--;
            m2.j(this.f233912b, "Decrement reference count: " + f233910h, null);
            if (f233910h == 0) {
                m2.j(this.f233912b, "Reference count is zero, releasing resources", null);
                m2.s(this.f233912b, "uninitDecoder " + this.f233914d, null);
                f0 f0Var = this.f233914d;
                if (f0Var != null) {
                    MediaRecorder.StreamSilkDecUnInit(f0Var.f216605a);
                }
                this.f233914d = null;
            }
        }
    }
}
