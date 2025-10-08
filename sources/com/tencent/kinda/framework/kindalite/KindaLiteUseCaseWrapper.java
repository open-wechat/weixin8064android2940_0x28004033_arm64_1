package com.tencent.kinda.framework.kindalite;

import com.tencent.kinda.gen.IKindaLiteUseCaseWrapper;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007\u00a2\u0006\u0004\b\u0014\u0010\u0015J&\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCaseWrapper;", "Lcom/tencent/kinda/gen/IKindaLiteUseCaseWrapper;", "", "url", "Lcom/tencent/kinda/gen/ITransmitKvData;", "data", "Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;", "callback", "Loh5/f0;", "startKindaLiteUseCaseImpl", "Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "kindaLiteUseCase", "Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;", "Lcom/tencent/kinda/gen/UseCaseCallback;", "useCaseCallback$delegate", "Loh5/g;", "getUseCaseCallback", "()Lcom/tencent/kinda/gen/UseCaseCallback;", "useCaseCallback", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaLiteUseCaseWrapper implements IKindaLiteUseCaseWrapper {
    private static final String TAG = "KindaLiteUseCaseWrapper";
    private VoidITransmitKvDataCallback callback;

    /* renamed from: useCaseCallback$delegate, reason: from kotlin metadata */
    private final g useCaseCallback = h.a(new KindaLiteUseCaseWrapper$useCaseCallback$2(this));
    private KindaLiteUseCase kindaLiteUseCase = new KindaLiteUseCase();

    private final UseCaseCallback getUseCaseCallback() {
        return (UseCaseCallback) this.useCaseCallback.getValue();
    }

    @Override // com.tencent.kinda.gen.IKindaLiteUseCaseWrapper
    public void startKindaLiteUseCaseImpl(String str, ITransmitKvData iTransmitKvData, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        if (str == null || iTransmitKvData == null) {
            m2.s(TAG, "url or data is null", null);
            return;
        }
        this.callback = voidITransmitKvDataCallback;
        KindaLiteUseCase kindaLiteUseCase = this.kindaLiteUseCase;
        if (kindaLiteUseCase != null) {
            KindaLiteUseCase.start$default(kindaLiteUseCase, str, iTransmitKvData, getUseCaseCallback(), false, 8, null);
        }
    }
}
