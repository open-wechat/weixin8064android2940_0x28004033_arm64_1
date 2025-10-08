package k4;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* loaded from: classes12.dex */
public class a extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ c f286088a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(new Handler());
        this.f286088a = cVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        Cursor cursor;
        c cVar = this.f286088a;
        if (!cVar.f286091e || (cursor = cVar.f286092f) == null || cursor.isClosed()) {
            return;
        }
        cVar.f286090d = cVar.f286092f.requery();
    }
}
