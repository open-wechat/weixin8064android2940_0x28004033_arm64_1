package ws4;

import android.os.Message;
import com.tencent.mm.sdk.event.pending.StoragePendingEventNotifier;
import com.tencent.mm.sdk.platformtools.n3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoragePendingEventNotifier f416944d;

    public f(StoragePendingEventNotifier storagePendingEventNotifier) {
        this.f416944d = storagePendingEventNotifier;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        o.g(msg, "msg");
        int i16 = msg.what;
        StoragePendingEventNotifier storagePendingEventNotifier = this.f416944d;
        if (i16 == 0) {
            kt4.c cVar = storagePendingEventNotifier.f181903g;
            HashMap map = cVar.f294029e;
            if (map != null) {
                if (!(!map.isEmpty())) {
                    map = null;
                }
                if (map != null) {
                    ArrayList arrayList = new ArrayList(map.size());
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add((kt4.c) ((Map.Entry) it.next()).getValue());
                    }
                    cVar.f294029e = new HashMap();
                    if (!arrayList.isEmpty()) {
                        storagePendingEventNotifier.f181902f.handleEvent(arrayList);
                    }
                }
            }
        } else if (i16 == 1) {
            boolean z16 = msg.arg1 == 1;
            Object obj = msg.obj;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.sdk.storage.observer.StorageObserverEvent<T of com.tencent.mm.sdk.event.pending.StoragePendingEventNotifier>");
            kt4.c cVar2 = storagePendingEventNotifier.f181903g;
            cVar2.f294029e = ((kt4.c) cVar2.mergeEvent((kt4.c) obj)).f294029e;
            if (!z16) {
                storagePendingEventNotifier.a().sendEmptyMessage(0);
            } else if (!storagePendingEventNotifier.a().hasMessages(0)) {
                storagePendingEventNotifier.a().sendEmptyMessageDelayed(0, storagePendingEventNotifier.f181900d);
            }
        }
        return true;
    }
}
