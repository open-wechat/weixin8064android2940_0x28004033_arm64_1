package pp4;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f329719d;

    public j(Context context) {
        this.f329719d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u.g(this.f329719d);
    }
}
