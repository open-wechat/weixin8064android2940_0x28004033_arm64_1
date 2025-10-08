package on0;

import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public Object f321085a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f321086b;

    public k(Object obj) {
        this.f321086b = null;
        this.f321085a = obj;
        this.f321086b = new WeakReference(obj);
        x3.i(new j(this), 2000L);
    }
}
