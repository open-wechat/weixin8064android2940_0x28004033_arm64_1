package com.tencent.mm.network;

import android.text.TextUtils;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.wxmm.v2helper;
import java.nio.charset.StandardCharsets;
import wq4.nh5;
import wq4.z25;

/* loaded from: classes8.dex */
public class j {

    /* renamed from: e */
    public static final j f67910e = new j();

    /* renamed from: a */
    public final z25 f67911a = new z25();

    /* renamed from: b */
    public String f67912b = "";

    /* renamed from: c */
    public String f67913c = "";

    /* renamed from: d */
    public long f67914d = 0;

    /* JADX WARN: Removed duplicated region for block: B:58:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.j.a():java.lang.String");
    }

    public final void b() {
        z25 z25Var = this.f67911a;
        if (TextUtils.isEmpty(this.f67912b) || TextUtils.isEmpty(this.f67913c)) {
            try {
                String[] strArrF = rg0.j1.n().f345592b.f66669d.F();
                boolean z16 = true;
                if (strArrF == null || strArrF.length != 2 || TextUtils.isEmpty(strArrF[0]) || TextUtils.isEmpty(strArrF[1])) {
                    StringBuilder sb6 = new StringBuilder("backup key is empty ");
                    if (strArrF != null) {
                        z16 = false;
                    }
                    sb6.append(z16);
                    com.tencent.mm.sdk.platformtools.m2.s("CgiSignerPublicAndPrivateKey", sb6.toString(), null);
                    ql3.f.INSTANCE.idkeyStat(226L, 40L, 1L, false);
                } else {
                    this.f67913c = strArrF[0];
                    this.f67912b = strArrF[1];
                    com.tencent.mm.sdk.platformtools.m2.s("CgiSignerPublicAndPrivateKey", "origin key is empty, use backup key " + this.f67913c.length() + " " + this.f67912b.length(), null);
                    nh5 nh5Var = new nh5();
                    nh5Var.d(this.f67913c.getBytes(StandardCharsets.ISO_8859_1));
                    z25Var.f415714e = nh5Var;
                    z25Var.f415713d = v2helper.EMethodOutputVolumeScaleEnable;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("CgiSignerPublicAndPrivateKey", "try restore key from push failed " + e16.getLocalizedMessage(), null);
            }
        }
    }

    public String c(String str) {
        b();
        try {
            byte[] bArrEcdsaSignWithOctKey = UtilsJni.ecdsaSignWithOctKey(this.f67912b.getBytes(StandardCharsets.ISO_8859_1), str.getBytes(StandardCharsets.ISO_8859_1));
            if (bArrEcdsaSignWithOctKey != null) {
                return new String(bArrEcdsaSignWithOctKey, StandardCharsets.ISO_8859_1);
            }
            com.tencent.mm.sdk.platformtools.m2.e("CgiSignerPublicAndPrivateKey", "sign result is null ", null);
            return "";
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("CgiSignerPublicAndPrivateKey", "sign data failed " + e16.getLocalizedMessage(), null);
            return "";
        }
    }

    public byte[] d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        b();
        try {
            byte[] bArrEcdsaSignWithOctKey = UtilsJni.ecdsaSignWithOctKey(this.f67912b.getBytes(StandardCharsets.ISO_8859_1), bArr);
            if (bArrEcdsaSignWithOctKey != null) {
                return bArrEcdsaSignWithOctKey;
            }
            com.tencent.mm.sdk.platformtools.m2.e("CgiSignerPublicAndPrivateKey", "sign result is null ", null);
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("CgiSignerPublicAndPrivateKey", "sign data byte failed " + e16.getLocalizedMessage(), null);
            return null;
        }
    }
}
