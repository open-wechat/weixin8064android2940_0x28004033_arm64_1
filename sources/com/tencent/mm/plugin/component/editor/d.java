package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.ConcurrentHashMap;
import wq4.zk0;

/* loaded from: classes13.dex */
public class d implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f91125d;

    public d(f fVar) {
        this.f91125d = fVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        f fVar2 = this.f91125d;
        c cVar = (c) fVar2.f91132b.get(str);
        if (cVar == null) {
            m2.e("MicroMsg.editor.EditorCdnManager", "cdn info is null!!!", null);
            return 0;
        }
        b bVar = b.OUT_OF_DATE;
        b bVar2 = b.ERR;
        ConcurrentHashMap concurrentHashMap = fVar2.f91132b;
        String str2 = cVar.f91113b;
        if (i16 != 0) {
            m2.e("MicroMsg.editor.EditorCdnManager", "transfer err! startRet: %s. cdnInfo:%s", Integer.valueOf(i16), cVar);
            if (-5103059 == i16) {
                f.a(fVar2, cVar, bVar);
            } else {
                f.a(fVar2, cVar, bVar2);
            }
            concurrentHashMap.remove(str2);
            return 0;
        }
        if (fVar != null) {
            cVar.f91118g = fVar.field_finishedLength;
            cVar.f91117f = fVar.field_toltalLength;
            f.a(fVar2, cVar, b.TRAN);
        } else if (gVar != null) {
            if (gVar.field_retCode >= 0) {
                boolean z17 = cVar.f91121j;
                if (z17) {
                    cVar.f91120i = gVar.field_aesKey;
                    cVar.f91119h = gVar.field_fileUrl;
                }
                boolean zEndsWith = str.endsWith("_t");
                zk0 zk0Var = cVar.f91112a;
                if (zEndsWith) {
                    zk0Var.f0(cVar.f91120i);
                    zk0Var.g0(cVar.f91119h);
                } else {
                    zk0Var.d0(cVar.f91120i);
                    zk0Var.e0(cVar.f91119h);
                    if (z17) {
                        if (cVar.f91114c == 4) {
                            m2.j("MicroMsg.editor.EditorCdnManager", "video stream, id:%s", gVar.field_videoFileId);
                            zk0Var.W0(gVar.field_videoFileId);
                        }
                    }
                }
                m2.j("MicroMsg.editor.EditorCdnManager", "transfer done, mediaId=%s completeResult.mediaId=%s aesKey=%s completeInfo=%s", str, gVar.f214923a, gVar.field_aesKey, gVar.toString());
                f.a(fVar2, cVar, b.SUCC);
            } else {
                m2.e("MicroMsg.editor.EditorCdnManager", "transfer err. mediaId=%s completeResult.mediaId=%s aesKey=%s completeInfo=%s", str, gVar.f214923a, gVar.field_aesKey, gVar.toString());
                if (-5103059 == gVar.field_retCode) {
                    f.a(fVar2, cVar, bVar);
                } else {
                    f.a(fVar2, cVar, bVar2);
                }
            }
            concurrentHashMap.remove(str2);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
