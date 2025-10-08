package pd3;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f326652d;

    public f(Activity activity) {
        this.f326652d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l.a();
        Activity activity = this.f326652d;
        l.b(activity, -1);
        activity.finish();
    }
}
