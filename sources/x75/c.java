package x75;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class c implements k85.c {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f421344a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.plugin.voip.model.e f421345b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f421346c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f421347d;

    public c(x0 audioScope) {
        o.g(audioScope, "audioScope");
        this.f421344a = audioScope;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        o.f(byteBufferAllocateDirect, "allocateDirect(...)");
        this.f421346c = byteBufferAllocateDirect;
    }

    public void a() throws IllegalStateException {
        m2.j("MicroMsg.AudioPlayerImpl", "release: ", null);
        com.tencent.mm.plugin.voip.model.e eVar = this.f421345b;
        if (eVar != null) {
            eVar.e();
        }
        com.tencent.mm.plugin.voip.model.e eVar2 = this.f421345b;
        if (eVar2 != null) {
            eVar2.f();
        }
        this.f421345b = null;
    }

    public boolean b(boolean z16, int i16, int i17, int i18, k85.b audioDataGetter) {
        o.g(audioDataGetter, "audioDataGetter");
        l.d(this.f421344a, null, null, new b(z16, i16, i17, i18, audioDataGetter, this, null), 3, null);
        return true;
    }
}
