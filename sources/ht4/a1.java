package ht4;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.f0;
import java.lang.reflect.Constructor;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0004B\u0007\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lht4/a1;", "Lht4/f0;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/c1;", "", "Lkt4/a;", "Lkt4/c;", "<init>", "()V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class a1<T extends f0> extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f264815d = oh5.h.a(new z0(this));

    /* renamed from: e, reason: collision with root package name */
    public Class f264816e;

    /* renamed from: f, reason: collision with root package name */
    public f0 f264817f;

    public kt4.e A3() {
        Constructor declaredConstructor;
        if (this.f264817f == null) {
            if (this.f264816e == null) {
                m2.j(B3(), "getAttachClazz start: java", null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ki5.d clazz = kotlin.jvm.internal.i0.a(getClass());
                kotlin.jvm.internal.o.g(clazz, "clazz");
                Class clsB = zs4.b.b(ci5.a.b(clazz), 0);
                if (!(clsB instanceof Class)) {
                    clsB = null;
                }
                this.f264816e = clsB;
                m2.j(B3(), "getAttachClazz cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            }
            Class cls = this.f264816e;
            this.f264817f = (cls == null || (declaredConstructor = cls.getDeclaredConstructor(new Class[0])) == null) ? null : (f0) declaredConstructor.newInstance(new Object[0]);
        }
        f0 f0Var = this.f264817f;
        kt4.e observerOwner = f0Var != null ? f0Var.getObserverOwner() : null;
        if (!(observerOwner instanceof kt4.e)) {
            observerOwner = null;
        }
        if (observerOwner != null) {
            return observerOwner;
        }
        m2.j(B3(), "create new storage observer owner", null);
        return new kt4.e();
    }

    public String B3() {
        return "MicroMsg.Mvvm.ObservableStorage";
    }

    public final kt4.e C3() {
        return (kt4.e) ((oh5.n) this.f264815d).getValue();
    }

    public void D3(androidx.lifecycle.y lifecycleOwner, kt4.a observer) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(observer, "observer");
        C3().observe(lifecycleOwner, observer);
    }
}
