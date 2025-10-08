package com.tencent.mm.plugin.wear.model;

import com.google.android.gms.common.util.GmsVersion;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import nt0.n8;
import wq4.uw6;

/* loaded from: classes10.dex */
public class x extends gh4.d {

    /* renamed from: d, reason: collision with root package name */
    public int f171434d;

    /* renamed from: e, reason: collision with root package name */
    public int f171435e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f171436f;

    public x(WearMessageLogic wearMessageLogic, v vVar) {
    }

    @Override // gh4.d
    public void a() throws IOException {
        if (this.f171434d != 30001) {
            return;
        }
        fh4.t tVar = g.fa().f171415e;
        int i16 = this.f171435e;
        byte[] bArr = this.f171436f;
        if (tVar.f229401n.contains(Integer.valueOf(i16))) {
            return;
        }
        uw6 uw6Var = new uw6();
        try {
            uw6Var.parseFrom(bArr);
        } catch (IOException unused) {
        }
        if (tVar.f229399i != i16) {
            tVar.b();
            tVar.f229399i = i16;
            m2.j("MicroMsg.Wear.VoiceToTextServer", "startNewSession %s", Integer.valueOf(i16));
            String str = fh4.t.f229393o;
            w6.h(str);
            if (tVar.f229396f == null) {
                bl.g gVar = new bl.g();
                tVar.f229396f = gVar;
                gVar.b(str);
            }
            if (tVar.f229395e == null) {
                com.tencent.qqpinyin.voicerecoapi.d dVar = new com.tencent.qqpinyin.voicerecoapi.d(1500000, GmsVersion.VERSION_LONGHORN);
                tVar.f229395e = dVar;
                if (dVar.b() != 0) {
                    tVar.f229400m = -2;
                    return;
                }
            }
            String str2 = uw6Var.f412045d;
            if (tVar.f229394d == null) {
                x3.h(new fh4.r(tVar, str2));
            }
            tVar.a(i16, uw6Var);
            return;
        }
        if (uw6Var.f412049h) {
            m2.j("MicroMsg.Wear.VoiceToTextServer", "cancel session %d", Integer.valueOf(i16));
            tVar.b();
            return;
        }
        if (!uw6Var.f412048g) {
            tVar.a(i16, uw6Var);
            return;
        }
        tVar.a(i16, uw6Var);
        bl.g gVar2 = tVar.f229396f;
        if (gVar2 != null) {
            gVar2.d();
            tVar.f229396f = null;
            m2.j("MicroMsg.Wear.VoiceToTextServer", "finish speex compress", null);
        }
        com.tencent.qqpinyin.voicerecoapi.d dVar2 = tVar.f229395e;
        if (dVar2 != null) {
            dVar2.c();
            tVar.f229395e = null;
            m2.j("MicroMsg.Wear.VoiceToTextServer", "finish voiceDetectAPI", null);
        }
        eh4.c cVar = tVar.f229394d;
        if (cVar != null) {
            cVar.f221352m = true;
            if (!tVar.f229397g) {
                n8.e().g(tVar.f229394d);
            }
            tVar.f229394d = null;
            m2.j("MicroMsg.Wear.VoiceToTextServer", "finish netSceneVoiceToText", null);
        }
    }

    @Override // gh4.d
    public String b() {
        return "LongConnectTask";
    }
}
