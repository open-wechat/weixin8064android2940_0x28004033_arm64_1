package xh0;

import android.media.AudioManager;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f423639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t tVar) {
        super(0);
        this.f423639d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(((AudioManager) ((oh5.n) this.f423639d.f423691w).getValue()).getStreamMaxVolume(3));
    }
}
