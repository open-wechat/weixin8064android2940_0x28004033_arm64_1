package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import mh4.l2;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320013d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        String str = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).f354297d;
        if (!(str.length() == 0)) {
            return str;
        }
        int i16 = MMFTSImageRecognitionUI.G;
        return l2.f(this.f320013d.T6());
    }
}
