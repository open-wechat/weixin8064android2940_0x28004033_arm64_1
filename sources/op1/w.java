package op1;

import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f321331d;

    public w(x xVar) {
        this.f321331d = xVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        com.tencent.mm.plugin.component.editor.f fVar = com.tencent.mm.plugin.component.editor.f.f91130d;
        x xVar = this.f321331d;
        fVar.e(xVar.f321332d.f321303e.f338697a);
        ((ArrayList) fVar.f91131a).remove(xVar.f321332d.B);
    }
}
