package com.tencent.mm.pluginsdk.ui.tools;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class x8 implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a */
    public final /* synthetic */ InputStream f181510a;

    public x8(y8 y8Var, InputStream inputStream) {
        this.f181510a = inputStream;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream outputStream) throws IOException {
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i16 = this.f181510a.read(bArr);
                    if (i16 == -1) {
                        break;
                    } else {
                        outputStream.write(bArr, 0, i16);
                    }
                }
                outputStream.flush();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "close os failed : %s", e16.getMessage());
            }
        } finally {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
