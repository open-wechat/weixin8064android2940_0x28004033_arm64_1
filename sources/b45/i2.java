package b45;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class i2 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f12133d;

    public i2(j2 j2Var) {
        this.f12133d = j2Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        j2 j2Var = this.f12133d;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.MusicVideoShareUtil", "CDN starts fail!", null);
            if (j2Var != null) {
                j2Var.a(null, true);
            }
            return 0;
        }
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.MusicVideoShareUtil", "CDN upload task fail!", null);
                if (j2Var != null) {
                    j2Var.a(null, true);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.MusicVideoShareUtil", "retCode %d, fileId %s, url %s", Integer.valueOf(i17), gVar.field_fileId, gVar.field_fileUrl);
                String str2 = gVar.field_fileUrl;
                if (j2Var != null) {
                    j2Var.a(str2, true);
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
