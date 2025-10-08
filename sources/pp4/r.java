package pp4;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f329726d;

    public r(Context context) {
        this.f329726d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        u.g(this.f329726d);
    }
}
