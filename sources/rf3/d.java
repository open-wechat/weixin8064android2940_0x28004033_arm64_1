package rf3;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.remark.RepairerConfigProfileSelectChatImage;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f344934d;

    public d(Activity activity) {
        this.f344934d = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Activity activity = this.f344934d;
        g4Var.f(1, activity.getString(R.string.jo8));
        g4Var.f(2, activity.getString(R.string.igh));
        if (qy1.d.g().c(new RepairerConfigProfileSelectChatImage()) == 1) {
            g4Var.f(3, activity.getString(R.string.o6p));
        }
    }
}
