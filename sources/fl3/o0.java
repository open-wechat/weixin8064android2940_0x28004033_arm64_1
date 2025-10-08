package fl3;

import android.text.TextUtils;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBSelectDemoUI;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDirectCursor;

/* loaded from: classes10.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f231444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerDBSelectDemoUI f231445e;

    public o0(String str, RepairerDBSelectDemoUI repairerDBSelectDemoUI) {
        this.f231444d = str;
        this.f231445e = repairerDBSelectDemoUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        RepairerDBSelectDemoUI repairerDBSelectDemoUI = this.f231445e;
        String str = this.f231444d;
        StringBuilder sb6 = new StringBuilder();
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = System.currentTimeMillis();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQueryWithFactory = rg0.j1.u().f345459f.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, str, null, null);
                try {
                    String[] columnNames = cursorRawQueryWithFactory.getColumnNames();
                    int length = columnNames != null ? columnNames.length : 0;
                    com.tencent.mm.sdk.platformtools.m2.j(repairerDBSelectDemoUI.e, "Executing SQL from shell: " + str, null);
                    if (length > 0) {
                        StringBuilder sb7 = new StringBuilder(" > ");
                        kotlin.jvm.internal.o.d(columnNames);
                        sb7.append(TextUtils.join(APLogFileUtil.SEPARATOR_LOG, columnNames));
                        sb6.append(sb7.toString());
                        sb6.append("\n\n");
                    }
                    StringBuilder sb8 = new StringBuilder(1024);
                    while (cursorRawQueryWithFactory.moveToNext()) {
                        sb8.setLength(0);
                        sb8.append(" > ");
                        for (int i16 = 0; i16 < length; i16++) {
                            int type = cursorRawQueryWithFactory.getType(i16);
                            if (type == 0) {
                                sb8.append("(null)");
                            } else if (type != 4) {
                                sb8.append(cursorRawQueryWithFactory.getString(i16));
                            } else {
                                sb8.append("(blob)");
                            }
                            sb8.append(APLogFileUtil.SEPARATOR_LOG);
                        }
                        sb6.append((CharSequence) sb8);
                        sb6.append("\n");
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - g0Var.f292780d;
                    g0Var.f292780d = jCurrentTimeMillis;
                    com.tencent.mm.sdk.platformtools.m2.j(repairerDBSelectDemoUI.e, "Finish executing SQL in %d ms: %s", Long.valueOf(jCurrentTimeMillis), str);
                    if (cursorRawQueryWithFactory != null) {
                        cursorRawQueryWithFactory.close();
                    }
                } catch (RuntimeException e16) {
                    e = e16;
                    cursor = cursorRawQueryWithFactory;
                    com.tencent.mm.sdk.platformtools.m2.e(repairerDBSelectDemoUI.e, "Failed to execute SQL '%s': %s", str, e.getMessage());
                    if (cursor != null) {
                        cursor.close();
                    }
                    ah0.v.V(new n0(repairerDBSelectDemoUI, g0Var, sb6));
                } catch (Throwable th6) {
                    th = th6;
                    cursor = cursorRawQueryWithFactory;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (RuntimeException e17) {
            e = e17;
        }
        ah0.v.V(new n0(repairerDBSelectDemoUI, g0Var, sb6));
    }
}
