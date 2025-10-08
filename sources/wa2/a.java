package wa2;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import qb2.h4;
import s65.i2;
import s65.x5;
import x52.nl;

/* loaded from: classes3.dex */
public final class a implements o92.a {

    /* renamed from: a */
    public final View f390089a;

    /* renamed from: b */
    public final String f390090b;

    /* renamed from: c */
    public final String f390091c;

    /* renamed from: d */
    public final String f390092d;

    /* renamed from: e */
    public final MMPAGView f390093e;

    /* renamed from: f */
    public final TextView f390094f;

    public a(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f390089a = rootView;
        this.f390090b = "FinderLiveBattleDrawResultBarWidget";
        this.f390091c = "finder_live_pk_result_draw.pag";
        this.f390092d = "finder_live_pk_result_draw_en.pag";
        View viewFindViewById = rootView.findViewById(R.id.eoi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390093e = (MMPAGView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.eog);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f390094f = textView;
        textView.setVisibility(8);
    }

    @Override // o92.a
    public void a(boolean z16) {
        m2.j(this.f390090b, "battleStart withAnim:" + z16, null);
        this.f390093e.setVisibility(8);
        this.f390094f.setVisibility(8);
        View view = this.f390089a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveBattleDrawResultBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveBattleDrawResultBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // o92.a
    public void b(boolean z16, h4 h4Var) {
        String str = this.f390090b;
        m2.j(str, "battleEnd curBattle:" + h4Var, null);
        if (h4Var != null) {
            String str2 = k2.j() ? this.f390091c : this.f390092d;
            m2.j(str, "battleEnd pagRes:" + str2, null);
            this.f390094f.setVisibility(8);
            if (str2 == null || str2.length() == 0) {
                return;
            }
            s65.k2 k2Var = s65.k2.f352543a;
            i2[] i2VarArr = i2.f352507d;
            boolean zA = nl.f420402a.a(x5.W);
            MMPAGView mMPAGView = this.f390093e;
            mMPAGView.o(zA);
            AssetManager assets = this.f390089a.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, str2);
            mMPAGView.setVisibility(0);
            View view = this.f390089a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveBattleDrawResultBarWidget", "battleEnd", "(ZLcom/tencent/mm/plugin/finder/live/model/FinderLiveBattleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveBattleDrawResultBarWidget", "battleEnd", "(ZLcom/tencent/mm/plugin/finder/live/model/FinderLiveBattleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mMPAGView.g();
            mMPAGView.d();
        }
    }

    @Override // o92.a
    public View h() {
        return this.f390089a;
    }

    @Override // o92.a
    public void reset() {
        this.f390093e.n();
        View view = this.f390089a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveBattleDrawResultBarWidget", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveBattleDrawResultBarWidget", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
