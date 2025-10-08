package xp4;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes7.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f426060d;

    /* renamed from: e */
    public final /* synthetic */ View f426061e;

    public n0(com.tencent.mm.ui.widget.dialog.g gVar, View view) {
        this.f426060d = gVar;
        this.f426061e = view;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.g gVar = this.f426060d;
        if (gVar != null) {
            View view = this.f426061e;
            gVar.a(true, i1.a(view), i1.b(view));
        }
    }
}
