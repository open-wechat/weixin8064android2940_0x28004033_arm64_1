package u75;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final l1 f371040d = new l1();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
    }
}
