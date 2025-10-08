package nn0;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import rj.h;
import rj.i;

/* loaded from: classes10.dex */
public class a implements on0.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f312812a;

    /* renamed from: b, reason: collision with root package name */
    public final String f312813b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f312814c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f312815d;

    /* renamed from: e, reason: collision with root package name */
    public final int f312816e;

    /* renamed from: f, reason: collision with root package name */
    public final long f312817f;

    public a(String str, String str2, Object obj, int i16, h hVar, i iVar) {
        this.f312816e = 0;
        this.f312817f = 0L;
        this.f312812a = str;
        this.f312813b = str2;
        this.f312814c = obj;
        this.f312816e = i16;
        this.f312815d = new WeakReference(hVar);
        new WeakReference(iVar);
        this.f312817f = System.currentTimeMillis();
        on0.a aVar = on0.a.f321069c;
    }

    public boolean equals(Object obj) {
        Object obj2;
        return (obj == null || !(obj instanceof a) || (obj2 = ((a) obj).f312814c) == null) ? super.equals(obj) : obj2.equals(this.f312814c);
    }

    public int hashCode() {
        Object obj = this.f312814c;
        return obj != null ? obj.hashCode() : super.hashCode();
    }

    public String toString() {
        return String.format("StructBitmap %s key:%s size %s realObj %s cacheTime %s now %s", Integer.valueOf(hashCode()), this.f312812a, x8.e0(this.f312816e), this.f312814c, Long.valueOf(this.f312817f), Long.valueOf(System.currentTimeMillis()));
    }
}
