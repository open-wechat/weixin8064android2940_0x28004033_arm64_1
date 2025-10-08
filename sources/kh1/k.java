package kh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;

/* loaded from: classes7.dex */
public final class k implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f289473a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ih1.d f289474b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f289475c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f289476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f289477e;

    public k(h hVar, ih1.d dVar, String str, String str2, MMFragmentActivity mMFragmentActivity) {
        this.f289473a = hVar;
        this.f289474b = dVar;
        this.f289475c = str;
        this.f289476d = str2;
        this.f289477e = mMFragmentActivity;
    }

    @Override // kh1.h
    public void a(String deviceId) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        this.f289473a.a(deviceId);
    }

    @Override // kh1.h
    public void onFailed(int i16) {
        ih1.d dVar = this.f289474b;
        dVar.d(this.f289475c);
        String str = this.f289476d;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        dVar.f270027g = str;
        m2.s("UDiskDeviceManager", "[addUDiskDevice] Fail to add direct access disk, rollback and try SAF mode again. device=" + dVar, null);
        MMFragmentActivity activity = this.f289477e;
        kotlin.jvm.internal.o.g(activity, "activity");
        h callback = this.f289473a;
        kotlin.jvm.internal.o.g(callback, "callback");
        Intent intent = new Intent(activity, (Class<?>) PermissionRequestUI.class);
        intent.putExtra("deviceInfo", dVar.c());
        ((tc) activity.startActivityForResult(intent)).f196675a = new mh1.e(callback);
    }
}
