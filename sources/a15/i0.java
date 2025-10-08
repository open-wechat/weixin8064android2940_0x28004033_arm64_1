package a15;

import android.app.Activity;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class i0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f623d;

    public i0(Activity activity) {
        this.f623d = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Activity activity = this.f623d;
        g4Var.g(4, activity.getString(R.string.nxi), R.raw.icons_outlined_pencil);
        g4Var.g(8, activity.getString(R.string.nxk), R.raw.icons_outlined_download);
    }
}
