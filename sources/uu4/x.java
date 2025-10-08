package uu4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import wq4.hu5;
import wq4.v53;

/* loaded from: classes4.dex */
public class x extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f376156e = {l0.getCreateSQLs(w.f376155p, "GetEmotionListCache")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376157d;

    public x(i0 i0Var) {
        super(i0Var, w.f376155p, "GetEmotionListCache", null);
        this.f376157d = i0Var;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0053: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:22:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[PHI: r2 r3
  0x0035: PHI (r2v4 wq4.hu5) = (r2v8 wq4.hu5), (r2v6 wq4.hu5) binds: [B:18:0x004e, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v5 android.database.Cursor) binds: [B:18:0x004e, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.hu5 G0() {
        /*
            r11 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            ht4.i0 r3 = r11.f376157d     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.lang.String r4 = "GetEmotionListCache"
            r5 = 0
            java.lang.String r6 = "reqType=?"
            java.lang.String[] r7 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.lang.String r8 = "Smiley_panel_req_type"
            r7[r0] = r8     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r3 = r3.l(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            if (r3 == 0) goto L33
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            if (r4 == 0) goto L33
            uu4.w r4 = new uu4.w     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            r4.<init>(r3)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            wq4.hu5 r5 = new wq4.hu5     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            r5.<init>()     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            byte[] r4 = r4.field_cache     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            r5.parseFrom(r4)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L52
            r2 = r5
            goto L33
        L31:
            r4 = move-exception
            goto L3d
        L33:
            if (r3 == 0) goto L51
        L35:
            r3.close()
            goto L51
        L39:
            r0 = move-exception
            goto L54
        L3b:
            r4 = move-exception
            r3 = r2
        L3d:
            java.lang.String r5 = "MicroMsg.emoji.Storage"
            java.lang.String r6 = "exception:%s"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L52
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L52
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.c4.c(r4)     // Catch: java.lang.Throwable -> L52
            r1[r0] = r4     // Catch: java.lang.Throwable -> L52
            com.tencent.mm.sdk.platformtools.m2.e(r5, r6, r1)     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L51
            goto L35
        L51:
            return r2
        L52:
            r0 = move-exception
            r2 = r3
        L54:
            if (r2 == 0) goto L59
            r2.close()
        L59:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.x.G0():wq4.hu5");
    }

    public boolean O0(int i16, v53 v53Var) {
        if (v53Var == null) {
            return false;
        }
        try {
            this.f376157d.delete("GetEmotionListCache", "reqType=?", new String[]{String.valueOf(i16)});
            return insert(new w(i16 + "", v53Var.toByteArray()));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.emoji.Storage", "exception:%s", c4.c(e16));
            return false;
        }
    }

    public boolean R0(hu5 hu5Var) {
        if (hu5Var == null) {
            return false;
        }
        try {
            this.f376157d.delete("GetEmotionListCache", "reqType=?", new String[]{"Smiley_panel_req_type"});
            return insert(new w("Smiley_panel_req_type", hu5Var.toByteArray()));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.emoji.Storage", "exception:%s", c4.c(e16));
            return false;
        }
    }

    public byte[] x0(String str) {
        Cursor cursorL = this.f376157d.l("GetEmotionListCache", null, "reqType=?", new String[]{str}, null, null, null);
        if (cursorL != null) {
            bArr = cursorL.moveToFirst() ? new w(cursorL).field_cache : null;
            cursorL.close();
        }
        return bArr;
    }
}
