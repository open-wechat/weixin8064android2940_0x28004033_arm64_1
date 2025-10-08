package le;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes5.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f297899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(1);
        this.f297899d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m mVar = this.f297899d;
        mVar.getClass();
        m2.j("WebViewExtendInputClient", "onInputDone#onShowKeyboard, fromDoneButton: %b, confirmHold: %b", Boolean.valueOf(zBooleanValue), Boolean.valueOf(mVar.f297910i));
        return f0.f319900a;
    }
}
