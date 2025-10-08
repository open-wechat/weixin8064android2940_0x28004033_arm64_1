package be3;

import com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class z extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f14822d;

    /* renamed from: e */
    public final /* synthetic */ PalmPrintFrontUI f14823e;

    /* renamed from: f */
    public int f14824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(PalmPrintFrontUI palmPrintFrontUI, Continuation continuation) {
        super(continuation);
        this.f14823e = palmPrintFrontUI;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14822d = obj;
        this.f14824f |= Integer.MIN_VALUE;
        return PalmPrintFrontUI.L6(this.f14823e, this);
    }
}
