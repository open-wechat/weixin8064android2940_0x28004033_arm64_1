package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h f426086d;

    public p0(com.tencent.mm.ui.widget.dialog.h hVar) {
        this.f426086d = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.h hVar = this.f426086d;
        if (hVar != null) {
            hVar.a(true);
        }
    }
}
