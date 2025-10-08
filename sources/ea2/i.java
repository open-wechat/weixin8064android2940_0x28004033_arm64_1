package ea2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b32.g1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.j4;
import oe2.o1;
import oe2.p1;
import oe2.w;
import pp2.f5;
import pp2.la;
import wq4.th1;
import x90.x;

/* loaded from: classes3.dex */
public class i extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.amq;
    }

    @Override // c75.r
    /* renamed from: n */
    public void h(s0 holder, ga2.f item, int i16, int i17, boolean z16, List list) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        String username;
        FinderContact finderContact4;
        String nickname;
        FinderContact finderContact5;
        FinderContact finderContact6;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewFindViewById = holder.itemView.findViewById(R.id.f6n);
        boolean z17 = true;
        if (viewFindViewById != null) {
            if (i16 == holder.f20432f.getItemCount() - 1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicAnchorUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicAnchorUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicAnchorUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicAnchorUserConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f6l);
        String signature = null;
        th1 th1Var = item.f236964d;
        if (imageView != null) {
            p1 p1Var = p1.f319052a;
            p1Var.a().c(new w((th1Var == null || (finderContact6 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact6.getHeadUrl(), null, 2, null), imageView, p1Var.h(o1.f319029h));
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f6q);
        if (textView != null) {
            j4 j4Var = j4.f304079a;
            String str = "";
            if (th1Var == null || (finderContact5 = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact5.getUsername()) == null) {
                username = "";
            }
            if (th1Var != null && (finderContact4 = (FinderContact) th1Var.getCustom(0)) != null && (nickname = finderContact4.getNickname()) != null) {
                str = nickname;
            }
            textView.setText(j4Var.p(username, str, false));
        }
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.f6r);
        if (imageView2 != null) {
            ((f5) n0.c(f5.class)).getClass();
            la.a(g1.f11555a, imageView2, (th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact3.getAuthInfo(), 0, 4, null);
        }
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.f6u);
        if (textView2 != null) {
            String signature2 = (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getSignature();
            if (signature2 != null && signature2.length() != 0) {
                z17 = false;
            }
            if (z17) {
                textView2.setVisibility(8);
                return;
            }
            x xVar = (x) n0.c(x.class);
            if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                signature = finderContact.getSignature();
            }
            float textSize = textView2.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(a0.j(holder.f20431e, signature, textSize));
            textView2.setVisibility(0);
        }
    }
}
