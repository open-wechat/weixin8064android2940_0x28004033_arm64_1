package ce2;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSelectContactUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveWhiteListUI;
import com.tencent.mm.plugin.finder.feed.ui.yc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oc;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import ph5.p0;
import wq4.df1;
import wq4.s62;

/* loaded from: classes.dex */
public abstract class a extends UIComponent {

    /* renamed from: d */
    public ViewGroup f23169d;

    /* renamed from: e */
    public View f23170e;

    /* renamed from: f */
    public TextView f23171f;

    /* renamed from: g */
    public View f23172g;

    /* renamed from: h */
    public View f23173h;

    /* renamed from: i */
    public View f23174i;

    /* renamed from: m */
    public TextView f23175m;

    /* renamed from: n */
    public TextView f23176n;

    /* renamed from: o */
    public final LinkedList f23177o;

    /* renamed from: p */
    public final LinkedList f23178p;

    /* renamed from: q */
    public final LinkedList f23179q;

    /* renamed from: r */
    public final LinkedList f23180r;

    /* renamed from: s */
    public String f23181s;

    /* renamed from: t */
    public s62 f23182t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f23177o = new LinkedList();
        this.f23178p = new LinkedList();
        LinkedList linkedList = new LinkedList();
        this.f23179q = linkedList;
        LinkedList linkedList2 = new LinkedList();
        this.f23180r = linkedList2;
        s62 s62Var = new s62();
        s62Var.set(0, linkedList);
        s62Var.set(1, linkedList2);
        this.f23182t = s62Var;
    }

    public final void B3(s62 s62Var) {
        Iterable<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_PARAMS_LUCKY_MONEY_LIST");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = p0.f327427d;
        }
        for (String str : stringArrayListExtra) {
            if (!s62Var.getList(0).contains(str)) {
                s62Var.getList(0).add(str);
                m2.j(d05.o.TAG, "append lucky money chatRoom to chatroom_id_list:" + str, null);
            }
            if (!s62Var.getList(2).contains(str)) {
                s62Var.getList(2).add(str);
                m2.j(d05.o.TAG, "append lucky money chatRoom to contact_list:" + str, null);
            }
        }
    }

    public final void C3() {
        this.f23178p.clear();
        this.f23180r.clear();
        this.f23179q.clear();
        s62 s62Var = this.f23182t;
        s62Var.getList(0).clear();
        s62Var.getList(1).clear();
        s62Var.getList(2).clear();
        s62Var.getList(3).clear();
        K3();
        L3();
    }

    public final oc D3() {
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_PARAMS_LUCKY_MONEY_LIST");
        Intent intent = new Intent(getActivity(), (Class<?>) FinderLivePostSelectContactUI.class);
        intent.putExtra("KEY_PARAMS_MAX_USER_COUNT", getIntent().getIntExtra("KEY_PARAMS_MAX_USER_COUNT", 0));
        intent.putExtra("KEY_PARAMS_WHITE_LIST", this.f23182t.toByteArray());
        if (!(stringArrayListExtra == null || stringArrayListExtra.isEmpty())) {
            intent.putStringArrayListExtra("KEY_PARAMS_LUCKY_MONEY_LIST", stringArrayListExtra);
        }
        String str = this.f23181s;
        if (!(str == null || str.length() == 0)) {
            ArrayList<String> arrayList = new ArrayList<>();
            String str2 = this.f23181s;
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(str2);
            intent.putStringArrayListExtra("KEY_PARAMS_CHOSEN_WHITE_LIST", arrayList);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        oc ocVarStartActivityForResult = ((MMFragmentActivity) activity).startActivityForResult(intent);
        getActivity().overridePendingTransition(R.anim.e0, R.anim.p);
        kotlin.jvm.internal.o.d(ocVarStartActivityForResult);
        return ocVarStartActivityForResult;
    }

    public final oc E3() {
        Intent intent = new Intent(getActivity(), (Class<?>) FinderLiveWhiteListUI.class);
        LinkedList linkedList = this.f23177o;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((df1) it.next()).toByteArray());
        }
        intent.putExtra("KEY_PARAMS_WHITE_LIST", arrayList);
        LinkedList linkedList2 = this.f23178p;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList2, 10));
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((df1) it5.next()).toByteArray());
        }
        intent.putExtra("KEY_PARAMS_CHOOSE_WHITE_LIST", arrayList2);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        oc ocVarStartActivityForResult = ((MMFragmentActivity) activity).startActivityForResult(intent);
        kotlin.jvm.internal.o.f(ocVarStartActivityForResult, "startActivityForResult(...)");
        return ocVarStartActivityForResult;
    }

    public final void F3() {
        boolean zM3 = M3();
        LinkedList linkedList = this.f23178p;
        if (zM3) {
            Serializable serializableExtra = getIntent().getSerializableExtra("KEY_PARAMS_CHOOSE_WHITE_LIST");
            List list = serializableExtra instanceof List ? (List) serializableExtra : null;
            boolean z16 = true;
            if (list != null) {
                k4.f304092a.G2(list, linkedList);
                if (!(linkedList == null || linkedList.isEmpty())) {
                    AppCompatActivity activity = getActivity();
                    FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI = activity instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity : null;
                    if (finderLiveVisitorWhiteListUI != null) {
                        finderLiveVisitorWhiteListUI.U6(1);
                    }
                }
            }
            ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_ROOM");
            if (stringArrayListExtra != null) {
                LinkedList linkedList2 = this.f23179q;
                linkedList2.clear();
                linkedList2.addAll(stringArrayListExtra);
                if (!(linkedList2 == null || linkedList2.isEmpty())) {
                    AppCompatActivity activity2 = getActivity();
                    FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI2 = activity2 instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity2 : null;
                    if (finderLiveVisitorWhiteListUI2 != null) {
                        finderLiveVisitorWhiteListUI2.U6(2);
                    }
                }
            }
            ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_USER");
            if (stringArrayListExtra2 != null) {
                LinkedList linkedList3 = this.f23180r;
                linkedList3.clear();
                linkedList3.addAll(stringArrayListExtra2);
                if (linkedList3 != null && !linkedList3.isEmpty()) {
                    z16 = false;
                }
                if (!z16) {
                    AppCompatActivity activity3 = getActivity();
                    FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI3 = activity3 instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity3 : null;
                    if (finderLiveVisitorWhiteListUI3 != null) {
                        finderLiveVisitorWhiteListUI3.U6(4);
                    }
                }
            }
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_PARAMS_LIVE_PART_WHITE_LIST");
            if (byteArrayExtra != null) {
                s62 s62Var = new s62();
                s62Var.parseFrom(byteArrayExtra);
                this.f23182t.set(2, s62Var.getList(2));
            }
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("KEY_PARAMS_WHITE_LIST");
        List list2 = serializableExtra2 instanceof List ? (List) serializableExtra2 : null;
        LinkedList linkedList4 = this.f23177o;
        if (list2 != null) {
            k4.f304092a.G2(list2, linkedList4);
        }
        getIntent().getIntExtra("KEY_PARAMS_MAX_USER_COUNT", 0);
        StringBuilder sb6 = new StringBuilder("initLogic chooseMode:");
        AppCompatActivity activity4 = getActivity();
        FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI4 = activity4 instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity4 : null;
        sb6.append(finderLiveVisitorWhiteListUI4 != null ? Integer.valueOf(finderLiveVisitorWhiteListUI4.f103640w) : null);
        sb6.append(", visitorWhiteList size:");
        sb6.append(linkedList4.size());
        sb6.append(",chooseWhiteList size:");
        sb6.append(linkedList.size());
        sb6.append(",whiteList:");
        sb6.append(qd2.a.f335566a.q(this.f23182t));
        m2.j(d05.o.TAG, sb6.toString(), null);
    }

    public final void G3(s62 tmpChargeInfo) {
        kotlin.jvm.internal.o.g(tmpChargeInfo, "tmpChargeInfo");
        this.f23182t = tmpChargeInfo;
        B3(tmpChargeInfo);
        LinkedList list = tmpChargeInfo.getList(0);
        kotlin.jvm.internal.o.f(list, "getChatroom_id_list(...)");
        LinkedList linkedList = this.f23179q;
        linkedList.clear();
        linkedList.addAll(list);
        if (!(linkedList.isEmpty())) {
            AppCompatActivity activity = getActivity();
            FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI = activity instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity : null;
            if (finderLiveVisitorWhiteListUI != null) {
                finderLiveVisitorWhiteListUI.U6(2);
            }
        }
        LinkedList list2 = tmpChargeInfo.getList(1);
        kotlin.jvm.internal.o.f(list2, "getUsername_list(...)");
        LinkedList linkedList2 = this.f23180r;
        linkedList2.clear();
        linkedList2.addAll(list2);
        if (!(linkedList2.isEmpty())) {
            AppCompatActivity activity2 = getActivity();
            FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI2 = activity2 instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity2 : null;
            if (finderLiveVisitorWhiteListUI2 != null) {
                finderLiveVisitorWhiteListUI2.U6(4);
            }
        }
        K3();
        L3();
        m2.j(d05.o.TAG, "onSelectContactActivityResult white list:" + qd2.a.f335566a.q(this.f23182t), null);
    }

    public final void I3(Intent intent) {
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("KEY_PARAMS_CHOOSE_WHITE_LIST") : null;
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        LinkedList linkedList = this.f23178p;
        if (list != null) {
            k4.f304092a.G2(list, linkedList);
            if (!linkedList.isEmpty()) {
                AppCompatActivity activity = getActivity();
                FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI = activity instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity : null;
                if (finderLiveVisitorWhiteListUI != null) {
                    finderLiveVisitorWhiteListUI.U6(1);
                }
            }
            B3(this.f23182t);
            if (!this.f23179q.isEmpty()) {
                AppCompatActivity activity2 = getActivity();
                FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI2 = activity2 instanceof FinderLiveVisitorWhiteListUI ? (FinderLiveVisitorWhiteListUI) activity2 : null;
                if (finderLiveVisitorWhiteListUI2 != null) {
                    finderLiveVisitorWhiteListUI2.U6(2);
                }
            }
            K3();
            L3();
        }
        m2.j(d05.o.TAG, "onSelectWebListActivityResult chooseWhiteList.size:" + linkedList.size(), null);
    }

    public final void J3() {
        if (!this.f23178p.isEmpty()) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
            ((FinderLiveVisitorWhiteListUI) activity).U6(1);
        }
        if (!this.f23179q.isEmpty()) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
            ((FinderLiveVisitorWhiteListUI) activity2).U6(2);
        }
        if (!this.f23180r.isEmpty()) {
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
            ((FinderLiveVisitorWhiteListUI) activity3).U6(4);
        }
    }

    public final void K3() {
        yc ycVar = FinderLiveVisitorWhiteListUI.C;
        LinkedList list = this.f23182t.getList(2);
        kotlin.jvm.internal.o.f(list, "getContact_list(...)");
        String strB = ycVar.b(list);
        if (strB.length() == 0) {
            TextView textView = this.f23171f;
            if (textView != null) {
                textView.setText(getContext().getResources().getString(R.string.e3h));
            }
            TextView textView2 = this.f23171f;
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
                return;
            }
            return;
        }
        TextView textView3 = this.f23171f;
        if (textView3 != null) {
            textView3.setText(strB);
        }
        TextView textView4 = this.f23171f;
        if (textView4 != null) {
            textView4.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
    }

    public final void L3() {
        if (this.f23177o.size() > 0) {
            TextView textView = this.f23175m;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view = this.f23174i;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveBaseWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveBaseWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView2 = this.f23176n;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = this.f23175m;
            if (textView3 != null) {
                textView3.setVisibility(4);
            }
            View view2 = this.f23174i;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveBaseWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveBaseWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView4 = this.f23176n;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        String strA = FinderLiveVisitorWhiteListUI.C.a(this.f23178p);
        if (strA.length() == 0) {
            TextView textView5 = this.f23175m;
            if (textView5 != null) {
                textView5.setText(getContext().getResources().getString(R.string.ekh));
            }
            TextView textView6 = this.f23175m;
            if (textView6 != null) {
                textView6.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
                return;
            }
            return;
        }
        TextView textView7 = this.f23175m;
        if (textView7 != null) {
            textView7.setText(strA);
        }
        TextView textView8 = this.f23175m;
        if (textView8 != null) {
            textView8.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
    }

    public abstract boolean M3();
}
