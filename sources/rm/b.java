package rm;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import wq4.xg5;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f346917e = {l0.getCreateSQLs(a.f346916p, "GroupBindApp")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f346918f = {"CREATE INDEX IF NOT EXISTS GroupBindAppUserNameIndex ON GroupBindApp ( chatRoomName )"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f346919d;

    public b(i0 i0Var) {
        super(i0Var, a.f346916p, "GroupBindApp", f346918f);
        this.f346919d = i0Var;
    }

    public xg5 x0(String str) {
        Cursor cursorL = this.f346919d.l("GroupBindApp", null, "chatRoomName =?", new String[]{str}, null, null, null);
        try {
            if (cursorL == null) {
                return null;
            }
            try {
                if (cursorL.moveToNext()) {
                    a aVar = new a();
                    aVar.convertFrom(cursorL);
                    byte[] bArr = aVar.field_BindAppData;
                    if (bArr != null && bArr.length <= 0) {
                        m2.j("MicroMsg.GroupBindAppStorage", "BindAppData is null", null);
                        return null;
                    }
                    xg5 xg5Var = new xg5();
                    xg5Var.parseFrom(aVar.field_BindAppData);
                    return xg5Var;
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.GroupBindAppStorage", e16.getMessage(), null);
            }
            return null;
        } finally {
            cursorL.close();
        }
    }
}
