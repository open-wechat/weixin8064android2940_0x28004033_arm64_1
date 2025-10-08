package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class r8 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final t8 f194211e;

    public r8(t8 t8Var) {
        this.f194211e = t8Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.ccj;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        v8 v8Var;
        View view;
        ImageView imageView;
        int i18;
        u8 item = (u8) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ou7);
        ImageView imageView2 = (ImageView) holder.n(R.id.a9o);
        ImageView imageView3 = (ImageView) holder.n(R.id.sen);
        CheckBox checkBox = (CheckBox) holder.n(R.id.mht);
        View viewN = holder.n(R.id.ttt);
        Button button = (Button) holder.n(R.id.tts);
        v8 v8Var2 = item.f194260d;
        String str = v8Var2.f194270a;
        String str2 = v8Var2.f194271b;
        WeImageView weImageView = (WeImageView) holder.n(R.id.f40302sj1);
        if (i17 == 1) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (v8Var2.f194273d) {
                View view2 = holder.itemView;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                layoutParams.height = 0;
                layoutParams.width = 0;
            } else {
                View view3 = holder.itemView;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                checkBox.setVisibility(8);
                textView.setVisibility(8);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (v8Var2.f194274e) {
                    imageView2.setVisibility(8);
                    button.setVisibility(0);
                    button.setOnClickListener(new o8(this));
                    button.setTextSize(1, 14 * Math.min(1.125f, is4.a.q(holder.itemView.getContext())));
                } else {
                    imageView2.setVisibility(0);
                    button.setVisibility(8);
                    imageView2.setImageResource(R.drawable.f37761g9);
                }
                layoutParams.height = -2;
                layoutParams.width = -2;
            }
            holder.itemView.setLayoutParams(layoutParams);
            return;
        }
        textView.setText(str2);
        if (com.tencent.mm.storage.d3.d4(str)) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            imageView = imageView3;
            i18 = 0;
            v8Var = v8Var2;
            view = viewN;
            ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ra(com.tencent.mm.sdk.platformtools.a3.f181960a, textView, str2, d3VarN.V0(), d3VarN.O0(), (int) textView.getTextSize());
        } else {
            v8Var = v8Var2;
            view = viewN;
            imageView = imageView3;
            i18 = 0;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView2, str);
        if (nt0.b2.P(str)) {
            Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.raw.open_im_main_logo);
            kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
            drawable.setBounds(i18, i18, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).aa(textView, str, is4.a.h(holder.f20431e, R.dimen.f36509cq));
        v8 v8Var3 = v8Var;
        checkBox.setVisibility((!v8Var3.f194273d || v8Var3.f194274e) ? 8 : i18);
        checkBox.setChecked(v8Var3.f194272c);
        if (checkBox.isChecked() && js4.d.b() && oj.C()) {
            checkBox.setBackgroundResource(R.raw.checkbox_selected_filled_dark);
        }
        int i19 = v8Var3.f194274e ? i18 : 8;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(Integer.valueOf(i19));
        Collections.reverse(arrayList4);
        ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = view;
        view4.setVisibility(((Integer) arrayList4.get(i18)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/contact/RecentForwardConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/contact/RecentForwardItemConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setOnClickListener(new p8(this, i16, item));
        bw.j jVar = (bw.j) ((bw.g1) bv4.n0.c(bw.g1.class));
        String str3 = v8Var3.f194270a;
        if (jVar.ga(str3)) {
            weImageView.setVisibility(i18);
        } else {
            weImageView.setVisibility(8);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentForwardConverter", "onBindViewHolder: displayName :" + v8Var3.f194271b + "  contactUserName:" + str3 + " isSelected:" + v8Var3.f194272c + ' ', null);
        holder.itemView.setOnTouchListener(new q8(imageView));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
