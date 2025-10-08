package pp4;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f329725d;

    public p(Context context) {
        this.f329725d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        u.g(this.f329725d);
    }
}
