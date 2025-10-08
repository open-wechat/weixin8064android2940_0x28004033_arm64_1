package a15;

import android.app.Activity;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class h0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f622d;

    public h0(Activity activity) {
        this.f622d = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Activity activity = this.f622d;
        g4Var.h(1, activity.getString(R.string.nxl), R.raw.icons_filled_share, activity.getResources().getColor(R.color.f35342m));
        g4Var.h(2, activity.getString(R.string.nxm), R.raw.bottomsheet_icon_moment, 0);
        g4Var.h(3, activity.getString(R.string.nxj), R.raw.bottomsheet_icon_fav, 0);
    }
}
