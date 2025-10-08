package ac1;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f2276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f2277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2278f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f2279g;

    public d(m mVar, Activity activity, String str, di5.l lVar) {
        this.f2276d = mVar;
        this.f2277e = activity;
        this.f2278f = str;
        this.f2279g = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f2276d.e(this.f2277e, this.f2278f);
        di5.l lVar = this.f2279g;
        if (lVar != null) {
            lVar.invoke(f0.f2298g);
        }
    }
}
