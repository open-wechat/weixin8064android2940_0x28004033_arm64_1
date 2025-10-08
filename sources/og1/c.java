package og1;

import bv4.n0;
import com.tencent.mm.jniinterface.AesEcb;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import cu1.h;
import gz.g;
import hg1.i;
import java.io.IOException;
import java.util.LinkedList;
import nt0.n8;
import qg1.a0;
import qg1.b0;
import qt1.s;
import wq4.hc;

/* loaded from: classes13.dex */
public class c extends i {
    public final String A;
    public final int B;
    public final int C;
    public final byte[] D;

    /* renamed from: u, reason: collision with root package name */
    public final a0 f319461u;

    /* renamed from: v, reason: collision with root package name */
    public final b0 f319462v;

    /* renamed from: w, reason: collision with root package name */
    public final v0 f319463w;

    /* renamed from: x, reason: collision with root package name */
    public final byte[] f319464x;

    /* renamed from: y, reason: collision with root package name */
    public int f319465y;

    /* renamed from: z, reason: collision with root package name */
    public int f319466z;

    public c(String str, int i16, LinkedList linkedList, String str2, v0 v0Var, byte[] bArr) {
        a0 a0Var = new a0();
        this.f319461u = a0Var;
        this.f319462v = new b0();
        this.f319463w = null;
        this.f319465y = 0;
        this.f319466z = 0;
        this.B = 0;
        a0Var.f336710d = str;
        a0Var.f336711e = i16;
        this.C = i16;
        if (i16 == 1) {
            hc hcVar = new hc();
            hcVar.f400722e = linkedList;
            hcVar.f400721d = linkedList.size();
            try {
                byte[] byteArray = hcVar.toByteArray();
                this.f319464x = byteArray;
                this.B = byteArray.length;
            } catch (IOException e16) {
                m2.e("MicroMsg.BakSceneDataPush", "backList to buffer error", null);
                m2.n("MicroMsg.BakSceneDataPush", e16, "", new Object[0]);
            }
        } else {
            this.A = str2;
            this.B = (int) w6.l(str2);
        }
        int i17 = this.B;
        a0 a0Var2 = this.f319461u;
        a0Var2.f336712f = i17 + (16 - (i17 % 16));
        m2.j("MicroMsg.BakSceneDataPush", "BakSceneDataPush init:%s  type:%d, localTotalLen:%d, reqDataSize:%d", a0Var2.f336710d, Integer.valueOf(a0Var2.f336711e), Integer.valueOf(this.B), Integer.valueOf(this.f319461u.f336712f));
        this.f319463w = v0Var;
        this.D = bArr;
    }

    @Override // hg1.i
    public boolean P() throws Throwable {
        int i16;
        byte[] bArrO;
        int i17 = this.B;
        if (this.C == 1) {
            bArrO = this.f319464x;
            i16 = i17;
        } else {
            i16 = (int) (((long) (i17 - this.f319466z)) <= 524288 ? i17 - r3 : 524288L);
            bArrO = null;
            int i18 = 3;
            while (true) {
                int i19 = i18 - 1;
                if (i18 <= 0 || bArrO != null) {
                    break;
                }
                String str = this.A;
                if (x8.K0(str) || !str.startsWith(n8.b().e())) {
                    bArrO = w6.O(str, this.f319466z, i16);
                } else {
                    String strSubstring = str.substring(str.lastIndexOf("/") + 1);
                    m2.j("MicroMsg.BakSceneDataPush", "md5:%s", strSubstring);
                    EmojiInfo emojiInfoN = ((h) ((g) ((s) n0.c(s.class))).aa()).N(strSubstring);
                    if (emojiInfoN == null || (emojiInfoN.field_reserved4 & 1) != 1) {
                        bArrO = w6.O(str, this.f319466z, i16);
                    } else {
                        byte[] bArrZ = ((h) ((g) ((s) n0.c(s.class))).aa()).z(emojiInfoN);
                        byte[] bArr = new byte[i16];
                        System.arraycopy(bArrZ, this.f319466z, bArr, 0, i16);
                        bArrO = bArr;
                    }
                }
                i18 = i19;
            }
            if (bArrO == null) {
                m2.e("MicroMsg.BakSceneDataPush", "read file error, offset%d, len:%d", Integer.valueOf(this.f319466z), Integer.valueOf(i16));
            }
        }
        int i26 = this.f319466z;
        this.f319465y = i26;
        int i27 = i26 + i16;
        this.f319466z = i27;
        byte[] bArr2 = this.D;
        if (bArr2 != null) {
            bArrO = AesEcb.aesCryptEcb(bArrO, bArr2, true, i27 == i17);
        }
        int i28 = this.f319465y;
        a0 a0Var = this.f319461u;
        a0Var.f336713g = i28;
        a0Var.f336714h = i28 + (bArrO != null ? bArrO.length : 0);
        a0Var.f336716m = new com.tencent.mm.protobuf.g(bArrO);
        a0Var.f336717n = 0;
        m2.j("MicroMsg.BakSceneDataPush", "doSecne %s---total:%d, start:%d, offset:%d, data.len:%d", a0Var.f336710d, Integer.valueOf(i17), Integer.valueOf(this.f319465y), Integer.valueOf(this.f319466z), Integer.valueOf(a0Var.f336714h));
        return super.P();
    }

    @Override // hg1.i
    public f R() {
        return this.f319461u;
    }

    @Override // hg1.i
    public f S() {
        return this.f319462v;
    }

    @Override // hg1.i
    public void U(int i16) throws Throwable {
        b0 b0Var = this.f319462v;
        m2.j("MicroMsg.BakSceneDataPush", "onSceneEnd id:%s, type:%d, s:%d, e:%d, status:%d", b0Var.f336720d, Integer.valueOf(b0Var.f336721e), Integer.valueOf(b0Var.f336722f), Integer.valueOf(b0Var.f336723g), Integer.valueOf(b0Var.f336724h));
        int i17 = b0Var.f336724h;
        if (i17 != 0) {
            m2.e("MicroMsg.BakSceneDataPush", "status:%d", Integer.valueOf(i17));
            N(4, b0Var.f336724h, "error");
            return;
        }
        v0 v0Var = this.f319463w;
        a0 a0Var = this.f319461u;
        long j16 = a0Var.f336714h - a0Var.f336713g;
        int i18 = this.B;
        v0Var.S(j16, i18, this);
        if (this.f319466z != i18) {
            P();
        } else {
            m2.j("MicroMsg.BakSceneDataPush", "back complete: %s,  %d", a0Var.f336710d, Integer.valueOf(i18));
            N(0, 0, oa.b.SUCCESS);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5;
    }
}
