package ak0;

import com.google.protobuf.l6;
import com.tencent.mm.sdk.platformtools.m2;
import j23.h;
import j23.i;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import lk0.a0;
import oh5.k;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4079a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f4080b;

    public d(Object message, WeakReference weakReference) {
        o.g(message, "message");
        this.f4079a = message;
        this.f4080b = weakReference;
    }

    @Override // j23.i
    public void a(Object obj, j23.g callback) {
        d view = (d) obj;
        o.g(view, "view");
        o.g(callback, "callback");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // j23.i
    public Object b(JSONObject data) {
        o.g(data, "data");
        String strOptString = data.optString("apiName");
        o.f(strOptString, "optString(...)");
        return new a(strOptString);
    }

    @Override // j23.i
    public h c(Object obj) {
        d view = (d) obj;
        o.g(view, "view");
        return new c();
    }

    @Override // j23.i
    public void d(Object obj, Object obj2, j23.g callback) {
        d view = (d) obj;
        a viewAttribute = (a) obj2;
        o.g(view, "view");
        o.g(viewAttribute, "viewAttribute");
        o.g(callback, "callback");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // j23.i
    public void e(Object obj, Object obj2, j23.g callback) {
        boolean z16;
        d view = (d) obj;
        a viewAttribute = (a) obj2;
        o.g(view, "view");
        o.g(viewAttribute, "viewAttribute");
        o.g(callback, "callback");
        WeakReference weakReference = this.f4080b;
        if (weakReference == null || ((a0) weakReference.get()) == null) {
            m2.e("MBFlutterFakeCoverView", "checkFlutterChannel error\uff0c flutter plugin null", null);
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            return;
        }
        Object obj3 = view.f4079a;
        if (!(obj3 instanceof l6)) {
            m2.e("MBFlutterFakeCoverView", "view message is not GeneratedMessageV3", null);
            return;
        }
        WeakReference weakReference2 = this.f4080b;
        o.d(weakReference2);
        a0 a0Var = (a0) weakReference2.get();
        if (a0Var != null) {
            o.e(obj3, "null cannot be cast to non-null type com.google.protobuf.GeneratedMessageV3");
            a0Var.g(viewAttribute.f4076a, ((l6) obj3).toByteArray(), new b(callback, this));
        }
    }
}
