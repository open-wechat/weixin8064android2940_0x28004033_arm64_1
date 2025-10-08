package c7;

import android.content.Context;
import android.os.Build;
import h7.d;
import h7.e;
import h7.f;
import h7.h;
import h7.j;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public class a implements e {

    /* renamed from: c, reason: collision with root package name */
    public static final ExecutorService f19822c = Executors.newSingleThreadExecutor();

    /* renamed from: a, reason: collision with root package name */
    public final Context f19823a;

    /* renamed from: b, reason: collision with root package name */
    public final f f19824b;

    public a(Context context, int i16) {
        this.f19823a = context;
        if (i16 == 0) {
            this.f19824b = new d(context);
        } else if (i16 == 1) {
            this.f19824b = new j(context);
        } else {
            if (i16 != 2) {
                return;
            }
            this.f19824b = new h(context);
        }
    }

    public static a b(Context context) {
        return e.a(2) ? c(context, 2) : e.a(1) ? c(context, 1) : c(context, 0);
    }

    public static a c(Context context, int i16) {
        if (Build.VERSION.SDK_INT >= 26 && context != null && e.a(i16)) {
            return new a(context, i16);
        }
        return null;
    }
}
