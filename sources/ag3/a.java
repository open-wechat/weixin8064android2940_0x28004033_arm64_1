package ag3;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.s1;
import nt0.n8;

/* loaded from: classes4.dex */
public class a implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3172d;

    public a(b bVar) {
        this.f3172d = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        s1 s1VarE = n8.e();
        b bVar = this.f3172d;
        s1VarE.d(bVar.f3173d.f3174d);
        bVar.f3173d.f3175e = null;
    }
}
