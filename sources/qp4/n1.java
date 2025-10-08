package qp4;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public abstract class n1 {

    /* renamed from: a, reason: collision with root package name */
    public static final long[] f338842a = {0, 259200000, 604800000};

    public static void a() {
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4);
        sharedPreferences.edit().putLong("tinker-boots-last-show", System.currentTimeMillis()).apply();
        sharedPreferences.edit().putInt("tinker-boots-show-time", sharedPreferences.getInt("tinker-boots-show-time", 0) + 1).apply();
    }
}
