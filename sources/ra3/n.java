package ra3;

import ca3.t;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.musicchat.model.FlutterMusicPlayerPlugin$musicPlayerListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.pigeon.mm_foundation.FLMusicIntType;
import com.tencent.pigeon.mm_foundation.FlutterMusicInfo;
import com.tencent.pigeon.mm_foundation.MusicCallbackApi;
import com.tencent.pigeon.mm_foundation.MusicPlayerApi;
import dl.ik;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import iv0.r;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ra3.j;
import ra3.l;
import ra3.n;
import rg0.j1;

/* loaded from: classes9.dex */
public class n implements MusicPlayerApi, FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public MusicCallbackApi f343831d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f343832e;

    /* renamed from: f, reason: collision with root package name */
    public final FlutterMusicPlayerPlugin$musicPlayerListener$1 f343833f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.music.player.base.k f343834g;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.musicchat.model.FlutterMusicPlayerPlugin$musicPlayerListener$1] */
    public n() {
        final b0 b0Var = b0.f50648d;
        this.f343833f = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.musicchat.model.FlutterMusicPlayerPlugin$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FlutterMusicInfo flutterMusicInfoA;
                MusicCallbackApi musicCallbackApi;
                MusicCallbackApi musicCallbackApi2;
                MusicCallbackApi musicCallbackApi3;
                MusicCallbackApi musicCallbackApi4;
                MusicCallbackApi musicCallbackApi5;
                MusicCallbackApi musicCallbackApi6;
                MusicCallbackApi musicCallbackApi7;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                ik ikVar = event.f51857g;
                if (ikVar == null) {
                    return false;
                }
                n nVar = this.f142042d;
                nVar.getClass();
                m2.j("MicroMsg.FlutterMusicPlayerPlugin", "callback: player " + ikVar.f213155a, null);
                int i16 = ikVar.f213155a;
                if (i16 == 0) {
                    r rVar = ikVar.f213156b;
                    flutterMusicInfoA = rVar != null ? nVar.a(rVar) : null;
                    if (flutterMusicInfoA == null || (musicCallbackApi = nVar.f343831d) == null) {
                        return false;
                    }
                    musicCallbackApi.onStartPlay(flutterMusicInfoA, new j(nVar));
                    return false;
                }
                if (i16 == 1) {
                    r rVar2 = ikVar.f213156b;
                    flutterMusicInfoA = rVar2 != null ? nVar.a(rVar2) : null;
                    if (flutterMusicInfoA == null || (musicCallbackApi2 = nVar.f343831d) == null) {
                        return false;
                    }
                    musicCallbackApi2.onResumePlay(flutterMusicInfoA, new j(nVar));
                    return false;
                }
                if (i16 == 2) {
                    r rVar3 = ikVar.f213156b;
                    flutterMusicInfoA = rVar3 != null ? nVar.a(rVar3) : null;
                    if (flutterMusicInfoA == null || (musicCallbackApi3 = nVar.f343831d) == null) {
                        return false;
                    }
                    musicCallbackApi3.onStopPlay(flutterMusicInfoA, new j(nVar));
                    return false;
                }
                if (i16 == 3) {
                    r rVar4 = ikVar.f213156b;
                    flutterMusicInfoA = rVar4 != null ? nVar.a(rVar4) : null;
                    if (flutterMusicInfoA == null || (musicCallbackApi4 = nVar.f343831d) == null) {
                        return false;
                    }
                    musicCallbackApi4.onPausePlay(flutterMusicInfoA, l.f343829d);
                    return false;
                }
                if (i16 == 7) {
                    r rVar5 = ikVar.f213156b;
                    flutterMusicInfoA = rVar5 != null ? nVar.a(rVar5) : null;
                    if (flutterMusicInfoA == null || (musicCallbackApi5 = nVar.f343831d) == null) {
                        return false;
                    }
                    musicCallbackApi5.onEndedPlay(flutterMusicInfoA, new j(nVar));
                    return false;
                }
                if (i16 == 8) {
                    r rVar6 = ikVar.f213156b;
                    flutterMusicInfoA = rVar6 != null ? nVar.a(rVar6) : null;
                    if (flutterMusicInfoA == null || (musicCallbackApi6 = nVar.f343831d) == null) {
                        return false;
                    }
                    musicCallbackApi6.onSeeked(flutterMusicInfoA, new j(nVar));
                    return false;
                }
                if (i16 != 12) {
                    return false;
                }
                r rVar7 = ikVar.f213156b;
                flutterMusicInfoA = rVar7 != null ? nVar.a(rVar7) : null;
                if (flutterMusicInfoA == null || (musicCallbackApi7 = nVar.f343831d) == null) {
                    return false;
                }
                musicCallbackApi7.onSeeking(flutterMusicInfoA, new j(nVar));
                return false;
            }
        };
        this.f343834g = new m(this);
    }

    public final FlutterMusicInfo a(r rVar) {
        String str = rVar.P;
        String str2 = rVar.f272611h;
        String str3 = rVar.f272620t;
        String str4 = rVar.f272616p;
        String str5 = rVar.f272613m;
        String str6 = rVar.f272617q;
        return new FlutterMusicInfo(rVar.f272608e, null, str2, null, str3, str4, str5, getDuration(), str, str6, null, null, null, null, null, null, 64522, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean canPlayMusic() {
        /*
            r6 = this;
            java.lang.Class<ha0.e> r0 = ha0.e.class
            bv4.m r0 = bv4.n0.c(r0)
            ha0.e r0 = (ha0.e) r0
            hv4.k r0 = (hv4.k) r0
            boolean r0 = r0.da()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1d
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r3 = 2131769862(0x7f103a06, float:1.917101E38)
            java.lang.String r0 = r0.getString(r3)
            goto Ld1
        L1d:
            boolean r0 = gp.b.a()
            r3 = 2131769865(0x7f103a09, float:1.9171017E38)
            if (r0 == 0) goto L2e
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r0 = r0.getString(r3)
            goto Ld1
        L2e:
            java.lang.Class<lb0.n> r0 = lb0.n.class
            bv4.m r4 = bv4.n0.c(r0)
            lb0.n r4 = (lb0.n) r4
            kb0.r r4 = (kb0.r) r4
            r4.getClass()
            boolean r4 = nd4.p0.f()
            if (r4 != 0) goto Lc8
            bv4.m r4 = bv4.n0.c(r0)
            lb0.n r4 = (lb0.n) r4
            kb0.r r4 = (kb0.r) r4
            r4.getClass()
            boolean r4 = nd4.p0.d()
            if (r4 != 0) goto Lc8
            boolean r4 = gp.b.H()
            if (r4 != 0) goto Lc8
            boolean r4 = gp.b.d()
            if (r4 == 0) goto L60
            goto Lc8
        L60:
            bv4.m r0 = bv4.n0.c(r0)
            lb0.n r0 = (lb0.n) r0
            kb0.r r0 = (kb0.r) r0
            r0.getClass()
            boolean r0 = nd4.p0.e()
            if (r0 != 0) goto Lc1
            java.lang.Class<com.tencent.mm.plugin.appbrand.backgroundrunning.x0> r0 = com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class
            boolean r4 = bv4.n0.h(r0)
            r5 = 0
            if (r4 == 0) goto La8
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.backgroundrunning.x0 r0 = (com.tencent.mm.plugin.appbrand.backgroundrunning.x0) r0
            com.tencent.mm.plugin.appbrand.backgroundrunning.b1 r0 = (com.tencent.mm.plugin.appbrand.backgroundrunning.b1) r0
            java.util.List r0 = r0.fa()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L8c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto La8
            java.lang.Object r4 = r0.next()
            com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp r4 = (com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp) r4
            int r4 = r4.f72506f
            r4 = r4 & r2
            int r4 = r4 << 2
            if (r4 <= 0) goto L8c
            java.lang.String r0 = "MicroMsg.FlutterMusicPlayerPlugin"
            java.lang.String r4 = "isAnyAppInVOIP, already exist wxa using VOIP"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r5)
            r0 = r2
            goto La9
        La8:
            r0 = r1
        La9:
            if (r0 == 0) goto Lac
            goto Lc1
        Lac:
            boolean r0 = gp.b.l(r5, r1)
            if (r0 != 0) goto Lb7
            gp.b.r()
            r0 = r5
            goto Ld1
        Lb7:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r3 = 2131769859(0x7f103a03, float:1.9171005E38)
            java.lang.String r0 = r0.getString(r3)
            goto Ld1
        Lc1:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r0 = r0.getString(r3)
            goto Ld1
        Lc8:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r3 = 2131769866(0x7f103a0a, float:1.9171019E38)
            java.lang.String r0 = r0.getString(r3)
        Ld1:
            if (r0 == 0) goto Le7
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r3 == 0) goto Lda
            return r2
        Lda:
            rd5.u0 r2 = rd5.t0.f344539d
            ra3.k r3 = new ra3.k
            r3.<init>(r0)
            rd5.t0 r2 = (rd5.t0) r2
            r2.B(r3)
            return r1
        Le7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ra3.n.canPlayMusic():boolean");
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void clearHistory() {
        r4.H("musicHistory_config" + j1.b().j()).putString("musicHistory", "");
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public FlutterMusicInfo getCurrentMusic() {
        r rVarB = iv0.m.b();
        return (rVarB == null || !iv0.m.c()) ? new FlutterMusicInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null) : a(rVarB);
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public FLMusicIntType getCurrentPosition() {
        return new FLMusicIntType(Long.valueOf(iv0.m.a().f272600b));
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public FLMusicIntType getDuration() {
        return new FLMusicIntType(Long.valueOf(iv0.m.a().f272599a));
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public String getHistory() {
        String string = r4.H("musicHistory_config" + j1.b().j()).getString("musicHistory", "");
        return string != null ? string : "";
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MusicPlayerApi.Companion companion = MusicPlayerApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MusicPlayerApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        alive();
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f343831d = new MusicCallbackApi(binaryMessenger2, null, 2, null);
        com.tencent.mm.plugin.music.player.base.l lVarA = t.g().a();
        com.tencent.mm.plugin.music.player.base.k kVar = this.f343834g;
        ja3.b bVar = (ja3.b) lVarA;
        if (kVar == null) {
            bVar.getClass();
            return;
        }
        LinkedList linkedList = bVar.f278928j;
        if (linkedList.contains(kVar)) {
            return;
        }
        linkedList.add(kVar);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MusicPlayerApi.Companion companion = MusicPlayerApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MusicPlayerApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        dead();
        ((ja3.b) t.g().a()).u(this.f343834g);
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void pause() {
        m2.j("MicroMsg.FlutterMusicPlayerPlugin", "pause: ", null);
        iv0.m.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void play(com.tencent.pigeon.mm_foundation.FlutterMusicInfo r19) {
        /*
            r18 = this;
            java.lang.String r0 = "info"
            r1 = r19
            kotlin.jvm.internal.o.g(r1, r0)
            java.lang.Class<jv0.i> r0 = jv0.i.class
            bv4.m r0 = bv4.n0.c(r0)
            jv0.i r0 = (jv0.i) r0
            da3.j1 r0 = (da3.j1) r0
            r0.getClass()
            da3.b1 r0 = da3.b1.f209429a
            da3.e1 r0 = da3.b1.f209430b
            boolean r0 = r0.B1()
            r2 = 1
            if (r0 == 0) goto L22
            da3.q0.b(r2)
        L22:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "play "
            r0.<init>(r3)
            java.lang.String r3 = r19.getMusicId()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "MicroMsg.FlutterMusicPlayerPlugin"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            java.lang.String r0 = r19.getMusicId()
            if (r0 == 0) goto L54
            java.lang.String r3 = r19.getMusicId()
            if (r3 == 0) goto L4f
            int r3 = r3.length()
            if (r3 <= 0) goto L4e
            goto L4f
        L4e:
            r2 = 0
        L4f:
            if (r2 == 0) goto L52
            r4 = r0
        L52:
            if (r4 != 0) goto L69
        L54:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r19.getMid()
            r0.append(r2)
            java.lang.String r2 = "_send_music_in_chat"
            r0.append(r2)
            java.lang.String r4 = r0.toString()
        L69:
            r12 = r4
            wq4.rh4 r0 = new wq4.rh4
            r0.<init>()
            java.lang.String r2 = r19.getCoverUrl()
            r3 = 13
            r0.set(r3, r2)
            java.lang.String r2 = r19.getCoverUrl()
            r3 = 16
            r0.set(r3, r2)
            java.lang.String r2 = r19.getSongName()
            r3 = 14
            r0.set(r3, r2)
            java.lang.String r2 = r19.getLyric()
            r3 = 15
            r0.set(r3, r2)
            java.lang.String r2 = r19.getMid()
            r3 = 11
            r0.set(r3, r2)
            java.lang.String r2 = r19.getCoverUrl()
            r3 = 2
            r0.set(r3, r2)
            iv0.t r17 = iv0.t.a(r12, r0)
            r5 = 15
            java.lang.String r6 = r19.getCoverUrl()
            java.lang.String r7 = r19.getSongName()
            java.lang.String r0 = r19.getSinger()
            java.lang.String r2 = ""
            if (r0 != 0) goto Lbc
            r8 = r2
            goto Lbd
        Lbc:
            r8 = r0
        Lbd:
            java.lang.String r0 = r19.getWebUrl()
            if (r0 != 0) goto Lc5
            r9 = r2
            goto Lc6
        Lc5:
            r9 = r0
        Lc6:
            java.lang.String r10 = ""
            java.lang.String r11 = r19.getDataUrl()
            rg0.b0 r0 = rg0.j1.u()
            java.lang.String r13 = r0.e()
            java.lang.String r14 = ""
            java.lang.String r15 = ""
            java.lang.String r16 = r19.getAppid()
            iv0.r r0 = iv0.u.b(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r18
            boolean r2 = r1.f343832e
            r0.N = r2
            iv0.m.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ra3.n.play(com.tencent.pigeon.mm_foundation.FlutterMusicInfo):void");
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void resume() {
        m2.j("MicroMsg.FlutterMusicPlayerPlugin", "resume: ", null);
        iv0.m.g();
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void seek(FLMusicIntType time) {
        kotlin.jvm.internal.o.g(time, "time");
        Long value = time.getValue();
        iv0.m.h(value != null ? (int) value.longValue() : 0);
    }

    @Override // com.tencent.pigeon.mm_foundation.MusicPlayerApi
    public void stop() {
        m2.j("MicroMsg.FlutterMusicPlayerPlugin", "stop: ", null);
        iv0.m.j();
    }
}
