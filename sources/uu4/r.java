package uu4;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import wq4.d53;

/* loaded from: classes4.dex */
public class r extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f376147e = {l0.getCreateSQLs(q.f376146p, "EmotionDesignerInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376148d;

    public r(i0 i0Var) {
        super(i0Var, q.f376146p, "EmotionDesignerInfo", null);
        this.f376148d = i0Var;
    }

    public void G0(String str, d53 d53Var) {
        if (x8.K0(str) || d53Var == null) {
            m2.s("MicroMsg.emoji.EmotionDesignerInfo", "saveDesignerSimpleInfoResponseByID failed. designerID or response is null.", null);
            return;
        }
        try {
            q qVar = new q();
            qVar.field_designerIDAndType = str + 0;
            qVar.field_content = d53Var.toByteArray();
            ContentValues contentValuesConvertTo = qVar.convertTo();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(0);
            if (this.f376148d.d("EmotionDesignerInfo", "designerIDAndType", contentValuesConvertTo) > 0) {
                m2.j("MicroMsg.emoji.EmotionDesignerInfo", "saveDesignerSimpleInfoResponseByID success. designerID:%s", str);
            } else {
                m2.j("MicroMsg.emoji.EmotionDesignerInfo", "saveDesignerSimpleInfoResponseByID failed. designerID:%s", str);
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.emoji.EmotionDesignerInfo", "saveDesignerSimpleInfoResponseByID exception:%s", c4.c(e16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[PHI: r0 r2
  0x0051: PHI (r0v7 android.database.Cursor) = (r0v6 android.database.Cursor), (r0v8 android.database.Cursor) binds: [B:22:0x0067, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r2v4 wq4.d53) = (r2v8 wq4.d53), (r2v6 wq4.d53) binds: [B:22:0x0067, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.d53 x0(java.lang.String r13) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r13)
            java.lang.String r1 = "MicroMsg.emoji.EmotionDesignerInfo"
            r2 = 0
            if (r0 == 0) goto Lf
            java.lang.String r13 = "getDesignerSimpleInfoResponseByID failed. Designer ID is null."
            com.tencent.mm.sdk.platformtools.m2.s(r1, r13, r2)
            return r2
        Lf:
            java.lang.String r0 = "content"
            java.lang.String[] r5 = new java.lang.String[]{r0}
            java.lang.String r6 = "designerIDAndType=? "
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            r13 = 0
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            java.lang.String[] r7 = new java.lang.String[]{r0}
            ht4.i0 r3 = r12.f376148d     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r4 = "EmotionDesignerInfo"
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 2
            android.database.Cursor r0 = r3.k(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            if (r0 == 0) goto L4f
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6b
            if (r3 == 0) goto L4f
            wq4.d53 r3 = new wq4.d53     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6b
            r3.<init>()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6b
            byte[] r4 = r0.getBlob(r13)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6b
            r3.parseFrom(r4)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6b
            r2 = r3
            goto L4f
        L4d:
            r3 = move-exception
            goto L59
        L4f:
            if (r0 == 0) goto L6a
        L51:
            r0.close()
            goto L6a
        L55:
            r13 = move-exception
            goto L6d
        L57:
            r3 = move-exception
            r0 = r2
        L59:
            java.lang.String r4 = "exception:%s"
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L6b
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.c4.c(r3)     // Catch: java.lang.Throwable -> L6b
            r5[r13] = r3     // Catch: java.lang.Throwable -> L6b
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r5)     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L6a
            goto L51
        L6a:
            return r2
        L6b:
            r13 = move-exception
            r2 = r0
        L6d:
            if (r2 == 0) goto L72
            r2.close()
        L72:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.r.x0(java.lang.String):wq4.d53");
    }
}
