package jw1;

import android.content.ContentResolver;
import android.provider.Settings;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e implements ie0.c {

    /* renamed from: a, reason: collision with root package name */
    public String f284413a;

    @Override // ie0.c
    public Object a(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        if (!o.b(str4, "getString")) {
            return null;
        }
        o.d(objArr);
        Object obj2 = objArr[1];
        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        if (o.b((String) obj2, "android_id")) {
            if (this.f284413a == null) {
                this.f284413a = Settings.Secure.getString(a3.f181960a.getContentResolver(), "android_id");
            }
            return this.f284413a;
        }
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        Object obj3 = objArr[1];
        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
        return Settings.Secure.getString(contentResolver, (String) obj3);
    }
}
