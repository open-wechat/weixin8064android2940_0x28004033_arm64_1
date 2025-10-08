package oh3;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import gl.d4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes7.dex */
public class o1 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f319787d;

    public o1(p1 p1Var) {
        this.f319787d = p1Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        p1 p1Var = this.f319787d;
        if (i16 == -21006 || i16 == -21005) {
            p1Var.a();
            return 0;
        }
        mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(str);
        if (yVarO0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgCDNService", "onCdnCallback info null, mediaId[%s]", str);
            p1Var.a();
            return 0;
        }
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgCDNService", "[record] tran fail, startRet[%d], mediaId[%s], type[%d]", Integer.valueOf(i16), str, Integer.valueOf(yVarO0.field_type));
            if (-5103059 == i16) {
                yVarO0.field_status = 4;
            } else {
                yVarO0.field_status = 3;
            }
            yVarO0.field_errCode = i16;
            ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).update(yVarO0, d4.COL_LOCALID);
            p1Var.a();
        } else if (fVar != null) {
            yVarO0.field_offset = (int) fVar.field_finishedLength;
            yVarO0.field_totalLen = (int) fVar.field_toltalLength;
            yVarO0.field_status = 1;
            ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).update(yVarO0, d4.COL_LOCALID);
        } else if (gVar != null) {
            Object[] objArr = new Object[8];
            objArr[0] = Integer.valueOf(gVar.field_retCode);
            objArr[1] = Integer.valueOf(gVar.field_UploadHitCacheType);
            objArr[2] = Boolean.valueOf(z16);
            objArr[3] = Boolean.valueOf(gVar.field_exist_whencheck);
            objArr[4] = x8.G1(gVar.field_aesKey);
            objArr[5] = gVar.field_filemd5;
            objArr[6] = str;
            objArr[7] = Boolean.valueOf(1 == yVarO0.field_type);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "[record] summersafecdn cdnCallback upload attach by cdn, retCode:%d isHitCacheUpload: %d, onlyCheckExist[%b], exist[%b], aesKey[%s], md5[%s], mediaId:%s, isDownload:%b", objArr);
            int i17 = gVar.field_retCode;
            if (i17 >= 0) {
                yVarO0.field_status = 2;
                if (1 == yVarO0.field_type) {
                    String str2 = yVarO0.field_path + ".temp";
                    String str3 = yVarO0.field_path;
                    p1Var.getClass();
                    if (x8.K0(str2) || x8.K0(str3)) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgCDNService", "do rename and copy file, but path error", null);
                    } else {
                        z7 z7VarA = z7.a(str2);
                        String str4 = z7VarA.f199965f;
                        if (str4 != null) {
                            String strK = e8.k(str4, false, false);
                            if (!str4.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        z7 z7VarA2 = z7.a(str3);
                        String str5 = z7VarA2.f199965f;
                        if (str5 != null) {
                            String strK2 = e8.k(str5, false, false);
                            if (!str5.equals(strK2)) {
                                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                            }
                        }
                        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
                        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
                        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                            com.tencent.mm.vfs.z2 z2VarO3 = b3Var.o(z7VarA2, null);
                            if (z2VarO2.a() && z2VarO3.a()) {
                                try {
                                    z2VarO3.f199952a.v(z2VarO3.f199953b, z2VarO2.f199952a, z2VarO2.f199953b);
                                } catch (IOException unused) {
                                }
                            }
                        }
                    }
                    ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(yVarO0.field_path, 19, null, null);
                    ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).delete(yVarO0, d4.COL_LOCALID);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "transfer done, mediaid=%s, md5=%s", gVar.f214923a, str);
                    if (gVar.b()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "summersafecdn isUploadBySafeCDNWithMD5 field_upload_by_safecdn[%b], field_UploadHitCacheType[%d], crc[%d], aeskey[%s], newmd5[%s]", Boolean.valueOf(gVar.field_upload_by_safecdn), Integer.valueOf(gVar.field_UploadHitCacheType), Integer.valueOf(gVar.field_filecrc), gVar.field_aesKey, gVar.field_mp4identifymd5);
                        rg0.j1.n().f345592b.g(new k0(gVar.field_fileId, gVar.field_filemd5, gVar.field_mp4identifymd5, gVar.field_filecrc, new n1(this, yVarO0, gVar)));
                        return 0;
                    }
                    yVarO0.field_cdnKey = gVar.field_aesKey;
                    yVarO0.field_cdnUrl = gVar.field_fileId;
                    ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).update(yVarO0, d4.COL_LOCALID);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgCDNService", "transfer error, mediaid=%s, retCode:%d", gVar.f214923a, Integer.valueOf(i17));
                int i18 = gVar.field_retCode;
                if (-5103059 == i18) {
                    yVarO0.field_status = 4;
                } else {
                    yVarO0.field_status = 3;
                }
                yVarO0.field_errCode = i18;
                ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).update(yVarO0, d4.COL_LOCALID);
            }
            p1Var.a();
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
