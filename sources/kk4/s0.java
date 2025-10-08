package kk4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static String f291099a;

    /* renamed from: b, reason: collision with root package name */
    public static String f291100b;

    /* renamed from: c, reason: collision with root package name */
    public static int f291101c;

    public s0(Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("KPublisherId");
        boolean z16 = x8.f182599a;
        f291099a = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = intent.getStringExtra("geta8key_username");
        f291100b = stringExtra2 != null ? stringExtra2 : "";
        f291101c = x8.q1(Integer.valueOf(intent.getIntExtra("geta8key_scene", 0)));
    }
}
