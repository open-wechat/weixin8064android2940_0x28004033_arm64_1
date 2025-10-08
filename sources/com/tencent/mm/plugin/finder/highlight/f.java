package com.tencent.mm.plugin.finder.highlight;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.libpag.PAGFile;
import ph5.n0;
import wq4.v51;

/* loaded from: classes9.dex */
public final class f extends c75.r {

    /* renamed from: e */
    public final t f105595e;

    public f(t listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f105595e = listener;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e3i;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String str;
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.itemView.setOnClickListener(new e(this, item));
        TextView textView = (TextView) holder.n(R.id.syj);
        TextView textView2 = (TextView) holder.n(R.id.syi);
        ImageView imageView = (ImageView) holder.n(R.id.syk);
        MMPAGView mMPAGView = (MMPAGView) holder.n(R.id.sym);
        mMPAGView.o(true);
        View viewN = holder.n(R.id.syl);
        StringBuilder sb6 = new StringBuilder();
        v51 v51Var = item.f105592d;
        int integer = v51Var.getInteger(0);
        int i18 = integer / 3600;
        int i19 = (integer % 3600) / 60;
        int i26 = integer % 60;
        if (i18 > 0) {
            str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26)}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
        } else {
            str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i19), Integer.valueOf(i26)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        sb6.append(str);
        sb6.append(' ');
        sb6.append(v51Var.getString(2));
        textView.setText(sb6.toString());
        textView2.setText(v51Var.getString(3));
        oj.o0(textView.getPaint(), 0.8f);
        l lVar = (l) this.f105595e;
        lVar.getClass();
        n nVar = lVar.f105612a;
        int i27 = (nVar.f105616c.isEmpty() ^ true) && kotlin.jvm.internal.o.b(n0.g0(nVar.f105616c), item) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i27));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightConvert", "refreshContent", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/highlight/FinderLiveHighlight;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightConvert", "refreshContent", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/highlight/FinderLiveHighlight;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!kotlin.jvm.internal.o.b(nVar.f105619f, item)) {
            imageView.setVisibility(0);
            mMPAGView.setVisibility(8);
            mMPAGView.n();
            imageView.setImageResource(R.raw.finder_live_highlight_play_medium);
            imageView.setColorFilter(a3.a(R.color.abw));
            textView.setTextColor(a3.a(R.color.abw));
            return;
        }
        imageView.setVisibility(8);
        mMPAGView.setVisibility(0);
        boolean useRfx = mMPAGView.getUseRfx();
        Context context = holder.f20431e;
        if (useRfx) {
            if (mMPAGView.getRfxComposition() == null) {
                RfxPagFile rfxPagFileLoad = RfxPagFile.Load(context.getAssets(), "finder_feed_highlight_playing.pag");
                mMPAGView.setRepeatCount(0);
                mMPAGView.setComposition(rfxPagFileLoad);
            }
        } else if (mMPAGView.getComposition() == null) {
            PAGFile pAGFileLoad = PAGFile.Load(context.getAssets(), "finder_feed_highlight_playing.pag");
            mMPAGView.setRepeatCount(0);
            mMPAGView.setComposition(pAGFileLoad);
        }
        mMPAGView.g();
        textView.setTextColor(a3.a(R.color.Brand_100));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    public void k(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        MMPAGView mMPAGView = (MMPAGView) holder.n(R.id.sym);
        if (mMPAGView != null) {
            mMPAGView.n();
        }
    }

    @Override // c75.r
    public void l(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        MMPAGView mMPAGView = (MMPAGView) holder.n(R.id.sym);
        if (mMPAGView != null) {
            mMPAGView.n();
        }
    }
}
