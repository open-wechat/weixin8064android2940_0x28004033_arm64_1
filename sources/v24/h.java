package v24;

import android.content.DialogInterface;
import com.tencent.mm.storage.t6;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t6 f377933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f377934e;

    public h(n nVar, t6 t6Var) {
        this.f377934e = nVar;
        this.f377933d = t6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a.b(this.f377934e.f377961o, null, this.f377933d, false, false);
    }
}
