package da1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;

/* loaded from: classes8.dex */
public class s implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ u f209402d;

    public s(u uVar) {
        this.f209402d = uVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        u uVar = this.f209402d;
        f0.f(uVar.f209407g, ((ModulePkgInfo) uVar.f209405e.f443487a).name, f.CANCEL);
    }
}
