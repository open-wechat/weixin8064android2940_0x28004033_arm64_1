package ug5;

import com.tme.karaoke.lib_singreverb.ReverbNativeBridge;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e implements a {

    /* renamed from: a, reason: collision with root package name */
    public final l f372935a;

    /* renamed from: b, reason: collision with root package name */
    public final ReverbNativeBridge f372936b = new ReverbNativeBridge();

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f372937c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f372938d;

    public e(l lVar) {
        this.f372935a = lVar;
    }

    public boolean a(c type) {
        o.g(type, "type");
        ReverbNativeBridge.Companion.getClass();
        return ReverbNativeBridge.loadRet && this.f372936b.setReverbId(type.f372932d);
    }
}
