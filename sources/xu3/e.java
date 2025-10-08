package xu3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv3.b0;
import bv3.c0;
import bv3.y0;
import bv3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.List;
import uq3.g0;
import uq3.h0;
import vv3.i;
import wq4.q84;

/* loaded from: classes4.dex */
public class e extends c2 implements View.OnClickListener {

    /* renamed from: d */
    public final RecyclerView f427714d;

    /* renamed from: e */
    public List f427715e;

    /* renamed from: f */
    public SnsInfo f427716f;

    /* renamed from: g */
    public final Context f427717g;

    /* renamed from: h */
    public i f427718h;

    public e(RecyclerView recyclerView, SnsInfo snsInfo) {
        if (recyclerView != null) {
            this.f427714d = recyclerView;
            this.f427717g = recyclerView.getContext();
        } else {
            this.f427717g = a3.f181960a;
        }
        SnsMethodCalculate.markStartTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        if (snsInfo != null) {
            if (snsInfo.getAdXml() != null) {
                ADXml adXml = snsInfo.getAdXml();
                g0 g0Var = adXml.adFinderTopicInfo;
                if (g0Var != null && !b0.b(g0Var.f374913f)) {
                    this.f427716f = snsInfo;
                    this.f427715e = adXml.adFinderTopicInfo.f374913f;
                    SnsMethodCalculate.markEndTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
                    return;
                }
                m2.s("SnsAd.RecyclerViewAdapter", "the adFinderTopicInfo or resource info list is null, initialize adapter failed!!!", null);
                SnsMethodCalculate.markEndTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
                return;
            }
        }
        m2.s("SnsAd.RecyclerViewAdapter", "the sns info is null, initialize adapter failed!", null);
        SnsMethodCalculate.markEndTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        List list = this.f427715e;
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            return 0;
        }
        int size = ((ArrayList) list).size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        return j16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h0 h0VarV;
        RecyclerView recyclerView;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        f fVar = (f) h3Var;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        try {
            h0VarV = v(i16);
            recyclerView = this.f427714d;
        } catch (Throwable unused) {
        }
        if (h0VarV != null && recyclerView != null && fVar != null) {
            int width = recyclerView.getWidth();
            SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardSubItemViewHolder");
            y0.m(fVar.f427723h);
            y0.m(fVar.f427720e);
            SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardSubItemViewHolder");
            y(fVar, h0VarV, width);
            w(fVar, h0VarV, width);
            x(fVar, h0VarV);
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        }
        m2.s("SnsAd.RecyclerViewAdapter", "the res info or recyclerView is null!!!!", null);
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i iVar;
        RecyclerView recyclerView;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/topic/TopicCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            iVar = this.f427718h;
            recyclerView = this.f427714d;
        } catch (Throwable unused) {
        }
        if (view == null || recyclerView == null || iVar == null) {
            m2.s("SnsAd.RecyclerViewAdapter", "the recycler view or click listener is null!!!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/topic/TopicCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        } else {
            if (view.getParent() != recyclerView) {
                m2.e("SnsAd.RecyclerViewAdapter", "are you cray?!! the parent of the clicked view is not same as the input recycler view!!", null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/topic/TopicCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
                return;
            }
            h3 h3VarV0 = recyclerView.v0(view);
            if (h3VarV0 == null) {
                m2.e("SnsAd.RecyclerViewAdapter", "I think the statement can't be reached, why?", null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/topic/TopicCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            } else {
                iVar.b(recyclerView, view, h3VarV0.getAdapterPosition());
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/topic/TopicCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        f fVar;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        Context context = this.f427717g;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        try {
            viewGroup.getWidth();
            View viewF = y0.f(context, R.layout.cov, viewGroup, false);
            int iB = is4.a.b(context, 8);
            if (viewF instanceof RoundedCornerFrameLayout) {
                float f16 = iB;
                ((RoundedCornerFrameLayout) viewF).b(f16, f16, 0.0f, 0.0f);
            }
            if (viewF != null) {
                viewF.setOnClickListener(this);
                fVar = new f(viewF);
                SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            } else {
                m2.e("SnsAd.RecyclerViewAdapter", "the inflated view is null????", null);
                f fVar2 = new f(new View(viewGroup.getContext()));
                SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
                fVar = fVar2;
            }
        } catch (Throwable unused) {
            m2.e("SnsAd.RecyclerViewAdapter", "onCreateViewHolder failed????", null);
            fVar = new f(new View(a3.f181960a));
            SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        return fVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(h3 h3Var) {
        SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        f fVar = (f) h3Var;
        SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        super.onViewDetachedFromWindow(fVar);
        try {
            fVar.getAdapterPosition();
            y0.c(fVar.f427720e);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
    }

    public h0 v(int i16) {
        SnsMethodCalculate.markStartTimeMs("getResInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        try {
            List list = this.f427715e;
            if (list != null && i16 >= 0 && i16 < ((ArrayList) list).size()) {
                h0 h0Var = (h0) ((ArrayList) this.f427715e).get(i16);
                SnsMethodCalculate.markEndTimeMs("getResInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
                return h0Var;
            }
        } catch (Throwable th6) {
            m2.s("SnsAd.RecyclerViewAdapter", "the getResInfo has something wrong " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getResInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        return null;
    }

    public void w(f fVar, h0 h0Var, int i16) {
        GradientDrawable gradientDrawable;
        SnsMethodCalculate.markStartTimeMs("processBottomBar", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        float fA = y0.a(fVar.f427725m, h0Var.f374925c);
        Context context = this.f427717g;
        y0.k(fVar.f427725m, h0Var.f374925c);
        TextView textView = fVar.f427726n;
        y0.j(textView, (int) (((i16 - is4.a.b(context, 76)) - fA) + 0.5f));
        y0.k(textView, h0Var.f374926d);
        float fB = is4.a.b(context, 100);
        float f16 = h0Var.f374928f;
        if (f16 <= 0.0f) {
            f16 = 0.8f;
        }
        int iA = c0.a(h0Var.f374927e, -352965);
        SnsMethodCalculate.markStartTimeMs("setRoundBackground", "com.tencent.mm.plugin.sns.ad.utils.ViewUtils");
        ViewGroup viewGroup = fVar.f427724i;
        if (viewGroup == null) {
            SnsMethodCalculate.markEndTimeMs("setRoundBackground", "com.tencent.mm.plugin.sns.ad.utils.ViewUtils");
        } else {
            try {
                Drawable background = viewGroup.getBackground();
                if (background instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) background;
                    gradientDrawable.mutate();
                } else {
                    gradientDrawable = new GradientDrawable();
                }
                gradientDrawable.setShape(0);
                gradientDrawable.setAlpha((int) ((f16 * 255.0f) + 0.5f));
                gradientDrawable.setColor(iA);
                gradientDrawable.setCornerRadius(fB);
                viewGroup.setBackground(gradientDrawable);
            } catch (Throwable unused) {
                m2.s("ViewUtils", "setRoundBackground error.", null);
            }
            SnsMethodCalculate.markEndTimeMs("setRoundBackground", "com.tencent.mm.plugin.sns.ad.utils.ViewUtils");
        }
        SnsMethodCalculate.markEndTimeMs("processBottomBar", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
    }

    public void x(f fVar, h0 h0Var) {
        SnsMethodCalculate.markStartTimeMs("processCardContent", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        if (h0Var.a()) {
            m2.j("SnsAd.RecyclerViewAdapter", "the resInfo is sight", null);
            SnsMethodCalculate.markStartTimeMs("processSight", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            i1 i1VarNa = l4.Na();
            q84 q84Var = h0Var.f374931i;
            ImageView imageView = fVar.f427719d;
            int iHashCode = this.f427717g.hashCode();
            w6 w6Var = w6.f183866l;
            w6Var.f183871b = this.f427716f.getTimeLine().CreateTime;
            i1VarNa.n0(q84Var, imageView, -1, iHashCode, w6Var);
            y0.o(fVar.f427720e, true);
            SnsMethodCalculate.markEndTimeMs("processSight", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        } else {
            z.d(h0Var.f374931i.f408104i, fVar.f427719d, 3);
        }
        SnsMethodCalculate.markEndTimeMs("processCardContent", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
    }

    public void y(f fVar, h0 h0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("processTopBar", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
        z.d(h0Var.f374923a, fVar.f427721f, 1);
        String str = h0Var.f374924b;
        TextView textView = fVar.f427722g;
        y0.k(textView, str);
        y0.j(textView, (int) (((i16 - is4.a.b(this.f427717g, 80)) - y0.a(textView, h0Var.f374929g)) + 0.5f));
        boolean zIsEmpty = TextUtils.isEmpty(h0Var.f374929g);
        TextView textView2 = fVar.f427723h;
        if (zIsEmpty) {
            y0.o(textView2, false);
        } else {
            y0.o(textView2, true);
            y0.k(textView2, h0Var.f374929g);
        }
        SnsMethodCalculate.markEndTimeMs("processTopBar", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
    }
}
