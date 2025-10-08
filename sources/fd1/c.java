package fd1;

import android.os.Handler;
import dd1.b0;
import dd1.v;
import dd1.z;
import kotlin.jvm.internal.o;
import m71.r;

/* loaded from: classes8.dex */
public final class c implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f227865a;

    public c(Handler handler) {
        this.f227865a = handler;
    }

    @Override // dd1.v
    public final r a(b0 dataSource) {
        o.g(dataSource, "dataSource");
        b bVar = new b(this.f227865a, dataSource);
        if (dataSource instanceof z) {
            return (r) bVar.invoke();
        }
        return null;
    }
}
