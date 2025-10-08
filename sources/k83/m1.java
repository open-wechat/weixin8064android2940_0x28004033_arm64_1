package k83;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final MultiTalkMainUI f287504d;

    /* renamed from: e, reason: collision with root package name */
    public final View f287505e;

    /* renamed from: f, reason: collision with root package name */
    public final View f287506f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f287507g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f287508h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f287509i;

    /* renamed from: m, reason: collision with root package name */
    public final RecyclerView f287510m;

    /* renamed from: n, reason: collision with root package name */
    public final View f287511n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f287512o = false;

    public m1(MultiTalkMainUI multiTalkMainUI) {
        this.f287504d = multiTalkMainUI;
        this.f287505e = multiTalkMainUI.findViewById(R.id.f41808hf2);
        View viewFindViewById = multiTalkMainUI.findViewById(R.id.n0_);
        this.f287511n = viewFindViewById;
        View viewFindViewById2 = multiTalkMainUI.findViewById(R.id.hf7);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams();
        layoutParams.topMargin = (int) ((is4.a.k(multiTalkMainUI) * 15.9d) / 100.0d);
        viewFindViewById2.setLayoutParams(layoutParams);
        this.f287507g = (TextView) multiTalkMainUI.findViewById(R.id.hf8);
        this.f287509i = (ImageView) multiTalkMainUI.findViewById(R.id.hf6);
        RecyclerView recyclerView = (RecyclerView) multiTalkMainUI.findViewById(R.id.n0a);
        this.f287510m = recyclerView;
        this.f287506f = multiTalkMainUI.findViewById(R.id.jwj);
        is4.a.k(multiTalkMainUI);
        is4.a.b(multiTalkMainUI, 412);
        is4.a.k(multiTalkMainUI);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(multiTalkMainUI);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams2.bottomMargin = (int) ((is4.a.k(multiTalkMainUI) * 21.9d) / 100.0d);
        viewFindViewById.setLayoutParams(layoutParams2);
        View viewFindViewById3 = multiTalkMainUI.findViewById(R.id.hel);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams();
        layoutParams3.bottomMargin = (int) ((is4.a.k(multiTalkMainUI) * 3.6d) / 100.0d);
        viewFindViewById3.setLayoutParams(layoutParams3);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(new s5(multiTalkMainUI));
        recyclerView.post(new j1(this));
        recyclerView.setOnScrollListener(new k1(this));
        this.f287508h = (TextView) multiTalkMainUI.findViewById(R.id.hef);
        ImageButton imageButton = (ImageButton) multiTalkMainUI.findViewById(R.id.hf9);
        ImageButton imageButton2 = (ImageButton) multiTalkMainUI.findViewById(R.id.f41807hf1);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
    }

    public void a() {
        View view = this.f287505e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "dismissInviteUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "dismissInviteUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup viewGroupK6 = this.f287504d.K6();
        if (viewGroupK6 != null) {
            viewGroupK6.removeView(this.f287505e);
        }
    }

    public void b(MultiTalkGroup multiTalkGroup) {
        View view = this.f287505e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "inflateInvitingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "inflateInvitingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f287506f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "inflateInvitingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "inflateInvitingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String strD = com.tencent.mm.plugin.multitalk.model.o2.d(com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t);
        ArrayList arrayList3 = new ArrayList();
        boolean zK0 = x8.K0(strD);
        MultiTalkMainUI multiTalkMainUI = this.f287504d;
        if (!zK0) {
            for (int i16 = 0; i16 < multiTalkGroup.f67487i.size(); i16++) {
                if (!((MultiTalkGroupMember) multiTalkGroup.f67487i.get(i16)).f67488d.equals(strD)) {
                    arrayList3.add(((MultiTalkGroupMember) multiTalkGroup.f67487i.get(i16)).f67488d);
                }
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(strD);
            ((w90.e) xVar).getClass();
            this.f287507g.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(multiTalkMainUI, strC));
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC2 = nt0.x1.c(strD);
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(multiTalkMainUI, strC2);
            ImageView imageView = this.f287509i;
            imageView.setContentDescription(spannableStringI);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
            com.tencent.mm.pluginsdk.ui.u.b(imageView, strD, 0.1f, true);
        }
        if (multiTalkMainUI.K6() != null && multiTalkMainUI.K6().findViewById(R.id.m7w) != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.bottomMargin = nk.c(multiTalkMainUI);
            multiTalkMainUI.K6().findViewById(R.id.m7w).setLayoutParams(layoutParams);
        }
        int size = arrayList3.size();
        TextView textView = this.f287508h;
        RecyclerView recyclerView = this.f287510m;
        if (size <= 0) {
            textView.setVisibility(8);
            recyclerView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(R.string.f48402h22);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(multiTalkMainUI.getContext().getString(R.string.f48403h23));
        for (int i17 = 0; i17 < arrayList3.size(); i17++) {
            if (!((s5) recyclerView.getAdapter()).v((String) arrayList3.get(i17))) {
                StringBuilder sb6 = new StringBuilder();
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String str = (String) arrayList3.get(i17);
                ((o53.a) u0Var).getClass();
                sb6.append(nt0.x1.c(str));
                sb6.append(",");
                stringBuffer.append(sb6.toString());
            }
        }
        this.f287511n.setTag(R.id.nww, stringBuffer.toString());
        recyclerView.setVisibility(0);
        recyclerView.removeAllViews();
        for (int i18 = 0; i18 < arrayList3.size(); i18++) {
            if (!((s5) recyclerView.getAdapter()).v((String) arrayList3.get(i18))) {
                s5 s5Var = (s5) recyclerView.getAdapter();
                String userName = (String) arrayList3.get(i18);
                s5Var.getClass();
                kotlin.jvm.internal.o.g(userName, "userName");
                ArrayList arrayList4 = s5Var.f287615e;
                if (arrayList4.size() <= i18) {
                    arrayList4.add(userName);
                } else {
                    arrayList4.set(i18, userName);
                }
            }
        }
        recyclerView.getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.f41807hf1) {
            com.tencent.mm.plugin.multitalk.model.e3.sa().f(true, false);
            Context context = view.getContext();
            if (context != null && !((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context)) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                l1 l1Var = new l1(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(l1Var, 2000L, false);
            }
        } else if (view.getId() == R.id.hf9) {
            com.tencent.mm.plugin.multitalk.model.e3.sa().a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkInvitingUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
