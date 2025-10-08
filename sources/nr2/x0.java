package nr2;

import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class x0 implements EventChannel.EventSink {

    /* renamed from: a, reason: collision with root package name */
    public EventChannel.EventSink f313527a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f313528b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f313529c = false;

    public final void a() {
        if (this.f313527a == null) {
            return;
        }
        ArrayList arrayList = this.f313528b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof v0) {
                this.f313527a.endOfStream();
            } else if (next instanceof w0) {
                w0 w0Var = (w0) next;
                this.f313527a.error(w0Var.f313523a, w0Var.f313524b, w0Var.f313525c);
            } else {
                this.f313527a.success(next);
            }
        }
        arrayList.clear();
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void endOfStream() {
        v0 v0Var = new v0(null);
        if (!this.f313529c) {
            this.f313528b.add(v0Var);
        }
        a();
        this.f313529c = true;
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void error(String str, String str2, Object obj) {
        w0 w0Var = new w0(str, str2, obj);
        if (!this.f313529c) {
            this.f313528b.add(w0Var);
        }
        a();
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void success(Object obj) {
        if (!this.f313529c) {
            this.f313528b.add(obj);
        }
        a();
    }
}
