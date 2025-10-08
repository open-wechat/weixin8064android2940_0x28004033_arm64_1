package vk4;

import com.tencent.mm.plugin.webview.model.w0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes6.dex */
public class k implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f384017d;

    public k(m mVar, j jVar) {
        this.f384017d = mVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        synchronized (this.f384017d) {
            if (gVar != null) {
                if (gVar.field_retCode == 0 && i16 == 0) {
                    String str2 = (String) ((HashMap) this.f384017d.f384063b).get(str);
                    if (!this.f384017d.f384066e.equals(str2)) {
                        m2.j("MicroMsg.VestImgUploadEngine", "currentPath=%s,callbackPath=%s, path updated after CDNTaskCallback", this.f384017d.f384066e, str2);
                        return 0;
                    }
                    m2.j("MicroMsg.VestImgUploadEngine", "CDN upload success, file url = %s", gVar.field_fileUrl);
                    j1.d().g(new w0(gVar.field_fileUrl, this.f384017d.f384065d, str2));
                    return 0;
                }
            }
            return 0;
        }
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
