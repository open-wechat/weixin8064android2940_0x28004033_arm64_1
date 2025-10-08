package com.tencent.mm.pluginsdk.ui.tools;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class w8 implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a */
    public final /* synthetic */ byte[] f181498a;

    public w8(y8 y8Var, byte[] bArr) {
        this.f181498a = bArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream outputStream) throws IOException {
        try {
            byte[] bArr = this.f181498a;
            if (bArr != null) {
                outputStream.write(bArr);
                outputStream.flush();
            }
        } catch (Exception unused) {
        } catch (Throwable th6) {
            try {
                outputStream.close();
            } catch (Exception unused2) {
            }
            throw th6;
        }
        try {
            outputStream.close();
        } catch (Exception unused3) {
        }
    }
}
