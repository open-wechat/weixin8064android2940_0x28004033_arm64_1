package kk3;

import com.tencent.mm.sdk.platformtools.r4;
import rg0.j1;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f290911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f290911d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        this.f290911d.getClass();
        if (j1.b().n() && j1.b().n()) {
            str = j1.b().j() + "#editor_audio_mmkv";
        } else {
            str = "editor_audio_mmkv";
        }
        return r4.H(str);
    }
}
