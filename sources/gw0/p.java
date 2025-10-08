package gw0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.z2;
import jt.e1;
import rg0.j1;

/* loaded from: classes13.dex */
public class p implements u0 {

    /* renamed from: t */
    public static final String f256560t;

    /* renamed from: u */
    public static final String f256561u;

    /* renamed from: v */
    public static int f256562v;

    /* renamed from: d */
    public final int f256563d;

    /* renamed from: h */
    public final int f256567h;

    /* renamed from: m */
    public o f256569m;

    /* renamed from: n */
    public wk.w f256570n;

    /* renamed from: o */
    public bl.b f256571o;

    /* renamed from: e */
    public int f256564e = 0;

    /* renamed from: f */
    public int f256565f = 0;

    /* renamed from: g */
    public boolean f256566g = false;

    /* renamed from: i */
    public boolean f256568i = false;

    /* renamed from: p */
    public com.tencent.qqpinyin.voicerecoapi.d f256572p = null;

    /* renamed from: q */
    public a f256573q = null;

    /* renamed from: r */
    public final wk.v f256574r = new l(this);

    /* renamed from: s */
    public final q3 f256575s = new m(this);

    static {
        StringBuilder sb6 = new StringBuilder();
        String str = z2.f184811a;
        sb6.append(str);
        sb6.append("tmp_voiceaddr.spx");
        f256560t = sb6.toString();
        f256561u = str + "tmp_voiceaddr.amr";
        f256562v = 100;
    }

    public p(o oVar, int i16) {
        this.f256563d = 1;
        this.f256567h = 500000;
        this.f256569m = null;
        this.f256569m = oVar;
        this.f256563d = i16;
        this.f256567h = i16 != 1 ? 1500000 : 500000;
        e1.a();
    }

    public static String a(p pVar) {
        return !pVar.f256568i ? f256560t : f256561u;
    }

    public final void b() {
        m2.j("MicroMsg.SceneVoiceAddr", "finish", null);
        m2.o("MicroMsg.SceneVoiceAddr", "finish", new Object[0]);
        a aVar = this.f256573q;
        if (aVar != null) {
            aVar.S();
        }
        q3 q3Var = this.f256575s;
        q3Var.sendEmptyMessage(2);
        if (!this.f256566g) {
            q3Var.sendEmptyMessage(3);
        }
        c();
    }

    public final void c() {
        m2.j("MicroMsg.SceneVoiceAddr", "reset", null);
        synchronized (this) {
            wk.w wVar = this.f256570n;
            if (wVar != null) {
                wVar.l();
                this.f256570n = null;
            }
            bl.b bVar = this.f256571o;
            if (bVar != null) {
                bVar.d();
                this.f256571o = null;
            }
            com.tencent.qqpinyin.voicerecoapi.d dVar = this.f256572p;
            if (dVar != null) {
                dVar.c();
            }
            this.f256572p = null;
            a aVar = this.f256573q;
            if (aVar != null) {
                aVar.S();
                this.f256573q = null;
            }
            this.f256565f = 0;
            this.f256566g = false;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (this.f256563d == 0) {
            j1.d().s(349, this);
        } else {
            j1.d().s(206, this);
        }
        a aVar = (a) n1Var;
        String[] strArrO = aVar.O();
        long jP = aVar.P();
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Integer.valueOf(strArrO == null ? -1 : strArrO.length);
        m2.j("MicroMsg.SceneVoiceAddr", "onSceneEnd errType:%d errCode:%d list:%d", objArr);
        o oVar = this.f256569m;
        if (oVar != null) {
            if (i17 == 0 && i16 == 0) {
                ((iw0.n) oVar).a(strArrO, jP);
                return;
            }
            aVar.N();
            VoiceSearchLayout voiceSearchLayout = ((iw0.n) oVar).f273172a;
            voiceSearchLayout.f();
            iw0.r rVar = ((iw0.q) voiceSearchLayout.f67638e).f273173a;
            m50.j jVar = rVar.f273177u;
            if (jVar != null) {
                jVar.h2(false, null, -1L, rVar.f273176t);
            }
            this.f256569m = null;
            b();
        }
    }
}
