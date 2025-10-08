package gq;

import android.content.Context;
import android.content.res.Resources;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class e1 extends c2 {

    /* renamed from: d */
    public final dq.h f255191d;

    /* renamed from: e */
    public final ArrayList f255192e;

    /* renamed from: f */
    public b1 f255193f;

    /* renamed from: g */
    public int f255194g;

    /* renamed from: h */
    public String f255195h;

    public e1(dq.h config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f255191d = config;
        this.f255192e = new ArrayList();
        this.f255194g = -1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f255192e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        dq.y0 y0VarV = v(i16);
        kotlin.jvm.internal.o.d(y0VarV);
        return y0VarV.f215414a.f215390a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        c1 viewHolder = (c1) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Context context = viewHolder.itemView.getContext();
        Resources resources = context.getResources();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.f3, typedValue, true);
        int color = resources.getColor(typedValue.resourceId);
        viewHolder.itemView.setSelected(this.f255194g == i16);
        dq.y0 y0VarV = v(i16);
        ImageView imageView = viewHolder.f255181d;
        if (y0VarV == null) {
            imageView.setVisibility(8);
            imageView.setTag("");
            m2.j("MicroMsg.emoji.SmileyPanel.SmileyTabAdapter", "emoji group info is null. position:%d", Integer.valueOf(i16));
            return;
        }
        imageView.setVisibility(0);
        ImageView imageView2 = viewHolder.f255182e;
        imageView2.setVisibility(8);
        int i17 = y0VarV.f215414a.f215390a;
        if (i17 == 2) {
            lq.v.a(imageView, R.raw.emoticonstore_manager_icon, color);
            imageView.setContentDescription(context.getString(R.string.iql));
            return;
        }
        if (i17 == 3) {
            if ((x8.O(qy1.d.g().j("clicfg_emoji_search_switch", "1", false, true), 1) > 0) && a3.q()) {
                lq.v.a(imageView, R.raw.icons_outlined_search, color);
            } else {
                lq.v.a(imageView, R.raw.emoticonstore_add_icon, color);
            }
            imageView.setContentDescription(context.getString(R.string.c0t));
            if (vs4.c.a()) {
                viewHolder.itemView.setOnLongClickListener(d1.f255188d);
                return;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                return;
            }
        }
        dq.y0 y0VarV2 = v(i16);
        if (y0VarV2 == null) {
            return;
        }
        SparseArray sparseArray = dq.c0.f215315a;
        dq.r rVar = y0VarV2.f215414a;
        String groupId = rVar.c();
        kotlin.jvm.internal.o.g(groupId, "groupId");
        if (((dq.a0) dq.c0.f215316b.get(groupId)) == null) {
            if (kotlin.jvm.internal.o.b("smiley", rVar.c())) {
                lq.v.a(imageView, R.raw.emoticonstore_emoji_icon, color);
                imageView.setContentDescription(context.getString(R.string.buq));
                return;
            }
            if (kotlin.jvm.internal.o.b("custom", rVar.c())) {
                lq.v.a(imageView, R.raw.emoticonstore_custom_icon, color);
                imageView.setContentDescription(context.getString(R.string.c0s));
                return;
            }
            if (kotlin.jvm.internal.o.b("17", rVar.c())) {
                imageView.setImageResource(R.drawable.bhv);
                imageView.setContentDescription(context.getString(R.string.c00));
                return;
            }
            if (kotlin.jvm.internal.o.b("capture", rVar.c())) {
                lq.v.a(imageView, R.raw.emoticonstore_capture_icon, color);
                imageView.setContentDescription(context.getString(R.string.c0r));
                if (((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().w()) {
                    int i18 = this.f255191d.f215337a;
                    int i19 = ChatFooterPanel.f179466e;
                    if (i18 == 1) {
                        imageView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (rVar instanceof dq.t) {
                up.e.f374648a.a(new up.a(((dq.t) rVar).f215395b)).c(imageView);
            } else {
                gj0.c cVarA = fj0.e.f229622b.a(rVar.d());
                ij0.f fVar = new ij0.f();
                fVar.f270468b = true;
                cVarA.f247284c = fVar.a();
                ((gj0.b) cVarA).c(imageView);
            }
            String strE = rVar.e();
            if (x8.K0(strE)) {
                imageView.setContentDescription(context.getString(R.string.bzu));
                return;
            }
            imageView.setContentDescription(context.getString(R.string.by3) + strE);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.co_, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c1(this, viewInflate);
    }

    public final dq.y0 v(int i16) {
        ArrayList arrayList = this.f255192e;
        if (arrayList.isEmpty() || arrayList.size() < i16 || i16 < 0) {
            return null;
        }
        return (dq.y0) arrayList.get(i16);
    }

    public final void w(int i16) {
        dq.r rVar;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyTabAdapter", "setSelection: %s", Integer.valueOf(i16));
        int i17 = this.f255194g;
        if (i17 != i16) {
            notifyItemChanged(i17);
            this.f255194g = i16;
            dq.y0 y0VarV = v(i16);
            this.f255195h = (y0VarV == null || (rVar = y0VarV.f215414a) == null) ? null : rVar.c();
            notifyItemChanged(this.f255194g);
        }
    }
}
