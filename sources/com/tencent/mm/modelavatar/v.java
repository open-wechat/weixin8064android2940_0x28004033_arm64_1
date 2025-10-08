package com.tencent.mm.modelavatar;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class v implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f66444a;

    public v(y yVar, Bitmap bitmap) {
        this.f66444a = bitmap;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream outputStream) throws IOException {
        try {
            try {
                this.f66444a.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
            } finally {
                try {
                    outputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AvatarStorage", e16, "", new Object[0]);
        }
    }
}
