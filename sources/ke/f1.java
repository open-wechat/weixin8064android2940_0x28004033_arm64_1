package ke;

import android.util.SparseArray;
import com.tencent.skyline.SkylineRuntime;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class f1 {

    /* renamed from: e, reason: collision with root package name */
    public static final SparseArray f288598e = new SparseArray();

    /* renamed from: a, reason: collision with root package name */
    public final SkylineRuntime f288599a;

    /* renamed from: b, reason: collision with root package name */
    public final e1 f288600b = new e1(this);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f288601c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f288602d = new CopyOnWriteArraySet();

    public f1(SkylineRuntime skylineRuntime, kotlin.jvm.internal.i iVar) {
        this.f288599a = skylineRuntime;
    }

    public static final f1 a(SkylineRuntime skylineRuntime) {
        f1 f1Var = null;
        if (skylineRuntime != null && 0 != skylineRuntime.getRuntimePtr()) {
            int iHashCode = skylineRuntime.hashCode();
            SparseArray sparseArray = f288598e;
            synchronized (sparseArray) {
                f1 f1Var2 = (f1) sparseArray.get(iHashCode);
                if (f1Var2 == null) {
                    f1Var2 = new f1(skylineRuntime, null);
                    sparseArray.put(iHashCode, f1Var2);
                }
                f1Var = f1Var2;
            }
        }
        return f1Var;
    }
}
