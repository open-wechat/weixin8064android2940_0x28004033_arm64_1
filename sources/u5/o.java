package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class o extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        ((j5.c) bVar).c("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
    }
}
