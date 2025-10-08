package com.tencent.mm.plugin.transvoice.model;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SceneVoiceRcdDataEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import dl.dt;
import gw0.z;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import wk.h0;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    public static final String f165374e = z2.f184811a + "voice_temp.silk";

    /* renamed from: a, reason: collision with root package name */
    public final IListener f165375a;

    /* renamed from: b, reason: collision with root package name */
    public bl.b f165376b;

    /* renamed from: c, reason: collision with root package name */
    public z f165377c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f165378d;

    public a() {
        final b0 b0Var = b0.f50648d;
        this.f165375a = new IListener<SceneVoiceRcdDataEvent>(b0Var) { // from class: com.tencent.mm.plugin.transvoice.model.CutShortSentence$1

            /* renamed from: d, reason: collision with root package name */
            public short[] f165372d;

            {
                this.__eventId = 822073171;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SceneVoiceRcdDataEvent sceneVoiceRcdDataEvent = (SceneVoiceRcdDataEvent) iEvent;
                synchronized (this.f165373e) {
                    dt dtVar = sceneVoiceRcdDataEvent.f52086g;
                    byte[] bArr = dtVar.f212655a;
                    int i16 = dtVar.f212656b;
                    m2.j("MicroMsg.CutShortSentence", "rec data, len: %s time: %s.", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()));
                    short[] sArr = this.f165372d;
                    if (sArr == null || sArr.length < i16 / 2) {
                        this.f165372d = new short[i16 / 2];
                    }
                    for (int i17 = 0; i17 < i16 / 2; i17++) {
                        int i18 = i17 * 2;
                        this.f165372d[i17] = (short) ((bArr[i18 + 1] << 8) | (bArr[i18] & 255));
                    }
                    this.f165373e.getClass();
                    a aVar = this.f165373e;
                    short[] sArr2 = this.f165372d;
                    int i19 = i16 / 2;
                    aVar.getClass();
                    m2.j("MicroMsg.CutShortSentence", "saveTofile, size: %s", Integer.valueOf(i19));
                    byte[] bArr2 = aVar.f165378d;
                    if (bArr2 == null || bArr2.length < i19 * 2) {
                        aVar.f165378d = new byte[i19 * 2];
                    }
                    for (int i26 = 0; i26 < i19; i26++) {
                        byte[] bArr3 = aVar.f165378d;
                        int i27 = i26 * 2;
                        short s16 = sArr2[i26];
                        bArr3[i27] = (byte) (s16 & 255);
                        bArr3[i27 + 1] = (byte) ((s16 & 65280) >> 8);
                    }
                    bl.b bVar = aVar.f165376b;
                    if (-1 == (bVar != null ? ((bl.f) bVar).e(new h0(aVar.f165378d, i19 * 2), 0, true) : -1)) {
                        m2.j("MicroMsg.CutShortSentence", "error localCode = %s.", 2);
                        m2.e("MicroMsg.CutShortSentence", "write to file failed", null);
                    }
                }
                return false;
            }
        };
        m2.j("MicroMsg.CutShortSentence", "init cut sentence, time %s.", Long.valueOf(System.currentTimeMillis()));
        try {
            String str = f165374e;
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            r6 r6Var = new r6(z7.a(str));
            if (!r6Var.m()) {
                r6Var.k();
            }
            r6Var.l();
        } catch (Exception e16) {
            m2.n("MicroMsg.CutShortSentence", e16, "delete file failed", new Object[0]);
        }
    }

    public final void a() throws ExecutionException, InterruptedException, IOException {
        bl.b bVar = this.f165376b;
        if (bVar != null) {
            ((bl.f) bVar).d();
            this.f165376b = null;
        }
        if (this.f165377c != null) {
            this.f165377c.c((int) w6.l(f165374e));
            this.f165377c = null;
        }
    }
}
