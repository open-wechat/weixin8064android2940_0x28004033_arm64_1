package u5;

import android.database.SQLException;

/* loaded from: classes11.dex */
public class l extends f5.a {
    @Override // f5.a
    public void a(i5.b bVar) throws SQLException {
        ((j5.c) bVar).c("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
    }
}
