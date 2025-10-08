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
import java.util.Iterator;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class z implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f3535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f3536b;

    public z(di5.l lVar, Activity activity) {
        this.f3535a = lVar;
        this.f3536b = activity;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Object next;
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
                di5.l lVar = this.f3535a;
                if (lVarE == null) {
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl("error_path_not_support")));
                    return;
                }
                String str = (String) lVarE.f319907d;
                String str2 = (String) lVarE.f319908e;
                Iterator it = kh1.v.f289500a.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((ih1.d) next).f270026f, str)) {
                            break;
                        }
                    }
                }
                ih1.d dVar = (ih1.d) next;
                if (dVar == null) {
                    this.f3535a.invoke(Result.m310boximpl(Result.m311constructorimpl("error_path_not_support")));
                    return;
                }
                dVar.d(kh1.v.f289500a.d(str2, new mh1.d(data)));
                Activity activity = this.f3536b;
                ((rd5.t0) rd5.t0.f344539d).p(new y(data, dVar, r3.g(activity, ((MMFragmentActivity) activity).getString(R.string.mvy), false, 3, null), this.f3535a));
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("resultCode=");
        sb6.append(i16);
        sb6.append(", dataIsNull=");
        sb6.append(intent == null);
        m2.s("MicroMsg.RoamBackup.FlutterBackupPlugin", sb6.toString(), null);
        this.f3535a.invoke(Result.m310boximpl(Result.m311constructorimpl("")));
    }
}
