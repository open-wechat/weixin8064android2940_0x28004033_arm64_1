package dv2;

import com.tencent.wcdb.database.SQLiteStatement;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c extends su2.a {
    @Override // su2.d
    public String a() {
        return "INSERT OR REPLACE INTO `ApkChannelPatchInfo` (`pkgName`,`isServerPatch`,`patchPath`,`newChannelApkPath`,`taskStatus`) VALUES (?,?,?,?,?)";
    }

    @Override // su2.a
    public void b(SQLiteStatement stmt, Object obj) {
        b entity = (b) obj;
        o.g(stmt, "stmt");
        o.g(entity, "entity");
        stmt.bindAllArgs(new Object[]{entity.field_pkgName, Boolean.valueOf(entity.field_isServerPatch), entity.field_patchPath, entity.field_newChannelApkPath, Integer.valueOf(entity.field_taskStatus)});
    }
}
