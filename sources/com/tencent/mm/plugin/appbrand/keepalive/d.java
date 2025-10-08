package com.tencent.mm.plugin.appbrand.keepalive;

import android.content.ServiceConnection;
import com.tencent.mm.ipcinvoker.d0;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f79215d = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f79217b;

    /* renamed from: a, reason: collision with root package name */
    public volatile int f79216a = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ServiceConnection f79218c = new c(this);

    public d(String str) {
        this.f79217b = str;
        d0.a(str, new b(this, str));
    }
}
