package jo1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CleanWxFileIndexEvent;
import com.tencent.mm.console.o0$$g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import ho1.l0;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.UUID;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import tw4.e1;
import tw4.u7;
import vl1.x;

/* loaded from: classes10.dex */
public class a implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) throws NoSuchAlgorithmException {
        if (strArr.length == 0) {
            return false;
        }
        String str2 = strArr[0];
        str2.getClass();
        if (!str2.equals("//clean") || strArr.length < 2) {
            return false;
        }
        String str3 = strArr[1];
        str3.getClass();
        switch (str3) {
            case "rescan-rescue":
                j1.u().d().x(y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_RESCUE_CURSOR_LONG_SYNC, Long.MIN_VALUE);
                j1.u().d().x(y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_SCAN_CURSOR_LONG_SYNC, Long.MIN_VALUE);
                j1.u().d().x(y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_SCAN_DONE_LONG_SYNC, Long.MIN_VALUE);
                u7.makeText(context, "Reset rescue cursor.", 0).show();
                break;
            case "force-clean-modules":
                l0.f263694a = true;
                break;
            case "dump-wxindex":
                final r3 r3VarP = e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, false, null);
                ((t0) t0.f344539d).a(new Runnable() { // from class: jo1.a$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i16;
                        long[] jArr;
                        UUID uuid;
                        final r3 r3Var = r3VarP;
                        long[] jArr2 = new long[43];
                        Cursor cursorRawQueryWithFactory = x.f384279a.l().f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT msgId, msgType, msgSubType, diskSpace, path, linkUUID FROM WxFileIndex3", null, "WxFileIndex3");
                        while (true) {
                            try {
                                if (!cursorRawQueryWithFactory.moveToNext()) {
                                    break;
                                }
                                int i17 = cursorRawQueryWithFactory.getInt(2);
                                long j16 = cursorRawQueryWithFactory.getLong(3);
                                byte[] blob = cursorRawQueryWithFactory.getBlob(5);
                                if (blob == null || blob.length != 16) {
                                    jArr = jArr2;
                                    uuid = null;
                                } else {
                                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(blob);
                                    jArr = jArr2;
                                    uuid = new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
                                }
                                m2.j("MicroMsg.WxFileIndexStorage", "[%d, %d, %d] %d  %s %s", Long.valueOf(cursorRawQueryWithFactory.getLong(0)), Integer.valueOf(cursorRawQueryWithFactory.getInt(1)), Integer.valueOf(i17), Long.valueOf(j16), cursorRawQueryWithFactory.getString(4), uuid == null ? "" : "{" + uuid + "}");
                                if (i17 < 0) {
                                    jArr2 = jArr;
                                } else if (i17 < 43) {
                                    jArr[i17] = jArr[i17] + j16;
                                    jArr2 = jArr;
                                } else {
                                    jArr2 = jArr;
                                }
                            } finally {
                            }
                        }
                        long[] jArr3 = jArr2;
                        cursorRawQueryWithFactory.close();
                        for (i16 = 0; i16 < 43; i16++) {
                            m2.j("MicroMsg.WxFileIndexStorage", "> SubType %2d: %d", Integer.valueOf(i16), Long.valueOf(jArr3[i16]));
                        }
                        u0 u0Var = t0.f344539d;
                        Objects.requireNonNull(r3Var);
                        ((t0) u0Var).B(new Runnable() { // from class: jo1.a$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                r3Var.dismiss();
                            }
                        });
                    }
                });
                break;
            case "fill-test":
                ((t0) t0.f344539d).a(new a$$a());
                co.a.makeText(context, "Done.", 1).show();
                break;
            case "report-cheat":
                boolean zEquals = strArr.length > 2 ? "1".equals(strArr[2]) : false;
                boolean zEquals2 = strArr.length > 3 ? "1".equals(strArr[3]) : false;
                r4 r4VarE = r4.E("clean_status_report", j1.b().h(), 1);
                if (zEquals2) {
                    r4VarE.C("scan_cheat", true);
                } else {
                    r4VarE.R("scan_cheat");
                }
                if (zEquals) {
                    r4VarE.C("report_cheat", true);
                } else {
                    r4VarE.R("report_cheat");
                }
                co.a.makeText(context, "Report cheat - scan: " + zEquals2 + ", report: " + zEquals, 1).show();
                break;
            case "debug-detail-list":
                l0.f263696c = true;
                break;
            case "scan":
                ((t0) t0.f344539d).c(new o0$$g(x.f384279a));
                u7.makeText(context, "trigger scan now.", 0).show();
                break;
            case "delay":
                if (strArr.length >= 5) {
                    l0.f263695b = new long[]{x8.U(strArr[2], 0L) * 1000, x8.U(strArr[3], 0L) * 1000, x8.U(strArr[4], 0L) * 100};
                    break;
                }
                break;
            case "reset":
                r4.H("CleanCalcMMKV").S(new String[]{"CleanCalcAlreadyResetIndex", "CleanCalcResetIndexTime"});
                new CleanWxFileIndexEvent().e();
                u7.makeText(context, "clean wx file index now.", 0).show();
                break;
        }
        return false;
    }
}
