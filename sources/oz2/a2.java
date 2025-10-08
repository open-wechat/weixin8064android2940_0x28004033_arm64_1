package oz2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;

/* loaded from: classes.dex */
public class a2 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323266d;

    public a2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323266d = contactLabelManagerUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ContactLabelManagerUI contactLabelManagerUI = this.f323266d;
        g4Var.d(0, contactLabelManagerUI.getResources().getColor(R.color.v7), contactLabelManagerUI.getString(R.string.t0));
    }
}
