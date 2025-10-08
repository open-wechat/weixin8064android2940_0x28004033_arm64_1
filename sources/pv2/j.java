package pv2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import zc.u0;

/* loaded from: classes6.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f331127a;

    /* renamed from: b, reason: collision with root package name */
    public static String f331128b;

    /* renamed from: c, reason: collision with root package name */
    public static String f331129c;

    /* renamed from: d, reason: collision with root package name */
    public static int f331130d;

    /* renamed from: e, reason: collision with root package name */
    public static WeakReference f331131e;

    public static final void a(String appId, String actId, boolean z16, zc.k page, int i16) {
        o.g(appId, "appId");
        o.g(actId, "actId");
        o.g(page, "page");
        f331128b = appId;
        f331129c = actId;
        f331130d = i16;
        f331127a = z16;
        Context context = page.f443406d;
        if (context instanceof MMActivity) {
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).getSwipeBackLayout().setEnableGesture(!z16);
        }
        f331131e = new WeakReference(page);
    }

    public static final boolean b(zc.k kVar) throws JSONException {
        if (kVar instanceof u0) {
            mj4.b bVar = new mj4.b();
            bVar.f305628b = "userAction";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "back");
            bVar.f305627a = jSONObject;
            ((u0) kVar).f443451i.c(bVar);
        }
        if (f331130d == 0) {
            return f331127a;
        }
        if (!f331127a || x8.K0(f331128b) || x8.K0(f331129c)) {
            return false;
        }
        WeakReference weakReference = f331131e;
        return o.b(kVar, weakReference != null ? (zc.k) weakReference.get() : null);
    }
}
