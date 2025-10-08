package pl3;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328346d;

    public z(d0 d0Var) {
        this.f328346d = d0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        d0 d0Var = this.f328346d;
        Resources resources = d0Var.getContext().getResources();
        g4Var.j(1, resources != null ? resources.getString(R.string.f46531yh) : null, R.raw.icons_filled_share, is4.a.d(d0Var.getActivity(), R.color.f35342m), false);
    }
}
