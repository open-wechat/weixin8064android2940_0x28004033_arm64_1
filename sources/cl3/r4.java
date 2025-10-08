package cl3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerShowMsgXmlUI;

/* loaded from: classes.dex */
public final class r4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerShowMsgXmlUI f24943d;

    public r4(RepairerShowMsgXmlUI repairerShowMsgXmlUI) {
        this.f24943d = repairerShowMsgXmlUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RepairerShowMsgXmlUI repairerShowMsgXmlUI = this.f24943d;
        repairerShowMsgXmlUI.getContext();
        Resources resources = repairerShowMsgXmlUI.getContext().getResources();
        g4Var.j(0, resources != null ? resources.getString(R.string.f46531yh) : null, R.raw.icons_filled_share, is4.a.d(repairerShowMsgXmlUI.getContext(), R.color.f35342m), false);
        Resources resources2 = repairerShowMsgXmlUI.getContext().getResources();
        g4Var.l(1, resources2 != null ? resources2.getString(R.string.f46330sr) : null, R.raw.icons_filled_copy, false);
    }
}
