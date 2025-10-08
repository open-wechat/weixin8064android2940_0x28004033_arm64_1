package ob4;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jm0.b f317727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(y yVar, jm0.b bVar) {
        super(2);
        this.f317726d = yVar;
        this.f317727e = bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        int iIntValue = ((Number) obj2).intValue();
        m2.j("MicroMsg.VLogRemuxer", "on frame decode, pts:" + jLongValue + ", frameCount:" + iIntValue + ", remuxForThumb:" + this.f317726d.f317755t, null);
        if (iIntValue != 0) {
            this.f317727e.a(jLongValue);
        }
        return f0.f319900a;
    }
}
