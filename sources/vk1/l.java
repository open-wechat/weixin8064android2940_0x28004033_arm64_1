package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import oh5.f0;
import sj1.z;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f383690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z zVar) {
        super(1);
        this.f383690d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TransferResultInfo result = (TransferResultInfo) obj;
        kotlin.jvm.internal.o.g(result, "result");
        z zVar = this.f383690d;
        if (zVar != null) {
            zVar.b(result);
        }
        return f0.f319900a;
    }
}
