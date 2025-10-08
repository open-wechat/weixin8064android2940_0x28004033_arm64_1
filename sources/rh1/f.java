package rh1;

import android.net.Uri;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRegainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f345946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f345947e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PermissionRegainUI f345948f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f345949g;

    public f(Uri uri, ih1.d dVar, PermissionRegainUI permissionRegainUI, r3 r3Var) {
        this.f345946d = uri;
        this.f345947e = dVar;
        this.f345948f = permissionRegainUI;
        this.f345949g = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mh1.g gVar = mh1.g.f304946a;
        PermissionRegainUI permissionRegainUI = this.f345948f;
        ih1.d dVar = permissionRegainUI.f87364f;
        if (dVar == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        yg1.o oVarG = gVar.g(this.f345946d, this.f345947e, dVar.f270025e);
        m2.j(permissionRegainUI.f87363e, "[saveOldPath] error code of save is " + oVarG, null);
        ue.e.e(new e(this.f345949g, oVarG, permissionRegainUI));
    }
}
