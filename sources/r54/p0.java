package r54;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f342577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f342578e;

    public p0(e1 e1Var, StringBuilder sb6) {
        this.f342577d = e1Var;
        this.f342578e = sb6;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Object systemService = this.f342577d.s().getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, this.f342578e.toString()));
    }
}
