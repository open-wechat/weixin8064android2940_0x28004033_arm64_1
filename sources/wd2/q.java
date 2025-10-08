package wd2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import pp2.k9;
import wq4.al2;
import wq4.or1;
import wq4.tr1;

/* loaded from: classes.dex */
public final class q extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.atp;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        tr1 tr1Var;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        mMActivity.setMMTitle(R.string.dxr);
        mMActivity.setBackBtn(new o(mMActivity));
        String stringExtra = getActivity().getIntent().getStringExtra("KEY_LIVE_ANCHOR_USERNAME");
        byte[] byteArrayExtra = getActivity().getIntent().getByteArrayExtra("KEY_LOTTERY_HISTORY_INFO");
        oh5.f0 f0Var = null;
        if (byteArrayExtra != null) {
            tr1 tr1Var2 = new tr1();
            try {
                tr1Var2.parseFrom(byteArrayExtra);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryDetailUIC", "onCreate: lottery info parse errpr", th6);
                tr1Var2 = null;
            }
            tr1Var = tr1Var2;
        } else {
            tr1Var = null;
        }
        long longExtra = getActivity().getIntent().getLongExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", 0L);
        if (tr1Var != null) {
            b32.s1 s1VarB = b32.h.f11556a.b(stringExtra);
            String string = getActivity().getResources().getString(R.string.dqo);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (s1VarB != null) {
                string = string + '\u00b7' + s1VarB.G0();
            }
            ((TextView) getActivity().findViewById(R.id.irg)).setText(string);
            String string2 = tr1Var.getString(4);
            if (string2 == null || string2.length() == 0) {
                View viewFindViewById = getActivity().findViewById(R.id.irb);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewFindViewById2 = getActivity().findViewById(R.id.irb);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveLotteryDetailUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ((TextView) getActivity().findViewById(R.id.ird)).setText(tr1Var.getString(4));
            TextView textView = (TextView) getActivity().findViewById(R.id.irq);
            if (textView != null) {
                qe2.l3.f336213a.f(textView);
            }
            ((TextView) getActivity().findViewById(R.id.irf)).setText(md2.k4.f304092a.K0((or1) tr1Var.getCustom(5)));
            ((TextView) getActivity().findViewById(R.id.irc)).setText(getActivity().getResources().getString(R.string.dqi, Integer.valueOf(tr1Var.getInteger(6))));
            ((TextView) getActivity().findViewById(R.id.ire)).setText(qp4.m1.d("yyyy-MM-dd HH:mm", tr1Var.getInteger(2)));
            pa paVar = (pa) bv4.n0.c(pa.class);
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            k9 k9VarWc = ((dz0.d2) paVar).Wc((MMActivity) activity2);
            al2 al2VarJ3 = k9VarWc != null ? ((jz) k9VarWc).J3() : null;
            fk2.p pVar = fk2.p.f230534a;
            fk2.k kVar = fk2.p.f230540g;
            kVar.c(np2.c.e(getContext()), "", stringExtra == null ? "" : stringExtra);
            fk2.k.b(kVar, al2VarJ3, 4L, null, 4, null);
            getActivity().findViewById(R.id.is4).setOnClickListener(new p(this, tr1Var, longExtra, al2VarJ3, stringExtra));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            getActivity().finish();
        }
    }
}
