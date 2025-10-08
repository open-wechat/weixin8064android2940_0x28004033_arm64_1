package q11;

import android.database.Cursor;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.x8;
import gl.e9;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e */
    public static final String[] f332179e = {l0.getCreateSQLs(a.f332178z, "PredownloadBlockCgiRequest")};

    /* renamed from: d */
    public final i0 f332180d;

    public b(i0 i0Var) {
        super(i0Var, a.f332178z, "PredownloadBlockCgiRequest", e9.f249197o);
        this.f332180d = i0Var;
    }

    public final Pair x0(String str, String str2, int i16, int i17) {
        long jI1 = x8.i1();
        Cursor cursorJ = this.f332180d.j("select reportId from PredownloadBlockCgiRequest where " + str + "=? and startTime<" + jI1 + " and " + jI1 + "<endTime and cgiList like '%;" + i16 + ";%' and sceneList like '%;" + i17 + ";%'", new String[]{str2});
        if (cursorJ == null || cursorJ.isClosed()) {
            return Pair.create(Boolean.FALSE, -1);
        }
        boolean zMoveToFirst = cursorJ.moveToFirst();
        int i18 = zMoveToFirst ? cursorJ.getInt(0) : -1;
        cursorJ.close();
        return Pair.create(Boolean.valueOf(zMoveToFirst), Integer.valueOf(i18));
    }
}
