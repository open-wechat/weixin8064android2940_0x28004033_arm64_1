package tc5;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class d implements sc5.a {

    /* renamed from: a, reason: collision with root package name */
    public final g f363609a = new g();

    /* renamed from: b, reason: collision with root package name */
    public sc5.f f363610b;

    @Override // sc5.a
    public synchronized sc5.f a(Context context) {
        sc5.f fVar = this.f363610b;
        if (fVar == null || fVar.f354797b != 0) {
            this.f363610b = b(context);
        }
        return this.f363610b;
    }

    public final sc5.f b(Context context) {
        String string;
        sc5.f fVarA = this.f363609a.a(context);
        if (fVarA.f354797b == 0) {
            String str = fVarA.f354796a;
            if (!TextUtils.isEmpty(str) && !"00000000-0000-0000-0000-000000000000".equals(str)) {
                return fVarA;
            }
        }
        try {
            string = Settings.Global.getString(context.getContentResolver(), "oaid");
        } catch (Throwable unused) {
            string = null;
        }
        if (!TextUtils.isEmpty(string) && !"00000000-0000-0000-0000-000000000000".equals(string)) {
            return new sc5.f(string, 0);
        }
        f fVar = new f(context);
        boolean zAwait = true;
        try {
            Intent intent = new Intent();
            intent.setAction("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            context.bindService(intent, fVar, 1);
            zAwait = fVar.f363615g.await(2000L, TimeUnit.MILLISECONDS);
            string = fVar.f363612d;
        } catch (Throwable unused2) {
        }
        fVar.a();
        if (TextUtils.isEmpty(string) || "00000000-0000-0000-0000-000000000000".equals(string)) {
            return sc5.f.a(zAwait ? -10 : -105);
        }
        return new sc5.f(string, 0);
    }
}
