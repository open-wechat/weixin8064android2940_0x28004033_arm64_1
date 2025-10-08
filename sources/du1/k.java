package du1;

import bv4.n0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.r6;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import wq4.qh0;

/* loaded from: classes10.dex */
public class k implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f216096d;

    public k(l lVar) {
        this.f216096d = lVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws Throwable {
        l lVar = this.f216096d;
        if (!x8.K0(lVar.f216108r) && str.equals(lVar.f216108r)) {
            if (i16 == -21006) {
                lVar.L(lVar.f216099f, 6, 0, lVar.f216108r);
                return 0;
            }
            if (i16 != 0) {
                m2.e("MicroMsg.emoji.NetSceneExchangeEmotionPack", "download emoji pack failed. mProductId:%s:", lVar.f216099f);
                lVar.L(lVar.f216099f, -1, 0, lVar.f216108r);
                return 0;
            }
            if (fVar != null) {
                long j16 = fVar.field_finishedLength;
                long j17 = fVar.field_toltalLength;
                if (j16 == j17) {
                    return 0;
                }
                String str2 = lVar.f216108r;
                if (!lVar.f216109s) {
                    lVar.L(lVar.f216099f, 6, (int) ((j16 / j17) * 100.0f), str2);
                }
                return 0;
            }
            if (gVar != null) {
                g0.INSTANCE.c(10625, 2, gVar.field_fileId, lVar.f216099f, gVar.field_transInfo);
                int i17 = gVar.field_retCode;
                if (i17 == 0) {
                    String productId = lVar.f216099f;
                    kotlin.jvm.internal.o.g(productId, "productId");
                    m2.j("MicroMsg.EmojiPackSyncManager", "checkPack: ".concat(productId), null);
                    ah0.v.J(null, new jq.j(productId, jq.k.f281942d));
                    try {
                        if (cu1.c.f206111b == null) {
                            synchronized (cu1.c.class) {
                                cu1.c.f206111b = new cu1.c();
                            }
                        }
                        cu1.c cVar = cu1.c.f206111b;
                        String str3 = lVar.f216099f;
                        ArrayList arrayList = cVar.f206112a;
                        if (arrayList != null && arrayList.contains(str3)) {
                            cVar.f206112a.remove(str3);
                        }
                        EmojiLogic.w(lVar.f216099f, lVar.f216100g, lVar.f216102i, lVar.f216103m, lVar.f216111u);
                        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                        r4.f().c().doNotify();
                        bq.p.a(((qh0) lVar.f216097d.f66621b.f66604a).f408272e);
                        lVar.L(lVar.f216099f, 7, 100, lVar.f216108r);
                        r6 r6Var = new r6(vj0.b.t() + lVar.f216099f);
                        if (r6Var.x() && r6Var.m()) {
                            r6Var.l();
                        }
                        l.K(lVar, lVar.f216099f, true);
                        return 0;
                    } catch (Exception unused) {
                        m2.e("MicroMsg.emoji.NetSceneExchangeEmotionPack", "unzip emoji package Error." + new c4(), null);
                        lVar.L(lVar.f216099f, -1, 0, lVar.f216108r);
                        l.K(lVar, lVar.f216099f, false);
                        return 0;
                    } catch (OutOfMemoryError unused2) {
                        m2.e("MicroMsg.emoji.NetSceneExchangeEmotionPack", "unzip emoji package Out Of Memory Error." + new c4(), null);
                        lVar.L(lVar.f216099f, -1, 0, lVar.f216108r);
                        l.K(lVar, lVar.f216099f, false);
                        return 0;
                    }
                }
                m2.e("MicroMsg.emoji.NetSceneExchangeEmotionPack", "donwload emoji pack faild. ProductId:%s code:%d ", lVar.f216099f, Integer.valueOf(i17));
                lVar.L(lVar.f216099f, -1, 0, lVar.f216108r);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
