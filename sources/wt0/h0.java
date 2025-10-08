package wt0;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes8.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f417027a;

    /* renamed from: b, reason: collision with root package name */
    public final String f417028b;

    public h0(String str, c cVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f417027a = str;
        this.f417028b = b.j(str);
    }

    public static InputStream a(h0 h0Var, Map map) throws FileNotFoundException {
        StringBuilder sb6 = new StringBuilder("openRead, imageURL: ");
        String str = h0Var.f417027a;
        sb6.append(str);
        m2.j("Luggage.AppBrandSimpleImageLoader", sb6.toString(), null);
        if (h0Var.b()) {
            try {
                return w6.F(str);
            } catch (FileNotFoundException e16) {
                m2.n("Luggage.AppBrandSimpleImageLoader", e16, "load from local file %s", str);
                throw e16;
            }
        }
        boolean zDeliveryInstalled = ((vb) bv4.n0.c(vb.class)).deliveryInstalled();
        if (!zDeliveryInstalled) {
            ((vb) bv4.n0.c(vb.class)).deliveryInstall(new f0(h0Var));
        }
        HttpURLConnection httpURLConnection = zDeliveryInstalled ? (HttpURLConnection) yb.b.f433495a.f433496a.openConnection(new URL(str)) : (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setInstanceFollowRedirects(true);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                m2.j("Luggage.AppBrandSimpleImageLoader", "setHeaders, header: %s: %s", entry.getKey(), entry.getValue());
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        g0 g0Var = new g0(httpURLConnection.getInputStream(), new zc1.e0(httpURLConnection));
        m2.j("Luggage.AppBrandSimpleImageLoader", "openRead, imageURL: %s, connected", str);
        return g0Var;
    }

    public boolean b() {
        String str = this.f417027a;
        return str.startsWith("file://") || str.startsWith("wcf://");
    }

    public String toString() {
        return this.f417027a;
    }
}
