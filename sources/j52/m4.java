package j52;

import android.app.Activity;
import android.graphics.Color;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f277112d;

    public m4(Activity activity) {
        this.f277112d = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.d(1, Color.parseColor("#FA5151"), this.f277112d.getResources().getString(R.string.mag));
        }
    }
}
