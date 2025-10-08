package mm0;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kk.e;
import kotlin.jvm.internal.o;
import qk.d;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final boolean f305856a;

    /* renamed from: b */
    public final boolean f305857b;

    /* renamed from: c */
    public final di5.a f305858c;

    /* renamed from: d */
    public final p f305859d;

    /* renamed from: e */
    public final d f305860e;

    /* renamed from: f */
    public final List f305861f;

    /* renamed from: g */
    public final List f305862g;

    /* renamed from: h */
    public final List f305863h;

    /* renamed from: i */
    public volatile boolean f305864i;

    /* renamed from: j */
    public volatile boolean f305865j;

    /* renamed from: k */
    public volatile boolean f305866k;

    /* renamed from: l */
    public final String f305867l;

    /* renamed from: m */
    public final Object f305868m;

    /* renamed from: n */
    public final Object f305869n;

    /* renamed from: o */
    public int f305870o;

    /* renamed from: p */
    public int f305871p;

    /* renamed from: q */
    public boolean f305872q;

    /* renamed from: r */
    public boolean f305873r;

    /* renamed from: s */
    public final Runnable f305874s;

    /* renamed from: t */
    public int f305875t;

    public c(int i16, int i17, boolean z16, boolean z17, di5.a frameMix, p frameMixEnd) {
        o.g(frameMix, "frameMix");
        o.g(frameMixEnd, "frameMixEnd");
        this.f305856a = z16;
        this.f305857b = z17;
        this.f305858c = frameMix;
        this.f305859d = frameMixEnd;
        d dVar = new d();
        this.f305860e = dVar;
        this.f305861f = Collections.synchronizedList(new ArrayList());
        this.f305862g = Collections.synchronizedList(new ArrayList());
        this.f305863h = Collections.synchronizedList(new ArrayList());
        this.f305867l = "MicroMsg.AudioMixCodec";
        this.f305868m = new Object();
        this.f305869n = new Object();
        m2.j("MicroMsg.AudioMixCodec", "init AudioMixCodec, sampleRate:" + i16 + ", channels:" + i17 + ", mixBackground:" + z16 + ", mixMusic:" + z17, null);
        int i18 = i17 * 2048;
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17), 2};
        int i19 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioSyncMixController", "init, outSample:%d, outChannel:%d, outBitDepth:%d", objArr);
        dVar.f337728a = i16;
        dVar.f337729b = i17;
        dVar.f337730c = 2;
        dVar.f337731d = i18;
        if (i18 <= 0) {
            dVar.f337731d = ((((i16 * i17) * 16) * 20) / 8) / 1000;
        }
        this.f305874s = new a(this);
    }

    public static final void a(c cVar) {
        boolean z16;
        List pcmDataList = cVar.f305863h;
        o.f(pcmDataList, "pcmDataList");
        synchronized (pcmDataList) {
            cVar.f305863h.clear();
            m2.j(cVar.f305867l, "getAudioData, background:" + cVar.f305861f.size() + ", music:" + cVar.f305862g.size(), null);
            if (cVar.f305856a && cVar.f305861f.size() > 0) {
                e eVar = (e) cVar.f305861f.get(0);
                byte[] pcmData = eVar.f290825f;
                o.f(pcmData, "pcmData");
                int length = pcmData.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        z16 = false;
                        break;
                    }
                    if (pcmData[i16] != 0) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
                if (!(!z16) || (cVar.f305856a && !cVar.f305857b)) {
                    cVar.f305863h.add(eVar);
                } else {
                    m2.j(cVar.f305867l, "getAudioData background data zero", null);
                }
                cVar.f305861f.remove(eVar);
            }
            if (cVar.f305857b && cVar.f305862g.size() > 0) {
                e eVar2 = (e) cVar.f305862g.get(0);
                cVar.f305863h.add(eVar2);
                cVar.f305862g.remove(eVar2);
            }
            String str = cVar.f305867l;
            StringBuilder sb6 = new StringBuilder();
            sb6.append("get audio data num ");
            int i17 = cVar.f305875t;
            cVar.f305875t = i17 + 1;
            sb6.append(i17);
            m2.j(str, sb6.toString(), null);
        }
    }

    public static final void b(c cVar) {
        List pcmDataList = cVar.f305863h;
        o.f(pcmDataList, "pcmDataList");
        synchronized (pcmDataList) {
            m2.j(cVar.f305867l, "the mix thread running mix " + cVar.f305875t + " pcmDataListSize: " + cVar.f305863h.size() + ", mixBackground:" + cVar.f305856a + ", mixMusic:" + cVar.f305857b, null);
            if (cVar.f305863h.size() > 0) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(cVar.f305863h);
                byte[] bArrA = cVar.f305860e.a(arrayList);
                if (bArrA != null) {
                    boolean z17 = cVar.f305857b;
                    long j16 = 0;
                    if (z17) {
                        List<e> pcmDataList2 = cVar.f305863h;
                        o.f(pcmDataList2, "pcmDataList");
                        synchronized (pcmDataList2) {
                            for (e eVar : pcmDataList2) {
                                if (o.b(eVar.f290820a, "music")) {
                                    j16 = eVar.f290824e;
                                    m2.j(cVar.f305867l, "get pts from music: " + j16, null);
                                }
                            }
                        }
                        m2.j(cVar.f305867l, "mix finish pcm frame size: " + bArrA.length + ", pts:" + j16 + ", cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                        cVar.f305859d.invoke(bArrA, Long.valueOf(j16));
                    } else {
                        if (cVar.f305856a && !z17) {
                            List<e> pcmDataList3 = cVar.f305863h;
                            o.f(pcmDataList3, "pcmDataList");
                            synchronized (pcmDataList3) {
                                for (e eVar2 : pcmDataList3) {
                                    if (o.b(eVar2.f290820a, "background")) {
                                        j16 = eVar2.f290824e;
                                        m2.j(cVar.f305867l, "get pts from background: " + j16, null);
                                    }
                                }
                            }
                        }
                        m2.j(cVar.f305867l, "mix finish pcm frame size: " + bArrA.length + ", pts:" + j16 + ", cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                        cVar.f305859d.invoke(bArrA, Long.valueOf(j16));
                    }
                }
            }
        }
    }

    public final boolean c(byte[] pcmData, String audioId, long j16, int i16, int i17) {
        o.g(pcmData, "pcmData");
        o.g(audioId, "audioId");
        synchronized (this.f305868m) {
            try {
                m2.j(this.f305867l, "pcmData len:" + pcmData.length + ", audioId:" + audioId + ", sampleRate:" + i16 + ", channelCount:" + i17 + ", pts:" + j16, null);
                e eVar = new e();
                eVar.f290820a = audioId;
                eVar.f290825f = pcmData;
                eVar.f290821b = i16;
                eVar.f290822c = i17;
                eVar.f290824e = j16;
                if (o.b(audioId, "background")) {
                    m2.j(this.f305867l, "input the background data num = " + this.f305861f.size(), null);
                    this.f305861f.add(eVar);
                    String str = this.f305867l;
                    StringBuilder sb6 = new StringBuilder("input background data:");
                    int i18 = this.f305870o;
                    this.f305870o = i18 + 1;
                    sb6.append(i18);
                    m2.j(str, sb6.toString(), null);
                } else if (o.b(audioId, "music")) {
                    m2.j(this.f305867l, "input the music data num = " + this.f305862g.size(), null);
                    this.f305862g.add(eVar);
                    String str2 = this.f305867l;
                    StringBuilder sb7 = new StringBuilder("input music data:");
                    int i19 = this.f305871p;
                    this.f305871p = i19 + 1;
                    sb7.append(i19);
                    m2.j(str2, sb7.toString(), null);
                }
                boolean z16 = this.f305857b;
                try {
                    if (z16 && this.f305856a) {
                        if (this.f305862g.size() >= 1 && this.f305861f.size() >= 1) {
                            m2.j(this.f305867l, "notify mix", null);
                            this.f305868m.notifyAll();
                        }
                    } else if ((z16 || this.f305856a) && (this.f305862g.size() >= 1 || this.f305861f.size() >= 1)) {
                        m2.j(this.f305867l, "notify mix", null);
                        this.f305868m.notifyAll();
                    }
                } catch (Exception unused) {
                }
            } catch (Exception e16) {
                m2.n(this.f305867l, e16, "", new Object[0]);
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxPcmFrameMixFailed", null);
                g0.INSTANCE.B(986L, 24L, 1L);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "inputEnd, audioId:"
            java.lang.String r1 = "audioId"
            kotlin.jvm.internal.o.g(r6, r1)
            java.lang.Object r1 = r5.f305868m
            monitor-enter(r1)
            java.lang.String r2 = r5.f305867l     // Catch: java.lang.Throwable -> L7a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L7a
            r3.append(r6)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = ", mixBackground:"
            r3.append(r0)     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r5.f305856a     // Catch: java.lang.Throwable -> L7a
            r3.append(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = ", mixMusic:"
            r3.append(r0)     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r5.f305857b     // Catch: java.lang.Throwable -> L7a
            r3.append(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L7a
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = "background"
            boolean r0 = kotlin.jvm.internal.o.b(r6, r0)     // Catch: java.lang.Throwable -> L7a
            r2 = 1
            if (r0 == 0) goto L3b
            r5.f305872q = r2     // Catch: java.lang.Throwable -> L7a
        L3b:
            java.lang.String r0 = "music"
            boolean r6 = kotlin.jvm.internal.o.b(r6, r0)     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L45
            r5.f305873r = r2     // Catch: java.lang.Throwable -> L7a
        L45:
            boolean r6 = r5.f305856a     // Catch: java.lang.Throwable -> L7a
            r0 = 0
            if (r6 == 0) goto L57
            boolean r4 = r5.f305857b     // Catch: java.lang.Throwable -> L7a
            if (r4 == 0) goto L57
            boolean r6 = r5.f305873r     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L68
            boolean r6 = r5.f305872q     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L68
            goto L5d
        L57:
            if (r6 == 0) goto L5f
            boolean r6 = r5.f305872q     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L5f
        L5d:
            r0 = r2
            goto L68
        L5f:
            boolean r6 = r5.f305857b     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L68
            boolean r6 = r5.f305873r     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L68
            goto L5d
        L68:
            if (r0 == 0) goto L78
            r5.f305866k = r2     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7a
            java.lang.String r6 = r5.f305867l     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7a
            java.lang.String r0 = "notify mix"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r3)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7a
            java.lang.Object r6 = r5.f305868m     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7a
            r6.notifyAll()     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7a
        L78:
            monitor-exit(r1)
            return
        L7a:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: mm0.c.d(java.lang.String):void");
    }
}
