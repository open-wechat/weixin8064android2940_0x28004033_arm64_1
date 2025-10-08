package ea2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.k4;
import ud2.c1;
import ud2.g2;
import wq4.th1;

/* loaded from: classes3.dex */
public class l extends c75.r {

    /* renamed from: e */
    public final tb2.e f220010e;

    /* renamed from: f */
    public final da2.c f220011f;

    public l(tb2.e buContext, da2.c callback) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f220010e = buContext;
        this.f220011f = callback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dkk;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        int i18;
        String nickname;
        String username;
        ga2.i item = (ga2.i) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f6y);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.f6s);
        View viewFindViewById = holder.itemView.findViewById(R.id.f6z);
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.f6u);
        TextView textView4 = (TextView) holder.itemView.findViewById(R.id.f71);
        View viewFindViewById2 = holder.itemView.findViewById(R.id.qwa);
        View viewFindViewById3 = holder.itemView.findViewById(R.id.qwb);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView2.setVisibility(0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView3.setVisibility(8);
        int iOrdinal = item.f236970d.ordinal();
        if (iOrdinal == 1) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i18 = 4;
            textView2.setVisibility(4);
        } else if (iOrdinal != 2) {
            i18 = 4;
        } else {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById3, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicVisitorInviteUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i18 = 4;
        }
        th1 th1Var = item.f236971e;
        if (th1Var != null) {
            k4 k4Var = k4.f304092a;
            FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
            String str = (finderContact == null || (username = finderContact.getUsername()) == null) ? "" : username;
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            textView.setText(k4.G0(k4Var, str, (finderContact2 == null || (nickname = finderContact2.getNickname()) == null) ? "" : nickname, false, 4, null));
            c1 c1Var = c1.f372194a;
            Context context = textView4.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            textView4.setText((CharSequence) c1.c(c1Var, textView4, context, " ", th1Var.getList(11), new int[]{2, i18, 12, 9}, g2.f372234i, null, 0, null, null, TAVPlayer.VIDEO_PLAYER_HEIGHT, null).f319907d);
            if (k4Var.u(this.f220010e)) {
                String strT = k4Var.T(th1Var.getLong(15), i18);
                textView3.setVisibility(0);
                textView3.setText(holder.f20431e.getResources().getString(R.string.ln6, strT));
            } else {
                textView3.setVisibility(8);
            }
            textView2.setOnClickListener(new k(this, textView2, item, i16, th1Var));
        }
    }
}
