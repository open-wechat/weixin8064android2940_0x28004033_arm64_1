package ws4;

import android.os.Message;
import com.tencent.mm.sdk.event.pending.UIPendingEventNotifier;
import com.tencent.mm.sdk.platformtools.n3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i implements n3 {

    /* renamed from: d */
    public final /* synthetic */ UIPendingEventNotifier f416947d;

    public i(UIPendingEventNotifier uIPendingEventNotifier) {
        this.f416947d = uIPendingEventNotifier;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        ArrayList arrayList;
        o.g(msg, "msg");
        if (msg.what == 0) {
            UIPendingEventNotifier uIPendingEventNotifier = this.f416947d;
            synchronized (uIPendingEventNotifier.f181908g) {
                HashMap map = uIPendingEventNotifier.f181909h;
                arrayList = new ArrayList(map.size());
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((a) ((Map.Entry) it.next()).getValue());
                }
                uIPendingEventNotifier.f181909h.clear();
            }
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                uIPendingEventNotifier.f181906e.handleEvent(arrayList);
            }
            this.f416947d.f181910i.set(false);
        }
        return true;
    }
}
