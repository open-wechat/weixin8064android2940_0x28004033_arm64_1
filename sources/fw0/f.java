package fw0;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f extends de5.b {

    /* renamed from: e */
    public final ew0.d f233917e;

    /* renamed from: f */
    public final ew0.f f233918f;

    /* renamed from: g */
    public final /* synthetic */ h f233919g;

    public f(h hVar, ew0.d audioDecoder, ew0.f audioPlayer) {
        o.g(audioDecoder, "audioDecoder");
        o.g(audioPlayer, "audioPlayer");
        this.f233919g = hVar;
        this.f233917e = audioDecoder;
        this.f233918f = audioPlayer;
    }

    @Override // de5.b, de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.g
    public String getKey() {
        return "StreamSilkPlayer-" + this.f233919g.f233922a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0044, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r3.f233923b, "decode result is null", null);
        r5 = r3.f233926e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x004d, code lost:
    
        if (r5 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x004f, code lost:
    
        ((com.tencent.mm.ui.chatting.component.gi) r5).b(1.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x005b, code lost:
    
        r5 = r3.f233926e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x005d, code lost:
    
        if (r5 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x005f, code lost:
    
        ((com.tencent.mm.ui.chatting.component.gi) r5).a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0064, code lost:
    
        fw0.h.a(r3, false, true, 1, null);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fw0.f.run():void");
    }
}
