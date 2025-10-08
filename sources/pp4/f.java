package pp4;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f329714d;

    public f(Context context) {
        this.f329714d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u.g(this.f329714d);
    }
}
