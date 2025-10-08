package q23;

import com.tencent.mm.libwxaudio.WxAudioNative;

/* loaded from: classes8.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f332643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(b1 b1Var, boolean z16) {
        super(0);
        this.f332642d = b1Var;
        this.f332643e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        WxAudioNative wxAudioNative = this.f332642d.f332571v;
        if (wxAudioNative != null) {
            wxAudioNative.setMute(this.f332643e);
        }
        return oh5.f0.f319900a;
    }
}
