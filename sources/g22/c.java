package g22;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b32.g1;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import j42.a1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.w;
import pp2.f5;
import pp2.la;
import wq4.ab2;
import wq4.sn2;

/* loaded from: classes2.dex */
public final class c extends r {
    @Override // c75.r
    public int e() {
        return R.layout.adq;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        View viewFindViewById;
        d22.a item = (d22.a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        sn2 sn2Var = item.f207606d;
        FinderContact finderContact = (FinderContact) sn2Var.getCustom(0);
        if (finderContact == null) {
            return;
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.jy5);
        if (textView != null) {
            textView.setText(finderContact.getNickname());
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f42392jy2);
        if (imageView != null) {
            String headUrl = finderContact.getHeadUrl();
            if (!(headUrl == null || headUrl.length() == 0)) {
                p1 p1Var = p1.f319052a;
                p1Var.a().c(new w(headUrl, null, 2, null), imageView, p1Var.h(o1.f319029h));
            }
        }
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.f42391jy1);
        if (imageView2 != null) {
            FinderAuthInfo finderAuthInfoE = b32.d.e(b32.d.b(finderContact, false));
            if (finderAuthInfoE == null) {
                finderAuthInfoE = finderContact.getAuthInfo();
            }
            ((f5) n0.c(f5.class)).getClass();
            la.a(g1.f11555a, imageView2, finderAuthInfoE, 0, 4, null);
        }
        ab2 ab2Var = (ab2) sn2Var.getCustom(3);
        int integer = ab2Var != null ? ab2Var.getInteger(0) : 0;
        a1.w((TextView) holder.itemView.findViewById(R.id.f42393jy3), R.string.f47824eq2, integer, 0, false, 12, null);
        ab2 ab2Var2 = (ab2) sn2Var.getCustom(3);
        int integer2 = ab2Var2 != null ? ab2Var2.getInteger(1) : 0;
        a1.w((TextView) holder.itemView.findViewById(R.id.f42394jy4), R.string.f47826eq4, integer2, 0, false, 12, null);
        if ((integer == 0 || integer2 == 0) && (viewFindViewById = holder.itemView.findViewById(R.id.jy6)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/data/FinderContactData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/data/FinderContactData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = holder.itemView.findViewById(R.id.f42390jy0);
        if (sn2Var.getInteger(1) != 1) {
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/data/FinderContactData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/data/FinderContactData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/data/FinderContactData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/data/FinderContactData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String username = finderContact.getUsername();
        if (username == null || username.length() == 0) {
            holder.itemView.setOnClickListener(new a(holder, item));
        } else {
            holder.itemView.setOnClickListener(new b(holder, username));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
