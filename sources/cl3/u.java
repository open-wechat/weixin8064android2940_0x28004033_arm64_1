package cl3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;

/* loaded from: classes.dex */
public final class u implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24973d;

    public u(RepairerBlockDetectUI repairerBlockDetectUI) {
        this.f24973d = repairerBlockDetectUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RepairerBlockDetectUI repairerBlockDetectUI = this.f24973d;
        Resources resources = repairerBlockDetectUI.getContext().getResources();
        g4Var.j(1, resources != null ? resources.getString(R.string.f46531yh) : null, R.raw.icons_filled_share, is4.a.d(repairerBlockDetectUI, R.color.f35342m), false);
    }
}
