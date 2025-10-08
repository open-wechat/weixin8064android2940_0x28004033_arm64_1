package q23;

import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.wemedia.WeMediaBinding;

/* loaded from: classes8.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(b1 b1Var) {
        super(0);
        this.f332632d = b1Var;
    }

    @Override // di5.a
    public Object invoke() {
        b1 b1Var = this.f332632d;
        WxAudioNative wxAudioNative = b1Var.f332571v;
        if (wxAudioNative != null) {
            wxAudioNative.forceResumeAllPlayer(false);
        }
        WeMediaBinding weMediaBinding = b1Var.f332572w;
        if (weMediaBinding != null) {
            weMediaBinding.onForeground();
        }
        return oh5.f0.f319900a;
    }
}
