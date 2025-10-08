package t81;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f362302d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return (AudioManager) a3.f181960a.getSystemService("audio");
    }
}
