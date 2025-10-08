package na;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f309481a;

    /* renamed from: b, reason: collision with root package name */
    public final String f309482b;

    /* renamed from: c, reason: collision with root package name */
    public final String f309483c;

    /* renamed from: d, reason: collision with root package name */
    public final String f309484d;

    /* renamed from: e, reason: collision with root package name */
    public final String f309485e;

    /* renamed from: f, reason: collision with root package name */
    public final String f309486f;

    /* renamed from: g, reason: collision with root package name */
    public final String f309487g;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f309482b = str;
        this.f309481a = str2;
        this.f309483c = str3;
        this.f309484d = str4;
        this.f309485e = str5;
        this.f309486f = str6;
        this.f309487g = str7;
    }

    public static c a(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new c(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equal(this.f309482b, cVar.f309482b) && Objects.equal(this.f309481a, cVar.f309481a) && Objects.equal(this.f309483c, cVar.f309483c) && Objects.equal(this.f309484d, cVar.f309484d) && Objects.equal(this.f309485e, cVar.f309485e) && Objects.equal(this.f309486f, cVar.f309486f) && Objects.equal(this.f309487g, cVar.f309487g);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f309482b, this.f309481a, this.f309483c, this.f309484d, this.f309485e, this.f309486f, this.f309487g);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f309482b).add("apiKey", this.f309481a).add("databaseUrl", this.f309483c).add("gcmSenderId", this.f309485e).add("storageBucket", this.f309486f).add("projectId", this.f309487g).toString();
    }
}
