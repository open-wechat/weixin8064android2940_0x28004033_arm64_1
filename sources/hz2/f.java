package hz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginCardChooseUI;
import wq4.pu3;

/* loaded from: classes12.dex */
public final class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchLoginCardChooseUI f265826d;

    public f(KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI) {
        this.f265826d = kidsWatchLoginCardChooseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI = this.f265826d;
        pu3 pu3Var = kidsWatchLoginCardChooseUI.f134643n;
        kotlin.jvm.internal.o.d(pu3Var);
        kidsWatchLoginCardChooseUI.L6(pu3Var);
    }
}
