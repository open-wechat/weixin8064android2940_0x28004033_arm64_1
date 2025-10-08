package nk0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import rd5.t0;

@cv4.b
/* loaded from: classes8.dex */
public final class z extends bv4.w implements ok0.r {

    /* renamed from: d, reason: collision with root package name */
    public r4 f312511d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f312512e = new HashMap();

    public x aa(x frameSet) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        HashMap map = this.f312512e;
        String str = frameSet.f312495b;
        if (!map.containsKey(str)) {
            map.put(str, new WeakReference(frameSet));
        }
        WeakReference weakReference = (WeakReference) map.get(str);
        x xVar = weakReference != null ? (x) weakReference.get() : null;
        return xVar == null ? frameSet : xVar;
    }

    public x da(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        WeakReference weakReference = (WeakReference) this.f312512e.get(id6);
        if (weakReference != null) {
            return (x) weakReference.get();
        }
        return null;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        ((t0) t0.f344539d).p(new y(this));
    }
}
