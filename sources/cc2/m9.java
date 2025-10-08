package cc2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b12;

/* loaded from: classes.dex */
public final class m9 extends dc2.c {

    /* renamed from: h */
    public final String f22447h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22447h = "audience.more.morefunction.p2pswitch";
    }

    @Override // dc2.e
    public String g() {
        return this.f22447h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        View viewFindViewById = view.findViewById(R.id.tli);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) view.findViewById(R.id.tlg);
        p8 p8Var2 = this.f209953a;
        b12 b12Var = (b12) ((zd2.x0) p8Var2.c(zd2.x0.class)).f444317q.getCustom(9);
        boolean z16 = b12Var != null && b12Var.getInteger(2) == 1;
        b12 b12Var2 = (b12) ((zd2.x0) p8Var2.c(zd2.x0.class)).f444317q.getCustom(9);
        boolean z17 = b12Var2 != null && b12Var2.getInteger(1) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("VisitorP2PSwitchOption", "isP2PEnabled: " + z17 + ", isAudienceP2PSwitchOpen: " + z16, null);
        int i16 = z17 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/VisitorP2PSwitchOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/VisitorP2PSwitchOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mMSwitchBtn.setCheck(z16);
        mMSwitchBtn.setSwitchListener(new l9(this, p8Var));
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.tlk);
    }
}
