package ka;

import java.io.Serializable;

/* loaded from: classes14.dex */
public final class a extends c implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final a f287897d = new a();

    @Override // ka.c
    public boolean a(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    @Override // ka.c
    public int b(Object obj) {
        return obj.hashCode();
    }
}
