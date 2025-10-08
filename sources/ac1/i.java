package ac1;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f2310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f2311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2312f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f2313g;

    public i(m mVar, Activity activity, String str, di5.l lVar) {
        this.f2310d = mVar;
        this.f2311e = activity;
        this.f2312f = str;
        this.f2313g = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f2310d.e(this.f2311e, this.f2312f);
        di5.l lVar = this.f2313g;
        if (lVar != null) {
            lVar.invoke(f0.f2298g);
        }
    }
}
