package vl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import java.util.List;

/* loaded from: classes10.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f384272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f384273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f384274f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f384275g;

    public t(List list, List list2, CancellationSignal cancellationSignal, List list3) {
        this.f384272d = list;
        this.f384273e = list2;
        this.f384274f = cancellationSignal;
        this.f384275g = list3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f384272d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (!((Boolean) this.f384273e.get(i16)).booleanValue()) {
                try {
                    CancellationSignal cancellationSignal = this.f384274f;
                    if (cancellationSignal != null) {
                        cancellationSignal.throwIfCanceled();
                    }
                    String strD0 = xl1.h.D0((String) list.get(i16));
                    if (strD0 != null) {
                        x.f384279a.l().f424677d.r().execSQL("UPDATE WxFileIndex3 SET hash = ? WHERE rowid = ?", new Object[]{a0.b(strD0), Long.valueOf(((Number) this.f384275g.get(i16)).longValue())}, null);
                    }
                } catch (OperationCanceledException unused) {
                    return;
                } catch (Exception e16) {
                    m2.e("MicroMsg.CalcWxNewService", "Cannot update hash for " + ((String) list.get(i16)) + ", e = " + e16, null);
                }
            }
        }
    }
}
