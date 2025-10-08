package ek2;

import com.tencent.thumbplayer.api.TPPlayerMsg;
import oh5.f0;
import rd5.t0;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f221945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var) {
        super(2);
        this.f221945d = a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        TPPlayerMsg.TPVideoSeiInfo seiInfo = (TPPlayerMsg.TPVideoSeiInfo) obj2;
        kotlin.jvm.internal.o.g(seiInfo, "seiInfo");
        a0 a0Var = this.f221945d;
        byte[] bArr = seiInfo.seiData;
        ((t0) t0.f344539d).h(new x(iIntValue, bArr, a0Var), "Sei_Message_Handler");
        return f0.f319900a;
    }
}
