package kq;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f293510a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f293511b = new HashMap();

    public final void a(long j16, boolean z16, String str) {
        m2.j("MicroMsg.EmojiCaptureCallbackDispatcher", "dispatch: " + j16 + ", " + z16 + ", " + str, null);
        ah0.v.V(new b(j16, z16, str));
        if (((vg0.c) j1.p().a()).a()) {
            Intent intent = new Intent("com.tencent.mm.Emoji_Capture_Upload");
            intent.putExtra("upload_time_enter", j16);
            intent.putExtra("upload_success", z16);
            intent.putExtra("upload_md5", str);
            intent.setPackage(a3.f181961b);
            a3.f181960a.sendBroadcast(intent);
        }
    }

    public final void b(long j16, a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new d(j16, callback));
    }
}
