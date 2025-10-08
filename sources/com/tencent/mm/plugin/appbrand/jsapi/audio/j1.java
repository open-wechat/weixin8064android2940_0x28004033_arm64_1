package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.OperateRecordEvent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import dl.wn;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class j1 extends a {
    public boolean A;
    public final IListener B;

    /* renamed from: d */
    public com.tencent.mm.plugin.appbrand.v0 f74756d;

    /* renamed from: e */
    public com.tencent.mm.plugin.appbrand.media.record.i0 f74757e;

    /* renamed from: f */
    public final k1 f74758f;

    /* renamed from: g */
    public final t8 f74759g;

    /* renamed from: h */
    public int f74760h;

    /* renamed from: m */
    public String f74762m;

    /* renamed from: n */
    public String f74763n;

    /* renamed from: q */
    public String f74766q;

    /* renamed from: r */
    public int f74767r;

    /* renamed from: x */
    public final String f74773x;

    /* renamed from: y */
    public byte[] f74774y;

    /* renamed from: z */
    public int f74775z;

    /* renamed from: i */
    public String f74761i = "";

    /* renamed from: o */
    public boolean f74764o = false;

    /* renamed from: p */
    public String f74765p = "";

    /* renamed from: s */
    public String f74768s = "";

    /* renamed from: t */
    public int f74769t = 0;

    /* renamed from: u */
    public int f74770u = 0;

    /* renamed from: v */
    public String f74771v = "";

    /* renamed from: w */
    public String f74772w = "";

    public j1(k1 k1Var, t8 t8Var, int i16) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B = new IListener<OperateRecordEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiOperateRecorder$OperateRecordTask$1
            {
                this.__eventId = -1109317931;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                OperateRecordEvent operateRecordEvent = (OperateRecordEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.JsApiOperateRecorder", "mListener callback action : %d", Integer.valueOf(operateRecordEvent.f51949g.f214476a));
                j1 j1Var = this.f74590d;
                String str = j1Var.f74762m;
                wn wnVar = operateRecordEvent.f51949g;
                OutputStream outputStreamI = null;
                if (!str.equalsIgnoreCase(wnVar.f214485j)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Record.JsApiOperateRecorder", "appId is diff, don't send event", null);
                    return false;
                }
                HashMap map = new HashMap();
                map.put("state", wnVar.f214478c);
                j1Var.f74771v = wnVar.f214478c;
                if (wnVar.f214476a == 2) {
                    j1Var.f74768s = wnVar.f214479d;
                    j1Var.f74770u = wnVar.f214477b;
                    j1Var.f74769t = wnVar.f214480e;
                    String str2 = j1Var.f74762m;
                    HashMap map2 = (HashMap) com.tencent.mm.plugin.appbrand.media.record.h.f80873a;
                    if (map2.containsKey(str2)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.AppBrandRecordClientService", "removeRecordListener,appId:%s", str2);
                        com.tencent.mm.plugin.appbrand.media.record.h.f80874b.remove(str2);
                        IListener iListener = (IListener) map2.remove(str2);
                        if (iListener != null) {
                            iListener.dead();
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Record.AppBrandRecordClientService", "appId:%s not exist the appId for listener", str2);
                    }
                }
                if (wnVar.f214476a == 4) {
                    map.put("errCode", Integer.valueOf(wnVar.f214483h));
                    map.put("errMsg", !TextUtils.isEmpty(wnVar.f214484i) ? wnVar.f214484i : "");
                }
                if (wnVar.f214476a == 5) {
                    byte[] bArr = wnVar.f214481f;
                    if (bArr == null || bArr.length <= 819200) {
                        j1Var.f74774y = bArr;
                    } else {
                        System.nanoTime();
                        try {
                            try {
                                r6 r6Var = new r6(j1Var.f74773x);
                                if (!r6Var.m()) {
                                    r6Var.k();
                                }
                                outputStreamI = w6.I(r6Var);
                                outputStreamI.write(wnVar.f214481f);
                                outputStreamI.close();
                                try {
                                    outputStreamI.close();
                                } catch (IOException e16) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e16, "", new Object[0]);
                                }
                            } catch (FileNotFoundException e17) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e17, "", new Object[0]);
                                if (outputStreamI != null) {
                                    try {
                                        outputStreamI.close();
                                    } catch (IOException e18) {
                                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e18, "", new Object[0]);
                                    }
                                }
                            } catch (IOException e19) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e19, "", new Object[0]);
                                if (outputStreamI != null) {
                                    try {
                                        outputStreamI.close();
                                    } catch (IOException e26) {
                                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e26, "", new Object[0]);
                                    }
                                }
                            }
                            System.nanoTime();
                        } catch (Throwable th6) {
                            if (outputStreamI != null) {
                                try {
                                    outputStreamI.close();
                                } catch (IOException e27) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e27, "", new Object[0]);
                                }
                            }
                            throw th6;
                        }
                    }
                    byte[] bArr2 = wnVar.f214481f;
                    int length = bArr2 != null ? bArr2.length : 0;
                    j1Var.f74775z = length;
                    j1Var.A = wnVar.f214482g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.JsApiOperateRecorder", "frameBufferSize:%d", Integer.valueOf(length));
                }
                j1Var.f74766q = new JSONObject(map).toString();
                j1Var.f74767r = wnVar.f214476a;
                j1Var.b();
                return true;
            }
        };
        this.f74758f = k1Var;
        this.f74759g = t8Var;
        this.f74760h = i16;
        zc1.e0 e0Var = new zc1.e0();
        if (t8Var.getFileSystem().getTempDirectory(e0Var) == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            this.f74773x = new r6((String) e0Var.f443487a, "frameBuffer").o();
            return;
        }
        this.f74773x = new r6(t8Var.getF139119d().getCacheDir(), "frameBuffer_" + t8Var.getAppId()).o();
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0305  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.audio.j1.a():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x01fa A[PHI: r4 r6 r7
  0x01fa: PHI (r4v17 int) = (r4v33 int), (r4v34 int), (r4v35 int) binds: [B:246:0x01da, B:258:0x01f8, B:217:0x0192] A[DONT_GENERATE, DONT_INLINE]
  0x01fa: PHI (r6v12 com.tencent.mm.vfs.r6) = (r6v19 com.tencent.mm.vfs.r6), (r6v20 com.tencent.mm.vfs.r6), (r6v21 com.tencent.mm.vfs.r6) binds: [B:246:0x01da, B:258:0x01f8, B:217:0x0192] A[DONT_GENERATE, DONT_INLINE]
  0x01fa: PHI (r7v16 java.io.InputStream) = (r7v37 java.io.InputStream), (r7v38 java.io.InputStream), (r7v39 java.io.InputStream) binds: [B:246:0x01da, B:258:0x01f8, B:217:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0259  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.io.InputStream] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.audio.j1.b():void");
    }
}
