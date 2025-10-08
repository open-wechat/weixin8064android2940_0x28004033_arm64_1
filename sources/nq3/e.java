package nq3;

import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class e extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final e f313337a = new e();

    @Override // nq3.c
    public Intent a() {
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a3.f181961b));
    }
}
