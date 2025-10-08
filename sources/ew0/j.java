package ew0;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class j extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final d f224326e;

    /* renamed from: f, reason: collision with root package name */
    public final f f224327f;

    /* renamed from: g, reason: collision with root package name */
    public m f224328g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f224329h;

    public j(l lVar, d audioDecoder, f audioPlayer) {
        o.g(audioDecoder, "audioDecoder");
        o.g(audioPlayer, "audioPlayer");
        this.f224329h = lVar;
        this.f224326e = audioDecoder;
        this.f224327f = audioPlayer;
    }

    @Override // de5.b, de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.g
    public String getKey() {
        return "MultiFileSilkPlayer-" + this.f224329h.f224332a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r3.f224333b, "decode result is null", null);
        r5 = r11.f224328g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r5 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r5 = r5.f224339a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r5 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r5.length() <= 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r5 != true) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        if (r5 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        r5 = r3.f224338g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (r5 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        r9 = r11.f224328g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
    
        if (r9 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        r10 = r9.f224339a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0075, code lost:
    
        if (r10 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
    
        r6 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0079, code lost:
    
        if (r9 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
    
        r9 = r9.f224340b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007e, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007f, code lost:
    
        ((com.tencent.mm.ui.chatting.component.bi) r5).a(r6, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0084, code lost:
    
        ew0.l.d(r3, false, true, 1, null);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ew0.j.run():void");
    }
}
