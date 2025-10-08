package c.t.m.sapp.c;

import android.content.Context;
import java.io.File;

/* loaded from: classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public File f18894a;

    /* renamed from: b, reason: collision with root package name */
    public Context f18895b;

    public j(Context context) {
        if (context == null) {
            return;
        }
        this.f18895b = context.getApplicationContext();
        try {
            this.f18894a = new File(context.getExternalFilesDir("data").getAbsolutePath() + "/d_l");
        } catch (Throwable unused) {
            this.f18894a = null;
        }
    }
}
