package pd3;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f326653d;

    public g(Activity activity) {
        this.f326653d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f326653d.finish();
    }
}
