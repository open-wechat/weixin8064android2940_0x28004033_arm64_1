package fh4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import java.io.IOException;
import java.util.LinkedList;
import jt.e1;
import nt0.n8;
import wq4.uw6;
import wq4.vw6;

/* loaded from: classes10.dex */
public class t implements u0 {

    /* renamed from: o */
    public static final String f229393o = z2.f184811a + "tmp_wearvoicetotext.spx";

    /* renamed from: d */
    public eh4.c f229394d;

    /* renamed from: e */
    public com.tencent.qqpinyin.voicerecoapi.d f229395e;

    /* renamed from: f */
    public bl.g f229396f;

    /* renamed from: i */
    public int f229399i;

    /* renamed from: m */
    public int f229400m;

    /* renamed from: g */
    public boolean f229397g = false;

    /* renamed from: h */
    public int f229398h = 0;

    /* renamed from: n */
    public final LinkedList f229401n = new LinkedList();

    public t() {
        e1.a();
    }

    public final void a(int i16, uw6 uw6Var) throws IOException {
        int i17;
        com.tencent.mm.protobuf.g gVar = uw6Var.f412047f;
        if (gVar == null) {
            m2.j("MicroMsg.Wear.VoiceToTextServer", "voice data is null", null);
            return;
        }
        byte[] bArrG = gVar.g();
        int i18 = this.f229398h;
        bl.g gVar2 = this.f229396f;
        int i19 = uw6Var.f412046e;
        com.tencent.qqpinyin.voicerecoapi.a aVar = gVar2.f16913c;
        int length = -1;
        if (aVar == null || i19 == 0) {
            m2.e("MicroMsg.SpeexWriter", "try write invalid data to file", null);
        } else {
            try {
                byte[] bArrD = aVar.d(bArrG, 0, i19);
                if (bArrD == null || bArrD.length <= 0) {
                    m2.e("MicroMsg.SpeexWriter", "convert failed: ".concat(bArrD == null ? "outBuffer is null" : "size is zero"), null);
                } else {
                    gVar2.f16911a.write(bArrD);
                    gVar2.f16911a.flush();
                    length = bArrD.length;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.SpeexWriter", "write to file failed", e16);
            }
        }
        int i26 = i18 + length;
        this.f229398h = i26;
        m2.j("MicroMsg.Wear.VoiceToTextServer", "write bytes: %d", Integer.valueOf(i26));
        short[] sArr = new short[uw6Var.f412046e / 2];
        int i27 = 0;
        while (true) {
            i17 = uw6Var.f412046e;
            if (i27 >= i17 / 2) {
                break;
            }
            int i28 = i27 * 2;
            sArr[i27] = (short) ((bArrG[i28 + 1] << 8) | (bArrG[i28] & 255));
            i27++;
        }
        com.tencent.qqpinyin.voicerecoapi.c cVar = new com.tencent.qqpinyin.voicerecoapi.c();
        this.f229395e.a(sArr, i17 / 2, cVar);
        m2.j("MicroMsg.Wear.VoiceToTextServer", "state.vad_flag: " + cVar.f201879a, null);
        int i29 = cVar.f201879a;
        if (i29 == 2) {
            this.f229400m = 1;
        } else if (i29 == 3) {
            this.f229400m = 2;
        }
        int i36 = this.f229400m;
        if (i36 != 0) {
            if (i36 < 0) {
                LinkedList linkedList = this.f229401n;
                if (linkedList.size() > 10) {
                    linkedList.removeLast();
                }
                linkedList.addFirst(Integer.valueOf(i16));
            }
            if (this.f229400m == 1) {
                vw6 vw6Var = new vw6();
                vw6Var.f412932d = this.f229394d.f221348f;
                vw6Var.f412933e = "";
                vw6Var.f412935g = this.f229400m;
                vw6Var.f412934f = true;
                com.tencent.mm.plugin.wear.model.g.ya().a(new s(this, this.f229394d.f221350h, 30001, vw6Var));
                this.f229400m = 0;
            }
        }
        if (this.f229397g || this.f229398h <= 3300) {
            return;
        }
        this.f229397g = true;
        n8.e().g(this.f229394d);
    }

    public final void b() {
        m2.j("MicroMsg.Wear.VoiceToTextServer", "reset: sessionId=%s", Integer.valueOf(this.f229399i));
        bl.g gVar = this.f229396f;
        if (gVar != null) {
            gVar.d();
            this.f229396f = null;
            m2.j("MicroMsg.Wear.VoiceToTextServer", "reset speexWriter", null);
        }
        com.tencent.qqpinyin.voicerecoapi.d dVar = this.f229395e;
        if (dVar != null) {
            dVar.c();
            this.f229395e = null;
            m2.j("MicroMsg.Wear.VoiceToTextServer", "reset voiceDetectAPI", null);
        }
        eh4.c cVar = this.f229394d;
        if (cVar != null) {
            cVar.f221352m = true;
            n8.e().s(349, this);
            n8.e().d(this.f229394d);
            this.f229394d = null;
        }
        this.f229400m = 0;
        this.f229397g = false;
        this.f229398h = 0;
        this.f229399i = -1;
        this.f229401n.clear();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof eh4.c) {
            eh4.c cVar = (eh4.c) n1Var;
            if (i16 != 0 || i17 != 0) {
                n8.e().s(349, this);
                vw6 vw6Var = new vw6();
                vw6Var.f412932d = cVar.f221348f;
                vw6Var.f412933e = "";
                vw6Var.f412935g = -1;
                vw6Var.f412934f = false;
                com.tencent.mm.plugin.wear.model.g.ya().a(new s(this, cVar.f221350h, 30001, vw6Var));
                return;
            }
            if (cVar.f221357r) {
                n8.e().s(349, this);
                vw6 vw6Var2 = new vw6();
                vw6Var2.f412932d = cVar.f221348f;
                if (x8.K0(cVar.f221356q)) {
                    vw6Var2.f412933e = "";
                    vw6Var2.f412935g = -1;
                    vw6Var2.f412934f = false;
                } else {
                    m2.j("MicroMsg.Wear.VoiceToTextServer", "receive text: %s", cVar.f221356q);
                    vw6Var2.f412933e = cVar.f221356q;
                    vw6Var2.f412935g = 0;
                    vw6Var2.f412934f = true;
                }
                com.tencent.mm.plugin.wear.model.g.ya().a(new s(this, cVar.f221350h, 30001, vw6Var2));
            }
        }
    }
}
