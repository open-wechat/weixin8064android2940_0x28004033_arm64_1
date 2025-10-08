package ua;

import android.content.SharedPreferences;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static a f371620b;

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseInstanceId f371621a;

    static {
        Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    }

    public a(FirebaseInstanceId firebaseInstanceId) {
        this.f371621a = firebaseInstanceId;
    }

    public void a(boolean z16) {
        FirebaseInstanceId firebaseInstanceId = this.f371621a;
        synchronized (firebaseInstanceId) {
            na.b bVar = firebaseInstanceId.f26284a;
            bVar.d();
            SharedPreferences.Editor editorEdit = bVar.f309474a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
            editorEdit.putBoolean("auto_init", z16);
            editorEdit.apply();
            if (!firebaseInstanceId.f26289f && z16) {
                firebaseInstanceId.i();
            }
            firebaseInstanceId.f26289f = z16;
        }
    }
}
