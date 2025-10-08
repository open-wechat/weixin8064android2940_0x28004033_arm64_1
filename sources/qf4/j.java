package qf4;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f336530d;

    public j(q qVar) {
        this.f336530d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        q qVar = this.f336530d;
        qVar.f336550g.dismiss();
        WeakReference weakReference = qVar.f336548e;
        if (weakReference != null && weakReference.get() != null) {
            ((MMActivity) qVar.f336548e.get()).finish();
        }
        qVar.b();
    }
}
