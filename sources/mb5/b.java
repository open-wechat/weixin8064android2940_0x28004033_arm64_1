package mb5;

import java.nio.channels.SelectionKey;
import l.m;

/* loaded from: classes11.dex */
public abstract class b implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f303809a;

    public b(c cVar) {
        this.f303809a = cVar;
    }

    public boolean a() {
        c cVar = this.f303809a;
        SelectionKey selectionKey = cVar.f303813d;
        if (selectionKey == null) {
            return 3 == cVar.f303810a;
        }
        if (selectionKey.isValid()) {
            return 3 == cVar.f303810a && cVar.f303813d.isReadable();
        }
        cVar.b();
        return false;
    }

    public boolean b() {
        c cVar = this.f303809a;
        SelectionKey selectionKey = cVar.f303813d;
        if (selectionKey == null) {
            return 2 == cVar.f303810a;
        }
        if (selectionKey.isValid()) {
            return 2 == cVar.f303810a && cVar.f303813d.isWritable();
        }
        cVar.b();
        return false;
    }
}
