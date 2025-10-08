package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f426081d;

    public o0(com.tencent.mm.ui.widget.dialog.g gVar) {
        this.f426081d = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.g gVar = this.f426081d;
        if (gVar != null) {
            gVar.a(false, null, 0);
        }
    }
}
