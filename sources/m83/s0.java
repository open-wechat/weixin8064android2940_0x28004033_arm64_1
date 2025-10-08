package m83;

import com.tencent.mm.sdk.platformtools.q3;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f303501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q83.g f303502e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, q83.g gVar) {
        super(3);
        this.f303501d = v0Var;
        this.f303502e = gVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ByteBuffer data = (ByteBuffer) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(data, "data");
        q3 sendData = this.f303501d.getSendData();
        if (sendData != null) {
            sendData.post(new r0(this.f303502e, data, iIntValue, iIntValue2));
        }
        return oh5.f0.f319900a;
    }
}
