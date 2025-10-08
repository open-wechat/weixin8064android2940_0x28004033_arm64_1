package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f425920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f425921e;

    public d1(com.tencent.mm.ui.widget.dialog.g0 g0Var, com.tencent.mm.ui.widget.dialog.g gVar) {
        this.f425920d = g0Var;
        this.f425921e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f425920d.dismiss();
        com.tencent.mm.ui.widget.dialog.g gVar = this.f425921e;
        if (gVar != null) {
            gVar.a(false, null, 0);
        }
    }
}
