package p01;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import java.util.Iterator;
import nt0.n8;

/* loaded from: classes10.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f323557d;

    public b(c cVar) {
        this.f323557d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        c cVar = this.f323557d;
        if (cVar.f323562h == null || !cVar.f323560f.isEmpty()) {
            return;
        }
        cVar.f323562h.dismiss();
        Iterator it = cVar.f323561g.iterator();
        while (it.hasNext()) {
            n8.e().d((n1) it.next());
        }
        cVar.f323561g.clear();
    }
}
