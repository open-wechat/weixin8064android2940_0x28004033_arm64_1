package ew0;

import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;
import dw0.v;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes13.dex */
public final class l {

    /* renamed from: h */
    public static int f224331h;

    /* renamed from: a */
    public final int f224332a;

    /* renamed from: b */
    public final String f224333b;

    /* renamed from: c */
    public j f224334c;

    /* renamed from: d */
    public final i f224335d;

    /* renamed from: e */
    public final c f224336e;

    /* renamed from: f */
    public volatile boolean f224337f;

    /* renamed from: g */
    public e f224338g;

    public l(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? true : z16;
        int i17 = f224331h;
        f224331h = i17 + 1;
        this.f224332a = i17;
        this.f224333b = "MicroMsg.MSP.MultiFileSilkPlayer-" + i17;
        this.f224335d = new i();
        this.f224336e = new c(z16, new k(this));
    }

    public static void d(l lVar, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        m2.j(lVar.f224333b, "stopPlay, playingFlag: " + z17, null);
        lVar.f224337f = z17;
        j jVar = lVar.f224334c;
        if (jVar != null) {
            jVar.c(true);
        }
        lVar.f224334c = null;
        c cVar = lVar.f224336e;
        cVar.getClass();
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "stop play force " + z16, null);
        cVar.c(z16);
        i iVar = lVar.f224335d;
        iVar.getClass();
        m2.j("MicroMsg.MSP.MultiFileSilkDecoder", "release", null);
        m2.j("MicroMsg.MSP.MultiFileSilkDecoder", "reset", null);
        iVar.f224324b = null;
        g gVar = iVar.f224325c;
        if (gVar != null) {
            m2.j(gVar.f224313b, "decoder uninit", null);
            gVar.f224318g = false;
            v vVar = gVar.f224314c;
            if (vVar != null) {
                MediaRecorder.SilkDecUnInit(vVar.f216731a);
            }
        }
        iVar.f224325c = null;
    }

    public final void a(String path) {
        o.g(path, "path");
        m2.j(this.f224333b, "appendFile: ".concat(path), null);
        i iVar = this.f224335d;
        iVar.getClass();
        m2.j("MicroMsg.MSP.MultiFileSilkDecoder", "appendFile ".concat(path), null);
        ArrayList arrayList = (ArrayList) iVar.f224323a;
        arrayList.add(new h(path, arrayList.size(), 0L, 4, null));
        if (this.f224337f) {
            c();
        }
    }

    public final void b() {
        m2.j(this.f224333b, "clearFileList", null);
        i iVar = this.f224335d;
        iVar.getClass();
        m2.j("MicroMsg.MSP.MultiFileSilkDecoder", "clearFileList", null);
        ((ArrayList) iVar.f224323a).clear();
        iVar.f224324b = null;
        d(this, true, false, 2, null);
    }

    public final void c() {
        m2.j(this.f224333b, "startPlay", null);
        this.f224337f = true;
        if (!(this.f224334c != null ? r1.d() : true)) {
            m2.j(this.f224333b, "now is playing", null);
            return;
        }
        if (!(true ^ ((ArrayList) this.f224335d.f224323a).isEmpty())) {
            m2.s(this.f224333b, "no audio file, delay init", null);
            return;
        }
        i iVar = this.f224335d;
        iVar.getClass();
        m2.j("MicroMsg.MSP.MultiFileSilkDecoder", "reset", null);
        iVar.f224324b = null;
        g gVar = iVar.f224325c;
        if (gVar != null) {
            m2.j(gVar.f224313b, "decoder uninit", null);
            gVar.f224318g = false;
            v vVar = gVar.f224314c;
            if (vVar != null) {
                MediaRecorder.SilkDecUnInit(vVar.f216731a);
            }
        }
        iVar.f224325c = null;
        c cVar = this.f224336e;
        cVar.b(cVar.f224303c, cVar.f224304d);
        j jVar = this.f224334c;
        if (jVar == null || jVar.d()) {
            j jVar2 = new j(this, this.f224335d, this.f224336e);
            this.f224334c = jVar2;
            ((t0) t0.f344539d).g(jVar2);
        }
    }
}
