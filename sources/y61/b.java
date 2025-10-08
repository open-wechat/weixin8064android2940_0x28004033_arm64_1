package y61;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes15.dex */
public class b implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final Context f430164d;

    /* renamed from: e, reason: collision with root package name */
    public final c0 f430165e;

    /* renamed from: f, reason: collision with root package name */
    public final int f430166f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f430167g;

    /* renamed from: h, reason: collision with root package name */
    public final JSONObject f430168h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f430169i;

    public b(c cVar, Context context, c0 c0Var, int i16, boolean z16, JSONObject jSONObject) {
        this.f430169i = cVar;
        this.f430164d = context;
        this.f430165e = c0Var;
        this.f430166f = i16;
        this.f430167g = z16;
        this.f430168h = jSONObject;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IInterface aVar;
        IInterface iInterface = null;
        if (this.f430167g) {
            int i16 = ab.b.f2127d;
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.nfc.sdk.service.IHwTransitOpenService");
                aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ab.c)) ? new ab.a(iBinder) : (ab.c) iInterfaceQueryLocalInterface;
                iInterface = aVar;
            }
        } else if (!TextUtils.isEmpty(c.f430170h)) {
            int i17 = pt4.b.f330720d;
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.tencent.mm.sdk.trafficcard.ITencentSmartcardOpenService");
                aVar = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof pt4.c)) ? new pt4.a(iBinder) : (pt4.c) iInterfaceQueryLocalInterface2;
                iInterface = aVar;
            }
        }
        if (iInterface == null) {
            return;
        }
        ((t0) t0.f344539d).g(new a(this, iInterface));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
