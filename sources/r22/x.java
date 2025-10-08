package r22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.template.ui.FinderTemplateTopicFragment;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import java.util.LinkedList;
import wq4.qa6;
import wq4.ur2;
import wq4.vr2;
import y32.q0;

/* loaded from: classes2.dex */
public final class x extends FinderActivityTabUIC {
    public final oh5.g F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.F = oh5.h.a(new w(this));
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public boolean B4() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public boolean K4(vr2 topicInfo) {
        LinkedList<qa6> list;
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        ur2 ur2Var = (ur2) topicInfo.getCustom(20);
        LinkedList list2 = ur2Var != null ? ur2Var.getList(0) : null;
        boolean z16 = list2 == null || list2.isEmpty();
        ur2 ur2Var2 = (ur2) topicInfo.getCustom(20);
        if (ur2Var2 != null && (list = ur2Var2.getList(0)) != null) {
            for (qa6 qa6Var : list) {
                FinderTemplateTopicFragment finderTemplateTopicFragment = new FinderTemplateTopicFragment(topicInfo);
                finderTemplateTopicFragment.f121580p = qa6Var.getInteger(1) - 1;
                finderTemplateTopicFragment.f121581q = qa6Var.getString(0);
                finderTemplateTopicFragment.f96045u = qa6Var.getLong(2);
                String string = qa6Var.getString(0);
                if (string == null) {
                    string = "";
                }
                finderTemplateTopicFragment.f96046v = string;
                String string2 = qa6Var.getString(0);
                FinderTabUIC.E3(this, new a22.a(-1, string2 == null ? "" : string2, false, qa6Var.getInteger(1), 18), finderTemplateTopicFragment, false, 4, null);
            }
        }
        f4();
        return !z16;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l
    public int k4() {
        return R.layout.b_2;
    }

    @Override // b22.l
    public void q4(int i16, String str) {
        super.q4(i16, str);
        q0 q0Var = (q0) ((oh5.n) this.F).getValue();
        q0Var.f429285b.setVisibility(0);
        q0Var.f429287d.setVisibility(0);
        q0Var.f429286c.setVisibility(8);
        q0Var.f429285b.setOnClickListener(new v(this, q0Var));
    }

    @Override // b22.l
    public void s4(com.tencent.mm.protobuf.f fVar) {
        super.s4((vr2) fVar);
        q0 q0Var = (q0) ((oh5.n) this.F).getValue();
        q0Var.f429285b.setVisibility(8);
        q0Var.f429288e.setVisibility(0);
    }
}
