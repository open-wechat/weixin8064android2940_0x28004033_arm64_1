package x54;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.c2;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.textstatus.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import d05.z;
import ja0.k0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;
import ph5.n0;
import s44.f1;
import s44.m0;
import s44.p0;
import s44.r1;
import s54.u;

/* loaded from: classes10.dex */
public final class h extends r {

    /* renamed from: e, reason: collision with root package name */
    public final m0 f420887e;

    /* renamed from: f, reason: collision with root package name */
    public final String f420888f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f420889g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f420890h;

    public h(m0 m0Var, String str, ArrayList likeList, Context context) {
        o.g(likeList, "likeList");
        o.g(context, "context");
        this.f420887e = m0Var;
        this.f420888f = str;
        this.f420889g = likeList;
        this.f420890h = context;
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        ViewGroup.LayoutParams layoutParams;
        o.g(recyclerView, "recyclerView");
        o.g(convertView, "convertView");
        if (recyclerView.getWidth() != 0 && (layoutParams = convertView.getLayoutParams()) != null) {
            convertView.setLayoutParams(layoutParams);
        }
        return new s0(convertView);
    }

    @Override // c75.r
    public int e() {
        return R.layout.cyo;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        d item = (d) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        holder.toString();
        Objects.toString(list);
        Object obj = holder.f20434h;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.ui.StatusCardView");
        e3 e3Var = (e3) obj;
        e3Var.f163929m.setTag(R.id.nwq, Integer.valueOf(i16));
        View view = e3Var.f163929m;
        ImageView imageView = (ImageView) view.findViewById(R.id.ovl);
        b64.f fVar = item.f420878d;
        if (imageView != null) {
            Object tag = imageView.getTag(R.id.rrh);
            String strF = u.f352096a.f(fVar);
            if (!o.b(tag, "") && !o.b(strF, tag)) {
                imageView.setImageBitmap(null);
            }
            imageView.hashCode();
            Objects.toString(tag);
        }
        View viewFindViewById = view.findViewById(R.id.hmt);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/model/feed/CardFeedItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/textstatus/model/feed/CardFeedItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/model/feed/CardFeedItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/textstatus/model/feed/CardFeedItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String field_UserName = fVar.field_UserName;
        o.f(field_UserName, "field_UserName");
        p0.g3(e3Var, field_UserName, item.f420878d, null, 4, null);
        boolean zH = r1.h();
        Context context = holder.f20431e;
        if (zH) {
            StringBuilder sb6 = new StringBuilder("userName = ");
            sb6.append(fVar.field_UserName);
            sb6.append(", like list = ");
            ArrayList arrayList2 = this.f420889g;
            sb6.append(arrayList2);
            m2.j("MicroMsg.TextStatus.CardFeedItemConvert", sb6.toString(), null);
            if (!tf1.a.a().equals(fVar.field_UserName)) {
                boolean zM = n0.M(arrayList2, fVar.field_StatusID);
                ImageView imageView2 = e3Var.f163947w;
                if (zM) {
                    if (imageView2 != null) {
                        Drawable drawableI = is4.a.i(context, R.raw.icon_filled_awesome_status);
                        gk.f(drawableI, is4.a.d(context, R.color.Red_100));
                        imageView2.setImageDrawable(drawableI);
                    }
                    if (imageView2 != null) {
                        imageView2.setTag(Boolean.TRUE);
                    }
                    Context context2 = this.f420890h;
                    o.g(context2, "context");
                    z zVar = z.f207384a;
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    HashMap map = ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) context2).a(TextStatusCardFeedUIC.class)).f163839p;
                    String field_StatusID = fVar.field_StatusID;
                    o.f(field_StatusID, "field_StatusID");
                    map.put(field_StatusID, Boolean.TRUE);
                } else {
                    if (imageView2 != null) {
                        Drawable drawableI2 = is4.a.i(context, R.raw.icon_filled_awesome_status);
                        gk.f(drawableI2, is4.a.d(context, R.color.f35393an));
                        imageView2.setImageDrawable(drawableI2);
                    }
                    if (imageView2 != null) {
                        imageView2.setTag(Boolean.FALSE);
                    }
                }
            }
        }
        View view2 = holder.itemView;
        o.e(view2, "null cannot be cast to non-null type android.widget.RelativeLayout");
        e3Var.f163944u1 = new e(this, item, holder, (RelativeLayout) view2);
        o.f(context, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        f1 f1Var;
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        recyclerView.toString();
        holder.toString();
        View view = holder.itemView;
        o.e(view, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) view;
        String str = this.f420888f;
        boolean z16 = false;
        if (o.b(str, "SCENE_HISTORY_FEED")) {
            f1Var = new f1();
            f1Var.d(true);
            f1Var.e(true);
            f1Var.r(true);
            f1Var.i(false);
            f1Var.f351826g = 9;
            f1Var.f351823d |= 32;
            f1Var.s(true);
            f1Var.c(false);
            f1Var.h(false);
            f1Var.b(true);
            f1Var.f(false);
            f1Var.g(true);
            f1Var.o(true);
            f1Var.f351824e = true;
            f1Var.f351825f = true;
            f1Var.m(true);
            f1Var.p(true);
            f1Var.f351823d = f1Var.f351823d | 524288 | 4194304;
            f1Var.l(true);
        } else if (o.b(str, "SCENE_DIALOG")) {
            f1Var = new f1();
            f1Var.r(true);
            f1Var.o(true);
            SimpleDateFormat simpleDateFormat = r1.f351856a;
            f1Var.s(true);
            f1Var.l(true);
            f1Var.f351823d = 2097152 | f1Var.f351823d;
        } else if (o.b(str, "SCENE_MULTIPLE_DIALOG")) {
            f1Var = new f1();
            f1Var.r(true);
            f1Var.o(true);
            SimpleDateFormat simpleDateFormat2 = r1.f351856a;
            f1Var.s(true);
            f1Var.f(false);
            f1Var.h(false);
            f1Var.f351826g = 3;
            f1Var.g(true);
            f1Var.l(true);
            f1Var.f351823d = 2097152 | f1Var.f351823d;
        } else if (o.b(str, "SCENE_CONTACT_PROFILE")) {
            f1Var = f1.a(4, true, false);
        } else if (o.b(str, "SCENE_MORE_TAB")) {
            f1Var = f1.a(5, false, true);
        } else {
            f1Var = new f1();
            f1Var.d(true);
            f1Var.e(true);
            f1Var.r(true);
            f1Var.i(false);
            f1Var.f351826g = 8;
            f1Var.f351823d |= 32;
            f1Var.s(true);
            f1Var.c(false);
            f1Var.h(false);
            f1Var.b(true);
            f1Var.f(false);
            f1Var.g(true);
            f1Var.o(true);
            SimpleDateFormat simpleDateFormat3 = r1.f351856a;
            f1Var.j(true);
            f1Var.p(true);
            f1Var.l(true);
            f1Var.f351823d |= 1024;
        }
        k0 k0Var = (k0) bv4.n0.c(k0.class);
        Context context = recyclerView.getContext();
        ((ia0.f1) k0Var).getClass();
        o.g(context, "context");
        e3 c2Var = f1Var.k(TPMediaCodecProfileLevel.HEVCMainTierLevel62) ? new c2(context, f1Var) : new e3(context, f1Var);
        View view2 = c2Var.f163929m;
        relativeLayout.addView(view2, 0);
        holder.f20434h = c2Var;
        holder.hashCode();
        c2Var.hashCode();
        boolean zB = o.b(str, "SCENE_DEFAULT");
        Context context2 = holder.f20431e;
        if (zB || o.b(str, "SCENE_MULTIPLE_DIALOG") || o.b(str, "SCENE_MORE_TAB") || o.b(str, "SCENE_CONTACT_PROFILE")) {
            o.f(context2, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j64.m mVar = (j64.m) zVar.a((AppCompatActivity) context2).a(j64.m.class);
            if (mVar != null && ((Boolean) ((oh5.n) mVar.f277684d).getValue()).booleanValue()) {
                z16 = true;
            }
            if (z16) {
                view2.setOnTouchListener(new f(holder, c2Var));
            }
        } else if (o.b(str, "SCENE_HISTORY_FEED")) {
            view2.setOnTouchListener(new g(holder, c2Var));
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).width = -1;
        o.f(context2, "getContext(...)");
        z zVar2 = z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @Override // c75.r
    public void l(s0 holder) {
        o.g(holder, "holder");
        holder.toString();
    }
}
