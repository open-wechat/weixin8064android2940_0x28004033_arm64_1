package xu4;

import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.CursorWrapper;
import com.tencent.wcdb.support.CancellationSignal;
import ht4.h0;

/* loaded from: classes10.dex */
public class n extends CursorWrapper implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final CancellationSignal f427833d;

    public n(Cursor cursor, CancellationSignal cancellationSignal) {
        super(cursor);
        this.f427833d = cancellationSignal;
    }

    @Override // ht4.h0
    public boolean a() {
        return this.f427833d.isCanceled();
    }

    @Override // ht4.h0
    public void cancel() {
        this.f427833d.cancel();
    }
}
