package ah1;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.rc;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class c0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f3323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ih1.d f3324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f3325c;

    public c0(di5.l lVar, ih1.d dVar, Activity activity) {
        this.f3323a = lVar;
        this.f3324b = dVar;
        this.f3325c = activity;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        View view;
        m2.j("MicroMsg.RoamFloatWindowHelper", "Remove float window", null);
        WeakReference weakReference = ph1.k1.f327231b;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            Object systemService = a3.f181960a.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).removeView(view);
            ph1.k1.f327231b = null;
        }
        if (i16 == -1) {
            if (!(intent == null)) {
                Uri data = intent.getData();
                kotlin.jvm.internal.o.d(data);
                m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "Selected uri = " + data, null);
                oh5.l lVarE = mh1.g.f304946a.e(data);
                di5.l lVar = this.f3323a;
                if (lVarE == null) {
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl("error_path_not_support")));
                    return;
                }
                String str = (String) lVarE.f319907d;
                String str2 = (String) lVarE.f319908e;
                ih1.d dVarA = ih1.d.a(this.f3324b, null, null, null, null, null, null, null, 127, null);
                kotlin.jvm.internal.o.g(str, "<set-?>");
                dVarA.f270026f = str;
                dVarA.d(str2);
                String string = data.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                dVarA.f270027g = string;
                String string2 = ((MMFragmentActivity) this.f3325c).getString(R.string.mvy);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                ((rd5.t0) rd5.t0.f344539d).p(new b0(data, dVarA, this.f3324b, r3.g(this.f3325c, string2, false, 3, null), this.f3323a));
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("resultCode=");
        sb6.append(i16);
        sb6.append(", dataIsNull=");
        sb6.append(intent == null);
        m2.s("MicroMsg.RoamBackup.FlutterBackupPlugin", sb6.toString(), null);
        this.f3323a.invoke(Result.m310boximpl(Result.m311constructorimpl("")));
    }
}
