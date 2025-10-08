package com.tencent.kinda.framework.kindalite;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/tencent/kinda/gen/UseCaseCallback;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class KindaLiteUseCaseWrapper$useCaseCallback$2 extends q implements a {
    final /* synthetic */ KindaLiteUseCaseWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KindaLiteUseCaseWrapper$useCaseCallback$2(KindaLiteUseCaseWrapper kindaLiteUseCaseWrapper) {
        super(0);
        this.this$0 = kindaLiteUseCaseWrapper;
    }

    @Override // di5.a
    public final UseCaseCallback invoke() {
        final KindaLiteUseCaseWrapper kindaLiteUseCaseWrapper = this.this$0;
        return new UseCaseCallback() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteUseCaseWrapper$useCaseCallback$2.1
            @Override // com.tencent.kinda.gen.UseCaseCallback
            public final void call(ITransmitKvData iTransmitKvData) {
                VoidITransmitKvDataCallback voidITransmitKvDataCallback = kindaLiteUseCaseWrapper.callback;
                if (voidITransmitKvDataCallback != null) {
                    voidITransmitKvDataCallback.call(iTransmitKvData);
                }
            }
        };
    }
}
