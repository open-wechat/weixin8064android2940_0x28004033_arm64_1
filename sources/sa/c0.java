package sa;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes11.dex */
public final class c0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final na.b f354125a;

    /* renamed from: b, reason: collision with root package name */
    public final FirebaseInstanceId f354126b;

    /* renamed from: c, reason: collision with root package name */
    public final f f354127c;

    /* renamed from: d, reason: collision with root package name */
    public final m f354128d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f354129e;

    public c0(na.b bVar, FirebaseInstanceId firebaseInstanceId, f fVar) {
        this.f354125a = bVar;
        this.f354126b = firebaseInstanceId;
        this.f354127c = fVar;
        bVar.d();
        this.f354128d = new m(bVar.f309474a, fVar);
        this.f354129e = new ScheduledThreadPoolExecutor(1);
    }

    public final String a(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            this.f354126b.n();
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        new StringBuilder(String.valueOf(bundle).length() + 21);
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public final Bundle b(String str, String str2, Bundle bundle) {
        int i16;
        String str3;
        PackageInfo packageInfoC;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("appid", FirebaseInstanceId.j());
        na.b bVar = this.f354125a;
        bVar.d();
        bundle.putString("gmp_app_id", bVar.f309476c.f309482b);
        f fVar = this.f354127c;
        synchronized (fVar) {
            if (fVar.f354138d == 0 && (packageInfoC = fVar.c("com.google.android.gms")) != null) {
                fVar.f354138d = packageInfoC.versionCode;
            }
            i16 = fVar.f354138d;
        }
        bundle.putString("gmsv", Integer.toString(i16));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f354127c.e());
        f fVar2 = this.f354127c;
        synchronized (fVar2) {
            if (fVar2.f354137c == null) {
                fVar2.b();
            }
            str3 = fVar2.f354137c;
        }
        bundle.putString("app_ver_name", str3);
        bundle.putString("cliv", "fiid-12451000");
        return bundle;
    }
}
