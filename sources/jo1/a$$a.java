package jo1;

import android.content.ContentValues;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import gl.d4;
import rg0.j1;
import vl1.x;

/* loaded from: classes10.dex */
public final /* synthetic */ class a$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        xl1.i iVarL = x.f384279a.l();
        String strK = j1.b().k();
        iVarL.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("msgId", (Integer) 0);
        contentValues.put(d4.COL_USERNAME, strK);
        contentValues.put("msgType", (Integer) 3);
        contentValues.put("msgSubType", (Integer) Integer.MIN_VALUE);
        contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, "wcf://notExist/notExist_" + System.currentTimeMillis() + ".bin");
        contentValues.put("size", (Long) 1000000000L);
        contentValues.put("msgtime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("diskSpace", (Long) 1000000000L);
        iVarL.f424677d.r().insert("WxFileIndex3", "msgId", contentValues);
    }
}
