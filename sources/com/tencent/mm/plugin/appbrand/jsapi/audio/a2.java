package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.vfs.r6;
import java.nio.ByteBuffer;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class a2 extends a {

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74667d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74668e;

    /* renamed from: f */
    public final int f74669f;

    /* renamed from: p */
    public WxaPkg$Info f74676p;

    /* renamed from: r */
    public double f74678r;

    /* renamed from: s */
    public double f74679s;

    /* renamed from: t */
    public long f74680t;

    /* renamed from: u */
    public long f74681u;

    /* renamed from: y */
    public String f74685y;

    /* renamed from: g */
    public String f74670g = "";

    /* renamed from: h */
    public String f74671h = "";

    /* renamed from: i */
    public String f74672i = "";

    /* renamed from: m */
    public int f74673m = 0;

    /* renamed from: n */
    public boolean f74674n = false;

    /* renamed from: o */
    public boolean f74675o = false;

    /* renamed from: q */
    public String f74677q = "";

    /* renamed from: v */
    public String f74682v = null;

    /* renamed from: w */
    public String f74683w = null;

    /* renamed from: x */
    public boolean f74684x = false;

    public a2(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74667d = j0Var;
        this.f74668e = lVar;
        this.f74669f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.u
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "SetAudioTask runTask", null);
        this.f74684x = false;
        this.f74685y = "";
        yt0.b bVarC = yt0.c.c(this.f74671h);
        yt0.b bVar = new yt0.b();
        bVar.f439313a = this.f74671h;
        String str = this.f74672i;
        bVar.f439314b = str;
        int i16 = this.f74673m;
        bVar.f439316d = i16;
        bVar.f439317e = i16;
        bVar.f439319g = this.f74674n;
        bVar.f439320h = this.f74675o;
        bVar.f439323k = this.f74677q;
        bVar.f439324l = this.f74678r;
        bVar.f439326n = this.f74670g;
        bVar.f439321i = 0;
        bVar.f439325m = this.f74679s;
        bVar.f439330r = this.f74680t;
        bVar.f439331s = this.f74681u;
        bVar.f439334v = this.f74682v;
        bVar.f439335w = this.f74683w;
        if (bVarC != null && str.equalsIgnoreCase(bVarC.f439314b)) {
            String str2 = this.f74671h;
            dl.f0 f0Var = new dl.f0();
            dl.d0 d0Var = f0Var.f212764a;
            d0Var.f212527a = 7;
            d0Var.f212528b = str2;
            v93.c.a(f0Var);
            if (f0Var.f212765b.f212667a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "same src is playing audio, not to start again, but setAudioParam to update", null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPlayerHelper", "setAudioParam, audioId:%s, src:%s", bVar.f439313a, bVar.f439314b);
                dl.f0 f0Var2 = new dl.f0();
                dl.d0 d0Var2 = f0Var2.f212764a;
                d0Var2.f212527a = 18;
                d0Var2.f212528b = bVar.f439313a;
                d0Var2.f212531e = bVar;
                v93.c.a(f0Var2);
                if (!f0Var2.f212765b.f212667a) {
                    this.f74684x = true;
                    this.f74685y = "not to set audio param, the audioId is err";
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "not to set audio param, the audioId is err", null);
                }
                b();
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "appId:%s, audioId:%s, src:%s, startTime:%d", this.f74670g, this.f74671h, this.f74672i, Integer.valueOf(this.f74673m));
        if (this.f74672i.startsWith("file://")) {
            String strSubstring = this.f74672i.substring(7);
            bVar.f439315c = strSubstring;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "filePath:%s", strSubstring);
        } else if (this.f74672i.contains("base64") && this.f74672i.startsWith("data:audio")) {
            String str3 = this.f74672i;
            String strB = x91.d.b(str3.substring(str3.indexOf("base64,") + 7).trim());
            bVar.f439315c = strB;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "base64 decode filePath:%s", strB);
        } else if (this.f74672i.startsWith("wxblob://")) {
            d dVar = d.INSTANCE;
            if (!dVar.f74715e.containsKey(this.f74670g)) {
                com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74668e;
                String str4 = this.f74670g;
                yt0.e eVar = v93.i.s().V;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioInstanceContext", "registerIBufferURLManager", null);
                com.tencent.mm.plugin.appbrand.jsruntime.d1 d1VarM = ((com.tencent.mm.plugin.appbrand.jsruntime.v) lVar.getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class)).M();
                if (d1VarM != null) {
                    c cVar = new c(dVar, eVar);
                    com.tencent.mm.plugin.appbrand.jsruntime.a aVar = (com.tencent.mm.plugin.appbrand.jsruntime.a) d1VarM;
                    synchronized (aVar.f79048a) {
                        aVar.f79048a.add(cVar);
                    }
                    dVar.f74715e.put(str4, cVar);
                }
            }
            zc1.e0 e0Var = new zc1.e0();
            if (this.f74668e.getFileSystem().readFile(this.f74672i, e0Var) == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                bVar.B = (ByteBuffer) e0Var.f443487a;
                bVar.f439315c = this.f74672i;
                yt0.e eVar2 = v93.i.s().V;
                String str5 = this.f74672i;
                v93.j jVar = (v93.j) eVar2;
                synchronized (jVar.f380415a.U) {
                    if (!((HashSet) jVar.f380415a.f380403o).contains(str5)) {
                        ((HashSet) jVar.f380415a.f380403o).add(str5);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "wxblob read ok", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "wxblob read fail", null);
                r6 privateAbsoluteFile = this.f74668e.getFileSystem().getPrivateAbsoluteFile(this.f74672i);
                if (privateAbsoluteFile == null || !privateAbsoluteFile.m()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "wxblob localFile is null", null);
                    this.f74684x = true;
                    this.f74685y = "wxblob localFile is null";
                } else {
                    bVar.f439315c = privateAbsoluteFile.o();
                }
            }
        } else if (!this.f74672i.startsWith("http://") && !this.f74672i.startsWith("https://")) {
            WxaPkg$Info wxaPkg$Info = this.f74676p;
            x91.c cVar2 = wxaPkg$Info != null ? new x91.c(wxaPkg$Info.f71029e, wxaPkg$Info.f71028d) : null;
            if (cVar2 != null) {
                if (cVar2.f421577f != null) {
                    if (bVarC == null || !this.f74672i.equalsIgnoreCase(bVarC.f439314b) || TextUtils.isEmpty(bVarC.f439315c)) {
                        bVar.f439315c = x91.d.a(this.f74668e, this.f74672i);
                    } else {
                        bVar.f439315c = bVarC.f439315c;
                    }
                    bVar.f439337y = cVar2;
                }
            }
            wm5.d.a(cVar2);
            this.f74684x = true;
            this.f74685y = "the file not exist for src";
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "the wxa audioDataSource not found for src %s", this.f74672i);
            b();
            return;
        }
        if (!this.f74684x) {
            yt0.c.g(bVar);
        }
        b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.a
    public void b() {
        super.b();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74668e;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "server is null", null);
            return;
        }
        boolean z16 = this.f74684x;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74667d;
        int i16 = this.f74669f;
        if (!z16) {
            lVar.a(i16, j0Var.o("ok"));
            return;
        }
        lVar.a(i16, j0Var.o("fail:" + this.f74685y));
    }
}
