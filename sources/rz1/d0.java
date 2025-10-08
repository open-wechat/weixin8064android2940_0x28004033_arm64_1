package rz1;

import bv4.n0;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class d0 {

    /* renamed from: a */
    public final String f351073a;

    /* renamed from: b */
    public final float f351074b;

    /* renamed from: c */
    public final int f351075c;

    /* renamed from: d */
    public final int f351076d;

    /* renamed from: e */
    public final int f351077e;

    /* renamed from: f */
    public b0 f351078f;

    /* renamed from: g */
    public byte[] f351079g;

    /* renamed from: h */
    public long f351080h = System.currentTimeMillis();

    public d0(String str, float f16, int i16, int i17, int i18) {
        this.f351073a = str;
        this.f351074b = f16;
        this.f351075c = i16;
        this.f351076d = i17;
        this.f351077e = i18;
        m2.j("MicroMsg.FaceCheckVideoRecordMgr", "create FaceCheckVideoRecordMgr, reductionRatio: %s, orientation: %s, cameraFrameWidth: %s, cameraFrameHeight: %s", Float.valueOf(f16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public final void a(String str) throws Throwable {
        String strQ = w6.q(str);
        m2.j("MicroMsg.FaceCheckVideoRecordMgr", "MD5ForSignatureString\uff1a%s", strQ);
        byte[] bytes = strQ.getBytes();
        PByteArray pByteArray = new PByteArray();
        if (xc3.r.INSTANCE.A3(1, bytes, 0, bytes.length, pByteArray)) {
            this.f351079g = pByteArray.value;
        } else {
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "digitalSignature failed", null);
            this.f351079g = bytes;
        }
    }

    public final void b(String str) {
        m2.j("MicroMsg.FaceCheckVideoRecordMgr", "doUploadVideoFile: %s", str);
        this.f351080h = System.currentTimeMillis();
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_FaceCheckVideoRecordMgr";
        lVar.f214949f = new c0(this, str, this.f351073a, null);
        lVar.field_mediaId = s0.f(str);
        lVar.field_fullpath = str;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 1;
        lVar.field_bzScene = 0;
        lVar.field_largesvideo = 0;
        lVar.f214951h = 5;
        lq2.c.j("reqCdn");
        if (((wv.l) ((xv.z) n0.c(xv.z.class))).fa(lVar)) {
            return;
        }
        m2.e("MicroMsg.FaceCheckVideoRecordMgr", "hy: video task info failed. clientid:%s", lVar.field_mediaId);
        w6.h(str);
        lq2.c.j("cdnFailTask");
        b0 b0Var = this.f351078f;
        if (b0Var != null) {
            ((r) b0Var).a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r6, java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "AES"
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r7 = com.tencent.mm.vfs.z7.a(r7)
            r1.<init>(r7)
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r8 = com.tencent.mm.vfs.z7.a(r8)
            r7.<init>(r8)
            boolean r8 = r1.m()
            if (r8 == 0) goto Lbd
            boolean r8 = r1.x()
            if (r8 == 0) goto Lbd
            com.tencent.mm.vfs.r6 r8 = r7.r()
            boolean r8 = r8.m()
            if (r8 != 0) goto L31
            com.tencent.mm.vfs.r6 r8 = r7.r()
            r8.H()
        L31:
            r7.k()
            r8 = 0
            java.io.InputStream r1 = com.tencent.mm.vfs.w6.D(r1)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            java.io.OutputStream r7 = com.tencent.mm.vfs.w6.I(r7)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L9b
            java.lang.String r2 = "UTF-8"
            byte[] r2 = r6.getBytes(r2)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            byte[] r2 = r3.getEncoded()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            java.lang.String r0 = "AES/CBC/PKCS7Padding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.spec.IvParameterSpec r2 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r6 = 1
            r0.init(r6, r3, r2)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.CipherInputStream r6 = new javax.crypto.CipherInputStream     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r6.<init>(r1, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r8 = 1024(0x400, float:1.435E-42)
            byte[] r8 = new byte[r8]     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
        L6d:
            int r0 = r6.read(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
            r2 = -1
            if (r0 == r2) goto L7c
            r2 = 0
            r7.write(r8, r2, r0)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
            r7.flush()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
            goto L6d
        L7c:
            if (r7 == 0) goto L81
            r7.close()
        L81:
            r6.close()
            if (r1 == 0) goto Lbd
            r1.close()
            goto Lbd
        L8a:
            r8 = move-exception
            goto Lab
        L8c:
            r6 = move-exception
            r4 = r8
            r8 = r6
            r6 = r4
            goto Lad
        L91:
            r6 = move-exception
            r4 = r8
            r8 = r6
            r6 = r4
            goto Lab
        L96:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            goto Lad
        L9b:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            goto Lab
        La0:
            r6 = move-exception
            r7 = r8
            r1 = r7
            r8 = r6
            r6 = r1
            goto Lad
        La6:
            r6 = move-exception
            r7 = r8
            r1 = r7
            r8 = r6
            r6 = r1
        Lab:
            throw r8     // Catch: java.lang.Throwable -> Lac
        Lac:
            r8 = move-exception
        Lad:
            if (r7 == 0) goto Lb2
            r7.close()
        Lb2:
            if (r6 == 0) goto Lb7
            r6.close()
        Lb7:
            if (r1 == 0) goto Lbc
            r1.close()
        Lbc:
            throw r8
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rz1.d0.c(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
