package b65;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f12834a;

    public a(Intent intent) {
        this.f12834a = null;
        this.f12834a = intent.getExtras();
    }

    public int a(String str, int i16) {
        Bundle bundle = this.f12834a;
        return bundle == null ? i16 : bundle.getInt(str, i16);
    }

    public String b(String str) {
        Bundle bundle = this.f12834a;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str);
    }
}
