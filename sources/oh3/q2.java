package oh3;

import java.io.ByteArrayOutputStream;
import wq4.zk0;

/* loaded from: classes7.dex */
public class q2 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk0 f319796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f319797e;

    public q2(r2 r2Var, zk0 zk0Var, String str) {
        this.f319796d = zk0Var;
        this.f319797e = str;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        boolean z17;
        String str2 = this.f319797e;
        zk0 zk0Var = this.f319796d;
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "[record] downloadTpThumbUrl done id:%s, mediaId:%s, thumbPath:%s", zk0Var.T, str, str2);
            z17 = true;
        } else {
            z17 = false;
        }
        if (i16 != 0 || (gVar != null && gVar.field_retCode != 0)) {
            Object[] objArr = new Object[5];
            objArr[0] = zk0Var.T;
            objArr[1] = str;
            objArr[2] = str2;
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = Integer.valueOf(gVar == null ? 0 : gVar.field_retCode);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgSendService", "[record] downloadTpThumbUrl error id:%s, mediaId:%s, thumbPath:%s err:(%d,%d)", objArr);
            z17 = true;
        }
        if (z17) {
            String strSubstring = (str == null || !str.endsWith("_tp")) ? str : str.substring(0, str.length() - 3);
            mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(strSubstring);
            if (yVarO0 == null) {
                Object[] objArr2 = new Object[6];
                objArr2[0] = zk0Var.T;
                objArr2[1] = str;
                objArr2[2] = strSubstring;
                objArr2[3] = str2;
                objArr2[4] = Integer.valueOf(i16);
                objArr2[5] = Integer.valueOf(gVar == null ? 0 : gVar.field_retCode);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgSendService", "[record] downloadTpThumbUrl error id:%s, mediaId:%s, tempMediaId:%s, thumbPath:%s err:(%d,%d)", objArr2);
                return 0;
            }
            yVarO0.field_status = 0;
            ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).replace(yVarO0);
            ((k1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Fa()).b();
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
