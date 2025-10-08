package cc2;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class m extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22434h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22435i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22434h = "AnchorAskProductionOption";
        this.f22435i = "anchorlive.more.commentmanage.askproduction";
    }

    @Override // dc2.e
    public String g() {
        return this.f22435i;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        md2.k4 k4Var = md2.k4.f304092a;
        tb2.e buContext = this.f209953a.f22517b;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        return ((zd2.v0) buContext.a(zd2.v0.class)).L;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        View viewFindViewById = view.findViewById(R.id.rtb);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorAskProductionOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorAskProductionOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) view.findViewById(R.id.rca);
        kotlin.jvm.internal.o.d(textView);
        MMActivity mMActivity = p8Var.f22521d;
        String string = mMActivity.getString(R.string.f46637m71);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = mMActivity.getString(R.string.f46636m70, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        int I = wk5.n0.I(string2, string, 0, false, 6, null);
        if (I >= 0 && string.length() + I <= string2.length()) {
            spannableString.setSpan(new l(this, mMActivity), I, string.length() + I, 33);
        }
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.s7k, md2.k4.f304092a.E1(p8Var.f22517b));
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new i(p8Var), new k(p8Var, this, null));
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_ASK_PRODUCTION_SETTING_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
