package s12;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import lq1.v;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oh5.l;
import ph5.c1;
import q12.b;
import w90.e;
import wq4.b84;
import wq4.ze5;
import x90.x;

/* loaded from: classes2.dex */
public final class a extends r {

    /* renamed from: e, reason: collision with root package name */
    public final ze5 f351433e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f351434f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f351435g;

    /* renamed from: h, reason: collision with root package name */
    public View f351436h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f351437i;

    public a(ze5 requestContactReq) {
        o.g(requestContactReq, "requestContactReq");
        this.f351433e = requestContactReq;
    }

    @Override // c75.r
    public int e() {
        return R.layout.adg;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        n12.a item = (n12.a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        View viewFindViewById = holder.itemView.findViewById(R.id.f39129d7);
        o.f(viewFindViewById, "findViewById(...)");
        this.f351434f = (ImageView) viewFindViewById;
        View viewFindViewById2 = holder.itemView.findViewById(R.id.f39144dm);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f351435g = (TextView) viewFindViewById2;
        View viewFindViewById3 = holder.itemView.findViewById(R.id.f39126d4);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f351436h = viewFindViewById3;
        View viewFindViewById4 = holder.itemView.findViewById(R.id.f39125d3);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f351437i = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = holder.itemView.findViewById(R.id.f39139dh);
        b bVar = item.f308193d;
        String str = bVar.field_username;
        boolean z17 = str == null || str.length() == 0;
        Context context = holder.f20431e;
        if (!z17) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById5, arrayList.toArray(), "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.f351435g;
            if (textView == null) {
                o.o("nameTv");
                throw null;
            }
            x xVar = (x) n0.c(x.class);
            String str2 = bVar.field_nickname;
            ((e) xVar).getClass();
            textView.setText(a0.i(context, str2));
            b84 b84Var = (b84) bVar.D0().getCustom(27);
            if (b84Var != null) {
                b84Var.getString(0);
            }
            ImageView imageView = this.f351434f;
            if (imageView == null) {
                o.o("avatarIv");
                throw null;
            }
            if (!x8.K0(bVar.field_avatarUrl)) {
                p1 p1Var = p1.f319052a;
                p1Var.a().c(new w(bVar.field_avatarUrl, null, 2, null), imageView, p1Var.h(o1.f319029h));
            }
            ImageView imageView2 = this.f351434f;
            if (imageView2 == null) {
                o.o("avatarIv");
                throw null;
            }
            imageView2.setVisibility(0);
            View view = this.f351436h;
            if (view == null) {
                o.o("addLayout");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int color = context.getResources().getColor(R.color.FG_0);
            TextView textView2 = this.f351435g;
            if (textView2 == null) {
                o.o("nameTv");
                throw null;
            }
            textView2.setTextColor(color);
            View itemView = holder.itemView;
            o.f(itemView, "itemView");
            lq1.a.c(itemView);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView3 = this.f351435g;
        if (textView3 == null) {
            o.o("nameTv");
            throw null;
        }
        textView3.setText(context.getResources().getString(R.string.f47178ci0));
        ImageView imageView3 = this.f351434f;
        if (imageView3 == null) {
            o.o("avatarIv");
            throw null;
        }
        imageView3.setVisibility(8);
        View view2 = this.f351436h;
        if (view2 == null) {
            o.o("addLayout");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/account/convert/FinderAccountConvertForNewLife", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/account/api/convert/model/FinderAccountData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (item.f308196g) {
            TextView textView4 = this.f351435g;
            if (textView4 == null) {
                o.o("nameTv");
                throw null;
            }
            textView4.setTextColor(context.getResources().getColor(R.color.FG_0));
            WeImageView weImageView = this.f351437i;
            if (weImageView == null) {
                o.o("addIv");
                throw null;
            }
            weImageView.setIconColor(context.getResources().getColor(R.color.FG_0));
        } else {
            TextView textView5 = this.f351435g;
            if (textView5 == null) {
                o.o("nameTv");
                throw null;
            }
            textView5.setTextColor(context.getResources().getColor(R.color.FG_2));
            WeImageView weImageView2 = this.f351437i;
            if (weImageView2 == null) {
                o.o("addIv");
                throw null;
            }
            weImageView2.setIconColor(context.getResources().getColor(R.color.FG_2));
        }
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.xd(holder.itemView, 40, 3, false);
        aVar.pe(holder.itemView, "create_finder_account_button");
        View view3 = holder.itemView;
        ze5 ze5Var = this.f351433e;
        aVar.Xd(view3, c1.j(new l("enter_source", Integer.valueOf(ze5Var.getInteger(0))), new l("source_feedid", ah0.v.t(ze5Var.getLong(1))), new l("my_finder_username", "")));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
