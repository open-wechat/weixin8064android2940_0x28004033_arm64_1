package fd2;

import android.app.Activity;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import s00.x0;

/* loaded from: classes6.dex */
public final class l implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f227886d;

    public l(u uVar) {
        this.f227886d = uVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        u uVar = this.f227886d;
        Activity activity = uVar.f227904d;
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null) {
            mMFinderUI.removeOnConfigurationChangedListener(uVar.f227914q);
        }
        ((v4) ((x0) n0.c(x0.class))).Ke(2);
    }
}
