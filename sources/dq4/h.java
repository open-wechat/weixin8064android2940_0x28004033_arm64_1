package dq4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.model.a3;
import nt0.n8;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f215579d;

    public h(d dVar, a3 a3Var) {
        this.f215579d = a3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f215579d);
    }
}
