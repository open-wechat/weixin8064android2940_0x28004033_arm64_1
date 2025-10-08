package x24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchUI;
import nt0.n8;
import p53.q1;

/* loaded from: classes7.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ q1 f419573d;

    public w(ContactSearchUI contactSearchUI, q1 q1Var) {
        this.f419573d = q1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f419573d);
    }
}
