package xu4;

import android.os.Build;
import android.util.Pair;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.orm.TableBinding;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class v implements Database.CorruptionNotification {

    /* renamed from: a */
    public final List f427846a;

    public v(List list) {
        this.f427846a = list == null ? Collections.emptyList() : new ArrayList(list);
    }

    @Override // com.tencent.wcdb.core.Database.CorruptionNotification
    public void onCorrupted(Database database) {
        ql3.f fVar = ql3.f.INSTANCE;
        z7 z7VarA = z7.a(database.getPath());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        fVar.c(22323, strSubstring, 0, "wcdb2", 0, 0, Build.FINGERPRINT);
        database.removeFiles();
        for (Pair pair : this.f427846a) {
            database.createTable((String) pair.first, (TableBinding) pair.second);
        }
    }
}
