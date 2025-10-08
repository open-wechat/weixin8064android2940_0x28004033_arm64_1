package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public abstract class e5 {

    /* renamed from: a, reason: collision with root package name */
    public static final q3 f182049a = new q3(ee5.b.a("MicroMsg.ScreenShotUtil"));

    /* renamed from: b, reason: collision with root package name */
    public static final Handler f182050b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    public static final String f182051c = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f182052d = {"_display_name", "_data", "date_added"};

    /* renamed from: e, reason: collision with root package name */
    public static ContentObserver f182053e;

    /* renamed from: f, reason: collision with root package name */
    public static WeakReference f182054f;

    public static void a(Context context, i7 i7Var) {
        f182049a.post(new a5(context, i7Var));
    }
}
