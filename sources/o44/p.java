package o44;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import rg0.j1;

/* loaded from: classes7.dex */
public final class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f316505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f316506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f316507f;

    public p(Activity activity, di5.a aVar, di5.a aVar2) {
        this.f316505d = activity;
        this.f316506e = aVar;
        this.f316507f = aVar2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, null, null, new o(this.f316505d, this.f316506e, this.f316507f, null), 3, null);
        }
    }
}
