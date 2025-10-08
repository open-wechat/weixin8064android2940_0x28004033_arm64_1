package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f320018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320019e;

    /* renamed from: f, reason: collision with root package name */
    public int f320020f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MMFTSImageRecognitionUI mMFTSImageRecognitionUI, Continuation continuation) {
        super(continuation);
        this.f320019e = mMFTSImageRecognitionUI;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f320018d = obj;
        this.f320020f |= Integer.MIN_VALUE;
        return MMFTSImageRecognitionUI.K6(this.f320019e, null, this);
    }
}
