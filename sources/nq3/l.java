package nq3;

import android.content.ComponentName;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class l extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final l f313346a = new l();

    @Override // nq3.c
    public Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
        intent.putExtra("extra_pkgname", a3.f181961b);
        return intent;
    }
}
