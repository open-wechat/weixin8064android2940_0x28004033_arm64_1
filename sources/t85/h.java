package t85;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public final class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f362399d;

    public h(e eVar) {
        this.f362399d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog1, int i16) {
        kotlin.jvm.internal.o.g(dialog1, "dialog1");
        this.f362399d.getClass();
        dialog1.dismiss();
    }
}
