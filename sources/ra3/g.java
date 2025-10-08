package ra3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.FLMusicIntType;
import com.tencent.pigeon.mm_foundation.FlutterMusicInfo;
import com.tencent.pigeon.mm_foundation.MusicCallbackApi;
import com.tencent.pigeon.mm_foundation.MusicPlayerApi;
import f74.k8;
import f74.u4;
import gf5.kb0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import pa0.k3;
import vj.i9;
import vj.w8;

/* loaded from: classes9.dex */
public final class g extends n {

    /* renamed from: h */
    public final String f343822h = "MicroMsg.FlutterTingPlayerPlugin";

    /* renamed from: i */
    public final f f343823i = new f(this);

    public final i9 b() {
        bv4.m mVarC = n0.c(i9.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return (i9) mVarC;
    }

    public final FlutterMusicInfo c(kb0 kb0Var) {
        return new FlutterMusicInfo(kb0Var.b(), null, u4.c(kb0Var), null, u4.a(kb0Var), u4.n(kb0Var), u4.d(kb0Var), getDuration(), null, "", null, kb0Var.d().b().c(), kb0Var.d().b().getBizUsername(), null, null, null, 58634, null);
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public FlutterMusicInfo getCurrentMusic() {
        kb0 kb0VarHb = ((k8) b()).Hb();
        return (kb0VarHb == null || !((k8) b()).cb()) ? new FlutterMusicInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null) : c(kb0VarHb);
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public FLMusicIntType getCurrentPosition() {
        return new FLMusicIntType(Long.valueOf(((k8) b()).ma()));
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public FLMusicIntType getDuration() {
        return new FLMusicIntType(Long.valueOf(((k8) b()).fa()));
    }

    @Override // ra3.n, io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MusicPlayerApi.Companion companion = MusicPlayerApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MusicPlayerApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f343831d = new MusicCallbackApi(binaryMessenger2, null, 2, null);
        bv4.m mVarC = n0.c(w8.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((k3) ((w8) mVarC)).aa(this.f343823i);
    }

    @Override // ra3.n, io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MusicPlayerApi.Companion companion = MusicPlayerApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MusicPlayerApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        bv4.m mVarC = n0.c(w8.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((k3) ((w8) mVarC)).da(this.f343823i);
        this.f343831d = null;
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void pause() {
        m2.j(this.f343822h, "pause", null);
        ((k8) b()).lb();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x005b  */
    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void play(com.tencent.pigeon.mm_foundation.FlutterMusicInfo r34) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ra3.g.play(com.tencent.pigeon.mm_foundation.FlutterMusicInfo):void");
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void resume() {
        m2.j(this.f343822h, "resume", null);
        ((k8) b()).Mb();
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void seek(FLMusicIntType time) {
        kotlin.jvm.internal.o.g(time, "time");
        i9 i9VarB = b();
        Long value = time.getValue();
        ((k8) i9VarB).Qb(value != null ? value.longValue() : 0L);
    }

    @Override // ra3.n, com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void stop() {
        m2.j(this.f343822h, "stop", null);
        ((k8) b()).Zb();
    }
}
