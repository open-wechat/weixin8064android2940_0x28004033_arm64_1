package wl2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.ui.zk;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.a3;
import xm2.j7;

/* loaded from: classes2.dex */
public final class v implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f393447d;

    public v(w wVar) {
        this.f393447d = wVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        j7 j7Var;
        ia0 ia0Var;
        zk zkVar = this.f393447d.f393458q;
        if (zkVar == null || (j7Var = zkVar.f101378o) == null || (ia0Var = j7Var.f424994h) == null) {
            return;
        }
        ((FinderVideoRecycler) ia0Var).S3(a3.f181960a);
    }
}
