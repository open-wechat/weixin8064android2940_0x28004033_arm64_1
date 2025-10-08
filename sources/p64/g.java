package p64;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f325340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        super(0);
        this.f325340d = checkResUpdateCacheFileEvent;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            y yVar = y.f325504a;
            String filePath = this.f325340d.f51400g.f214048c;
            kotlin.jvm.internal.o.f(filePath, "filePath");
            yVar.b0(filePath);
        } catch (Throwable th6) {
            m2.n("MicroMsg.TextStatus.StatusIconHelper", th6, "updateRes exception", new Object[0]);
        }
        ql3.f.INSTANCE.idkeyStat(1629L, 9L, 1L, false);
        return oh5.f0.f319900a;
    }
}
