package fw0;

import com.tencent.mm.sdk.platformtools.m2;
import ha4.k;
import ha4.u;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: h, reason: collision with root package name */
    public static int f233921h;

    /* renamed from: a, reason: collision with root package name */
    public final int f233922a;

    /* renamed from: b, reason: collision with root package name */
    public final String f233923b;

    /* renamed from: c, reason: collision with root package name */
    public f f233924c;

    /* renamed from: d, reason: collision with root package name */
    public b f233925d;

    /* renamed from: e, reason: collision with root package name */
    public a f233926e;

    /* renamed from: f, reason: collision with root package name */
    public final ew0.c f233927f;

    /* renamed from: g, reason: collision with root package name */
    public e f233928g;

    public h(boolean z16, int i16, i iVar) {
        z16 = (i16 & 1) != 0 ? true : z16;
        int i17 = f233921h;
        f233921h = i17 + 1;
        this.f233922a = i17;
        this.f233923b = "MicroMsg.MSP.StreamSilkPlayer-" + i17;
        this.f233927f = new ew0.c(z16, new g(this));
    }

    public static void a(h hVar, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        hVar.getClass();
        m2.j(hVar.f233923b, "stopPlay, playingFlag: " + z17, null);
        f fVar = hVar.f233924c;
        if (fVar != null) {
            fVar.c(true);
        }
        hVar.f233924c = null;
        ew0.c cVar = hVar.f233927f;
        cVar.getClass();
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "stop play force " + z16, null);
        cVar.c(z16);
        b bVar = hVar.f233925d;
        if (bVar != null) {
            u uVar = (u) bVar;
            String str = uVar.f260359e;
            m2.j(str, "close", null);
            if (uVar.f260360f != k.f260317e) {
                StringBuilder sb6 = new StringBuilder("set state from ");
                sb6.append(uVar.f260360f);
                sb6.append(" to ");
                k kVar = k.f260319g;
                sb6.append(kVar);
                m2.s(str, sb6.toString(), null);
                uVar.h(kVar);
            }
            uVar.f260362h = null;
            uVar.f260363i.b();
        }
        hVar.f233925d = null;
        e eVar = hVar.f233928g;
        if (eVar != null) {
            eVar.c();
        }
        hVar.f233928g = null;
    }
}
