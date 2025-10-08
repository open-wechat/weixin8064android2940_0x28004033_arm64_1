package x5;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import t5.a0;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static final String f419994b = a0.e("SystemJobInfoConverter");

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f419995a;

    public a(Context context) {
        this.f419995a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
