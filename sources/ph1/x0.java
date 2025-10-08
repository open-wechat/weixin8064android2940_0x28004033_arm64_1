package ph1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class x0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327300a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f327301b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f327302c;

    public x0(ih1.d dVar, z0 z0Var, long j16) {
        this.f327300a = dVar;
        this.f327301b = z0Var;
        this.f327302c = j16;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Uri data = intent != null ? intent.getData() : null;
        if (intent == null || data == null) {
            m2.j("MicroMsg.BaseTaskStatusView", "result of data is null or uri is null, deviceId=" + this.f327300a.f270021a, null);
            return;
        }
        oh5.l lVarE = mh1.g.f304946a.e(data);
        if (lVarE == null) {
            z0 z0Var = this.f327301b;
            m2.s("MicroMsg.BaseTaskStatusView", "Fail to parse uri=" + data, null);
            Context context = z0Var.getContext();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.mzd);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        String str = (String) lVarE.f319907d;
        String str2 = (String) lVarE.f319908e;
        if (!kotlin.jvm.internal.o.b(str, this.f327300a.f270026f)) {
            m2.j("MicroMsg.BaseTaskStatusView", "uuid not match, uuid=" + str + ", deviceUUID=" + this.f327300a.f270026f, null);
            Context context2 = this.f327301b.getContext();
            int i18 = c4.f198366n;
            b4 b4Var2 = new b4(context2);
            b4Var2.d(R.string.mzd);
            b4Var2.b(R.raw.icons_filled_info);
            b4Var2.c();
            return;
        }
        if (wk5.i0.x(this.f327300a.f270025e, str2, false, 2, null)) {
            String string = this.f327301b.getContext().getString(R.string.mvy);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ((rd5.t0) rd5.t0.f344539d).g(new w0(data, this.f327300a, str2, r3.g(this.f327301b.getContext(), string, false, 3, null), this.f327301b, this.f327302c));
            return;
        }
        m2.j("MicroMsg.BaseTaskStatusView", "path error, path=" + str2 + ", devicePath=" + this.f327300a.f270025e, null);
        Context context3 = this.f327301b.getContext();
        int i19 = c4.f198366n;
        b4 b4Var3 = new b4(context3);
        b4Var3.d(R.string.mze);
        b4Var3.b(R.raw.icons_filled_info);
        b4Var3.c();
    }
}
