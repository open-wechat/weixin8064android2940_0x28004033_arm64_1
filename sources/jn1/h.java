package jn1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastActivity f281395d;

    public h(ScreenCastActivity screenCastActivity) {
        this.f281395d = screenCastActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        ScreenCastActivity screenCastActivity = this.f281395d;
        g4Var.d(0, screenCastActivity.getResources().getColor(R.color.a2y), screenCastActivity.getResources().getString(R.string.jlc));
    }
}
