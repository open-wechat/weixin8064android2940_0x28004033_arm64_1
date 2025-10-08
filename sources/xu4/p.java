package xu4;

import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.support.CancellationSignal;
import ht4.h0;

/* loaded from: classes10.dex */
public class p extends q implements h0 {

    /* renamed from: f, reason: collision with root package name */
    public final CancellationSignal f427838f;

    public p(Cursor cursor, String str, CancellationSignal cancellationSignal) {
        super(cursor, str);
        this.f427838f = cancellationSignal;
    }

    @Override // ht4.h0
    public boolean a() {
        return this.f427838f.isCanceled();
    }

    @Override // ht4.h0
    public void cancel() {
        this.f427838f.cancel();
    }
}
