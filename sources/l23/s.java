package l23;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class s extends e {

    /* renamed from: e */
    public static int f295351e;

    /* renamed from: d */
    public final r f295352d = new r();

    public final int C(Object view) {
        int i16;
        kotlin.jvm.internal.o.g(view, "view");
        synchronized (this) {
            i16 = f295351e - 1;
            f295351e = i16;
        }
        m2.j("MBDynamicBizContext", "addCustomView,viewId:" + i16, null);
        this.f295352d.a(i16, view);
        return i16;
    }

    public void D(JSONObject data, di5.l callback) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.invoke(null);
    }

    public abstract j23.i E(String str);
}
