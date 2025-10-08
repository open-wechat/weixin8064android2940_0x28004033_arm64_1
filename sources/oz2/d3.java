package oz2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;

/* loaded from: classes.dex */
public class d3 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323291d;

    public d3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323291d = contactLabelSelectUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ContactLabelSelectUI contactLabelSelectUI = this.f323291d;
        g4Var.d(0, contactLabelSelectUI.getResources().getColor(R.color.v7), contactLabelSelectUI.getString(R.string.g8u));
    }
}
