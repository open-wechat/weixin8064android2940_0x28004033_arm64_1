package x15;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f419443d;

    public e(f fVar) {
        this.f419443d = fVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        f fVar = this.f419443d;
        g4Var.g(16, fVar.getString(R.string.lwe), R.raw.translate_off_regular);
        g4Var.g(17, fVar.getString(R.string.lwf), R.raw.language_transfer_regular);
        g4Var.g(18, fVar.getString(R.string.lwh), R.raw.icons_outlined_feedback_error);
        g4Var.g(19, fVar.getString(R.string.lwi), R.raw.icons_outlined_download);
    }
}
