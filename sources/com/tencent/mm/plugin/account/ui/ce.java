package com.tencent.mm.plugin.account.ui;

import android.graphics.Bitmap;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes11.dex */
public class ce implements com.tencent.mm.sdk.platformtools.v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69460a;

    public ce(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69460a = regByMobileRegAIOUI;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x005f: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:34:?, block:B:22:0x005f */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0066: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:28:0x006b, block:B:26:0x0066 */
    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69460a;
        InputStream inputStream = null;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RegByMobileRegAIOUI", e16, "get avatar from http failed!", new Object[0]);
            if (httpURLConnection2 == null) {
                return true;
            }
        }
        try {
            try {
                httpURLConnection2 = (HttpURLConnection) new URL(regByMobileRegAIOUI.M).openConnection();
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                inputStream = httpURLConnection2.getInputStream();
                regByMobileRegAIOUI.F = com.tencent.mm.sdk.platformtools.x.K(inputStream);
                Bitmap bitmap = regByMobileRegAIOUI.F;
                if (bitmap != null && !bitmap.isRecycled()) {
                    com.tencent.mm.sdk.platformtools.x.z0(regByMobileRegAIOUI.F, 100, Bitmap.CompressFormat.PNG, vj0.b.j() + "temp.avatar", false);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                httpURLConnection2.disconnect();
                return true;
            } catch (Throwable th7) {
                th = th7;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th8) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th8;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        Bitmap bitmap;
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69460a;
        if (!regByMobileRegAIOUI.A && (bitmap = regByMobileRegAIOUI.F) != null && !bitmap.isRecycled()) {
            regByMobileRegAIOUI.B.setImageBitmap(regByMobileRegAIOUI.F);
            regByMobileRegAIOUI.C.setVisibility(8);
            regByMobileRegAIOUI.A = true;
        }
        return true;
    }
}
