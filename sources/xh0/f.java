package xh0;

import android.media.AudioManager;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f423633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(t tVar) {
        super(0);
        this.f423633d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f423633d.f423675d.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }
}
