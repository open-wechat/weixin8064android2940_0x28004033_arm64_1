package uw0;

import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes9.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f376321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(long j16) {
        super(0);
        this.f376321d = j16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new PlayVoiceData(this.f376321d, "", 1), xw0.e.class, xw0.b.f427948d);
        return oh5.f0.f319900a;
    }
}
