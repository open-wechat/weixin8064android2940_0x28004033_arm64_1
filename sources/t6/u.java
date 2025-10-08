package t6;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;

/* loaded from: classes12.dex */
public final class u extends t0.g {

    /* renamed from: a */
    public final /* synthetic */ v f361733a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, int i16) {
        super(i16);
        this.f361733a = vVar;
    }

    @Override // t0.g
    public void entryRemoved(boolean z16, Object obj, Object obj2, Object obj3) {
        MemoryCache$Key key = (MemoryCache$Key) obj;
        t oldValue = (t) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(oldValue, "oldValue");
        v vVar = this.f361733a;
        l6.c cVar = vVar.f361735c;
        Bitmap bitmap = oldValue.f361730a;
        if (cVar.b(bitmap)) {
            return;
        }
        vVar.f361734b.c(key, bitmap, oldValue.f361731b, oldValue.f361732c);
    }

    @Override // t0.g
    public int sizeOf(Object obj, Object obj2) {
        MemoryCache$Key key = (MemoryCache$Key) obj;
        t value = (t) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        return value.f361732c;
    }
}
