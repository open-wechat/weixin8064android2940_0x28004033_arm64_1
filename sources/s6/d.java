package s6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes6.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f352123a;

    public d(Context context) {
        o.g(context, "context");
        this.f352123a = context;
    }

    @Override // s6.b
    public boolean a(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        if (!o.b(data.getScheme(), "android.resource")) {
            return false;
        }
        String authority = data.getAuthority();
        if (authority == null || n0.K(authority)) {
            return false;
        }
        List<String> pathSegments = data.getPathSegments();
        o.f(pathSegments, "data.pathSegments");
        return pathSegments.size() == 2;
    }

    @Override // s6.b
    public Object d(Object obj) throws PackageManager.NameNotFoundException {
        Uri data = (Uri) obj;
        o.g(data, "data");
        String authority = data.getAuthority();
        if (authority == null) {
            authority = "";
        }
        Resources resourcesForApplication = this.f352123a.getPackageManager().getResourcesForApplication(authority);
        o.f(resourcesForApplication, "context.packageManager.g\u2026rApplication(packageName)");
        List<String> pathSegments = data.getPathSegments();
        o.f(pathSegments, "pathSegments");
        int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        if (!(identifier != 0)) {
            throw new IllegalStateException(o.m("Invalid android.resource URI: ", data).toString());
        }
        Uri uri = Uri.parse("android.resource://" + authority + '/' + identifier);
        o.f(uri, "parse(this)");
        return uri;
    }
}
