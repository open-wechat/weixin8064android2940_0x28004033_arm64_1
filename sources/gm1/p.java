package gm1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import gl.r1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class p extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f254489e = {ht4.l0.getCreateSQLs(o.f254486t, "CardQrCodeDataInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f254490d;

    public p(ht4.i0 i0Var) {
        super(i0Var, o.f254486t, "CardQrCodeDataInfo", r1.f252139i);
        this.f254490d = i0Var;
    }

    public List G0(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = this.f254490d.j("select * from CardQrCodeDataInfo where card_id =? AND status=0", new String[]{str});
        while (cursorJ != null) {
            try {
                try {
                    if (!cursorJ.moveToNext()) {
                        break;
                    }
                    o oVar = new o();
                    oVar.convertFrom(cursorJ);
                    arrayList.add(oVar);
                } catch (Exception e16) {
                    m2.e("MicroMsg.CardQrCodeDataInfoStorage", "getCardQrcodeByCardId error!", e16.getMessage());
                }
            } finally {
                cursorJ.close();
            }
        }
        if (cursorJ != null) {
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: all -> 0x0038, Exception -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0014, B:6:0x001a, B:15:0x003c), top: B:25:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[PHI: r4
  0x0047: PHI (r4v7 gm1.o) = (r4v4 gm1.o), (r4v8 gm1.o) binds: [B:19:0x0058, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public gm1.o O0(java.lang.String r8) {
        /*
            r7 = this;
            ht4.i0 r0 = r7.f254490d
            java.lang.String[] r1 = new java.lang.String[]{r8}
            java.lang.String r2 = "select * from CardQrCodeDataInfo where card_id =? AND status=1  limit 1"
            android.database.Cursor r0 = r0.j(r2, r1)
            r1 = 1
            r2 = 0
            java.lang.String r3 = "MicroMsg.CardQrCodeDataInfoStorage"
            r4 = 0
            if (r0 == 0) goto L3c
            int r5 = r0.getCount()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r5 <= 0) goto L3c
            r0.moveToPosition(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            gm1.o r5 = new gm1.o     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r5.<init>()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r5.convertFrom(r0)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L38
            java.lang.String r4 = "getCardQrcodeShowingByCardId  success! card_id = %s, code_id = %s "
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L38
            r6[r2] = r8     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L38
            java.lang.String r8 = r5.field_code_id     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L38
            r6[r1] = r8     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L38
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r6)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L38
            r4 = r5
            goto L45
        L35:
            r8 = move-exception
            r4 = r5
            goto L4b
        L38:
            r8 = move-exception
            goto L5c
        L3a:
            r8 = move-exception
            goto L4b
        L3c:
            java.lang.String r5 = "getCardQrcodeShowingByCardId  is empty! card_id = %s"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            com.tencent.mm.sdk.platformtools.m2.e(r3, r5, r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
        L45:
            if (r0 == 0) goto L5b
        L47:
            r0.close()
            goto L5b
        L4b:
            java.lang.String r5 = "getCardQrcodeShowingByCardId error!"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L38
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L38
            r1[r2] = r8     // Catch: java.lang.Throwable -> L38
            com.tencent.mm.sdk.platformtools.m2.e(r3, r5, r1)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L5b
            goto L47
        L5b:
            return r4
        L5c:
            if (r0 == 0) goto L61
            r0.close()
        L61:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gm1.p.O0(java.lang.String):gm1.o");
    }

    public boolean e(String str) {
        o oVar = new o();
        oVar.field_card_id = str;
        boolean zDelete = delete(oVar, "card_id");
        if (zDelete) {
            m2.j("MicroMsg.CardQrCodeDataInfoStorage", "delete qrCodeData by cardId  success! card_id = %s", str);
        } else {
            m2.e("MicroMsg.CardQrCodeDataInfoStorage", "delete qrCodeData by cardId  failure! card_id = %s", str);
        }
        return zDelete;
    }

    public boolean x0(String str, String str2) {
        o oVar = new o();
        oVar.field_card_id = str;
        oVar.field_code_id = str2;
        boolean zDelete = delete(oVar, "card_id", "code_id");
        if (zDelete) {
            m2.j("MicroMsg.CardQrCodeDataInfoStorage", "delete qrCodeData  success! card_id = %s, code_id = %s", oVar.field_card_id, oVar.field_code_id);
        } else {
            m2.e("MicroMsg.CardQrCodeDataInfoStorage", "delete qrCodeData  failure! card_id = %s, code_id = %s", oVar.field_card_id, oVar.field_code_id);
        }
        return zDelete;
    }
}
