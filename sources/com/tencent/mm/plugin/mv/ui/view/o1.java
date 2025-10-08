package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.eh4;
import wq4.gh4;
import wq4.hh4;

/* loaded from: classes7.dex */
public final class o1 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentView f143095e;

    public o1(MusicMvCommentView musicMvCommentView) {
        this.f143095e = musicMvCommentView;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c4q;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String str;
        eh4 eh4Var;
        hh4 hh4Var;
        eh4 eh4Var2;
        m1 item = (m1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        p1 p1Var = item.f143080d;
        String str2 = p1Var.f143102a.f399908f;
        TextView textView = (TextView) holder.n(R.id.c6f);
        gh4 gh4Var = p1Var.f143102a;
        boolean z17 = (gh4Var == null || (eh4Var2 = gh4Var.f399906d) == null || 1 != eh4Var2.f398203d) ? false : true;
        MusicMvCommentView musicMvCommentView = this.f143095e;
        if (z17) {
            String str3 = (gh4Var == null || (eh4Var = gh4Var.f399906d) == null || (hh4Var = eh4Var.f398204e) == null) ? null : hh4Var.f400797d;
            if (str3 != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = musicMvCommentView.getContext();
                ((w90.e) xVar).getClass();
                com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3));
                String str4 = str2 + '\uff1a';
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) str4).append((CharSequence) d0Var);
                int length = str4.length();
                if (length < 0) {
                    return;
                }
                spannableStringBuilder.setSpan(new ForegroundColorSpan(musicMvCommentView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5_MV)), 0, length, 33);
                if (textView != null) {
                    textView.setText(spannableStringBuilder);
                }
            }
        }
        View viewN = holder.n(R.id.d19);
        TextView textView2 = (TextView) holder.n(R.id.oxf);
        if (textView2 != null) {
            textView2.setOnClickListener(new n1(item, musicMvCommentView));
        }
        if (x8.K0(gh4Var != null ? gh4Var.f399916q : null)) {
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        if (viewN != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConverter", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (gh4Var == null || (str = gh4Var.f399916q) == null) {
            str = "";
        }
        kotlin.jvm.internal.o.d(textView2);
        String strValueOf = String.valueOf(musicMvCommentView.getContext().getResources().getString(R.string.h3l));
        String strConcat = str.concat("\u7684\u97f3\u4e50\u89c6\u9891");
        String str5 = strValueOf + ' ' + strConcat;
        int iM = wk5.n0.M(str5, strConcat, 0, false, 6, null);
        if (iM < 0) {
            return;
        }
        int length2 = strConcat.length() + iM;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str5);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7D90A9")), iM, length2, 18);
        textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(musicMvCommentView.getContext()));
        textView2.setClickable(true);
        textView2.setText(spannableStringBuilder2);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
