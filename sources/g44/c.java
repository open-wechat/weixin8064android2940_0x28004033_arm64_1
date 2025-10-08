package g44;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f236052d;

    public c(Context context) {
        this.f236052d = context;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        if (iT0 == -1) {
            iT0 = parent.v0(view).getOldPosition();
        }
        int i16 = e.f236053p;
        int i17 = e.f236054q;
        outRect.left = i17 / 2;
        outRect.right = i17 / 2;
        if (iT0 / 3 > 0) {
            outRect.top = is4.a.f(this.f236052d, R.dimen.f36511cs);
        } else {
            outRect.top = 0;
        }
        outRect.bottom = 0;
    }
}
