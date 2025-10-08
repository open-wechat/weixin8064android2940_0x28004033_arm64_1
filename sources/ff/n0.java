package ff;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class n0 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f228569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ze.f f228570e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f228571f;

    public n0(i0 i0Var, Activity activity, ze.f fVar) {
        this.f228571f = i0Var;
        this.f228569d = activity;
        this.f228570e = fVar;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        i0 i0Var = this.f228571f;
        m2.j(i0Var.x(), "onRequestPermissionsResult callback, requestCode:%d", Integer.valueOf(i16));
        ze.f fVar = this.f228570e;
        if (i16 == 117) {
            if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
                m2.j(i0Var.x(), "onRequestPermissionsResult callback, camera permission not grant", null);
                m2.j(i0Var.x(), "doInvokeInsertAfterRequestPermission, invoke insertInternal", null);
                fVar.h(f51.g.f225975n);
            } else {
                x3.i(new m0(this), 50L);
            }
        }
        ib1.e1.b(fVar.getAppId(), this);
    }
}
