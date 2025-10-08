package g02;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import vz1.s1;

/* loaded from: classes10.dex */
public final class p extends b {

    /* renamed from: g */
    public final oh5.g f234651g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ug0.o plugin) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f234651g = oh5.h.a(j.f234607d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x02ae A[PHI: r18 r21 r22
  0x02ae: PHI (r18v5 uh5.a) = (r18v4 uh5.a), (r18v10 uh5.a), (r18v10 uh5.a) binds: [B:411:0x02a8, B:343:0x01f2, B:387:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x02ae: PHI (r21v5 java.lang.String) = (r21v4 java.lang.String), (r21v10 java.lang.String), (r21v10 java.lang.String) binds: [B:411:0x02a8, B:343:0x01f2, B:387:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x02ae: PHI (r22v5 boolean) = (r22v4 boolean), (r22v9 boolean), (r22v9 boolean) binds: [B:411:0x02a8, B:343:0x01f2, B:387:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0289 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x027b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:494:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:498:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(g02.p r24, java.lang.String r25, hu0.j1 r26, kotlin.coroutines.Continuation r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g02.p.P3(g02.p, java.lang.String, hu0.j1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        T3();
    }

    public final void Q3(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.Fav.FavCdnDownloadServiceFSC", "cancelTask ".concat(mediaId), null);
        us4.i.d(L3(), null, new h(((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).da(mediaId), mediaId, this, null), 1, null);
    }

    public final us4.h R3() {
        return (us4.h) ((oh5.n) this.f234651g).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object S3(java.lang.String r25, dm.l r26, boolean r27, wq4.zk0 r28, boolean r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g02.p.S3(java.lang.String, dm.l, boolean, wq4.zk0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void T3() {
        us4.i.d(L3(), null, new m(this, null), 1, null);
    }

    public final void U3(s1 s1Var, boolean z16) {
        m2.j("MicroMsg.Fav.FavCdnDownloadServiceFSC", "startCdnTask:" + s1Var.toJSON(), null);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_FavCdnService";
        lVar.field_mediaId = s1Var.field_dataId;
        lVar.f214951h = 2;
        lVar.field_appType = 10;
        lVar.f214948e = false;
        lVar.field_totalLen = s1Var.field_totalLen;
        lVar.field_aesKey = s1Var.field_cdnKey;
        lVar.field_fileId = s1Var.field_cdnUrl;
        lVar.field_priority = 2;
        lVar.field_fullpath = w6.i(s1Var.field_path, false) + ".temp";
        lVar.field_needStorage = true;
        int i16 = s1Var.field_dataType;
        lVar.field_isStreamMedia = i16 == 4;
        lVar.Y = 4;
        if (i16 == 4) {
            lVar.field_fileType = K3(s1Var, 10002);
        } else {
            lVar.field_fileType = K3(s1Var, 10001);
        }
        if (z16) {
            int i17 = lVar.field_fileType;
            if (i17 == 10007) {
                lVar.field_fileType = 10001;
            } else {
                lVar.field_fileType = i17 != 10001 ? 10001 : 10002;
            }
        }
        ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).getClass();
        hu0.v vVarCa = c3.Ca();
        us4.i.d(L3(), null, new o(vVarCa != null ? vVarCa.S3(lVar) : null, this, s1Var, null), 1, null);
    }
}
