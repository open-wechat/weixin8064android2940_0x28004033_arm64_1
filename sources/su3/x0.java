package su3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public class x0 extends c2 implements View.OnClickListener {

    /* renamed from: d */
    public final RecyclerView f359199d;

    /* renamed from: e */
    public SnsInfo f359200e;

    /* renamed from: f */
    public final Context f359201f;

    /* renamed from: g */
    public List f359202g;

    /* renamed from: h */
    public vv3.i f359203h;

    /* renamed from: i */
    public vv3.h f359204i;

    /* renamed from: m */
    public final au3.n f359205m;

    /* renamed from: n */
    public int f359206n;

    /* renamed from: o */
    public int f359207o;

    /* renamed from: p */
    public boolean f359208p;

    /* renamed from: q */
    public boolean f359209q = false;

    public x0(RecyclerView recyclerView, SnsInfo snsInfo, au3.n nVar) {
        this.f359208p = false;
        if (recyclerView != null) {
            this.f359199d = recyclerView;
            this.f359201f = recyclerView.getContext();
        } else {
            this.f359201f = a3.f181960a;
        }
        this.f359205m = nVar;
        SnsMethodCalculate.markStartTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        if (snsInfo != null) {
            if (snsInfo.getAdXml() != null) {
                ADXml adXml = snsInfo.getAdXml();
                uq3.x0 x0Var = adXml.adSliderFullCardInfo;
                if (x0Var != null && !bv3.b0.b(x0Var.resInfoList)) {
                    this.f359200e = snsInfo;
                    this.f359202g = adXml.adSliderFullCardInfo.resInfoList;
                    if (uq3.w0.d(snsInfo)) {
                        this.f359208p = this.f359200e.getAdXml().adSliderFullCardInfo.f375057e.a();
                    }
                    SnsMethodCalculate.markEndTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                    return;
                }
                m2.s("SnsAd.SlideFullCardRecyclerViewAdapter", "the adSliderFullCardInfo or resource info list is null, initialize adapter failed!!!", null);
                SnsMethodCalculate.markEndTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                return;
            }
        }
        m2.s("SnsAd.SlideFullCardRecyclerViewAdapter", "the sns info is null, initialize adapter failed!", null);
        SnsMethodCalculate.markEndTimeMs("initializeAdapterData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    public static void v(x0 x0Var, ArrayList arrayList, float f16) {
        ViewGroup viewGroup;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        x0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setCardBottomBarLayoutAlpha", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        if (bv3.b0.b(arrayList)) {
            m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "setCardBottomBarLayoutAlpha, viewHolders is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("setCardBottomBarLayoutAlpha", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h3 h3Var = (h3) it.next();
                if ((h3Var instanceof y0) && (viewGroup = ((y0) h3Var).f359216i) != null) {
                    viewGroup.setAlpha(f16);
                }
            }
            SnsMethodCalculate.markEndTimeMs("setCardBottomBarLayoutAlpha", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(su3.y0 r22, uq3.u0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.x0.A(su3.y0, uq3.u0):void");
    }

    public void C(y0 y0Var, uq3.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("processCardContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        t0.g(y0Var.f359211d, u0Var.backBorderImage);
        t0.g(y0Var.f359213f, u0Var.frontBorderImage);
        if (u0Var.a()) {
            m2.j("SnsAd.SlideFullCardRecyclerViewAdapter", "the resInfo is sight", null);
            SnsMethodCalculate.markStartTimeMs("processSight", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            q84 q84Var = u0Var.f375038e;
            if (q84Var == null) {
                SnsMethodCalculate.markEndTimeMs("processSight", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            } else {
                or3.a.g(q84Var);
                nr3.e0.b(this.f359200e, u0Var.f375038e);
                i1 i1VarNa = l4.Na();
                q84 q84Var2 = u0Var.f375038e;
                ImageView imageView = y0Var.f359214g;
                int iHashCode = this.f359201f.hashCode();
                w6 w6Var = w6.f183866l;
                w6Var.f183871b = this.f359200e.getTimeLine().CreateTime;
                i1VarNa.n0(q84Var2, imageView, -1, iHashCode, w6Var);
                bv3.y0.o(y0Var.f359215h, true);
                SnsMethodCalculate.markEndTimeMs("processSight", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            }
        } else {
            String str = u0Var.f375038e.f408104i;
            m2.j("SnsAd.SlideFullCardRecyclerViewAdapter", "processCardContent, the resInfo is img, thumbUrl is " + str, null);
            if (!x8.K0(str)) {
                String strL = mx3.t0.l("adId", str);
                or3.a.d(str);
                ImageView imageView2 = y0Var.f359214g;
                imageView2.setTag(R.id.nae, str);
                if (com.tencent.mm.vfs.w6.k(strL)) {
                    qu3.c2.c(imageView2, strL, 0);
                } else {
                    qu3.c2.a(imageView2, str, 0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("processCardContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    public final void F(ImageView imageView, String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
        if (bitmapF == null) {
            m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "onDownloaded, bitmap == null", null);
            SnsMethodCalculate.markEndTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapF);
        y3.b.g(bitmapDrawable, this.f359201f.getResources().getColor(R.color.BW_100_Alpha_0_9));
        imageView.setImageDrawable(bitmapDrawable);
        bv3.y0.o(imageView, true);
        SnsMethodCalculate.markEndTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        List list = this.f359202g;
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            return 0;
        }
        int size = list.size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        return j16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        uq3.u0 u0VarY;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        y0 y0Var = (y0) h3Var;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        try {
            u0VarY = y(i16);
        } catch (Throwable unused) {
        }
        if (u0VarY != null && y0Var != null) {
            y0Var.h(i16);
            t0.b(y0Var, this.f359206n, this.f359207o);
            A(y0Var, u0VarY);
            C(y0Var, u0VarY);
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        }
        m2.s("SnsAd.SlideFullCardRecyclerViewAdapter", "the res info or recyclerView is null!!!!", null);
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv3.i iVar;
        RecyclerView recyclerView;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/SlideFullCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            iVar = this.f359203h;
            recyclerView = this.f359199d;
        } catch (Throwable unused) {
        }
        if (view == null || recyclerView == null || iVar == null) {
            m2.s("SnsAd.SlideFullCardRecyclerViewAdapter", "the recycler view or click listener is null!!!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/SlideFullCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        } else {
            if (view.getParent() != recyclerView) {
                m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "are you cray?!! the parent of the clicked view is not same as the input recycler view!!", null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/SlideFullCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                return;
            }
            h3 h3VarV0 = recyclerView.v0(view);
            if (h3VarV0 == null) {
                m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "I think the statement can't be reached, why?", null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/SlideFullCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            } else {
                iVar.b(recyclerView, view, h3VarV0.getAdapterPosition());
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/SlideFullCardRecyclerViewAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        y0 y0Var;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        try {
            viewGroup.getWidth();
            View viewF = bv3.y0.f(this.f359201f, R.layout.cqb, viewGroup, false);
            if (viewF != null) {
                viewF.setOnClickListener(this);
                y0Var = new y0(viewF, new w0(this));
                SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            } else {
                m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "the inflated view is null????", null);
                y0 y0Var2 = new y0(new View(viewGroup.getContext()), new w0(this));
                SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                y0Var = y0Var2;
            }
        } catch (Throwable unused) {
            m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "onCreateViewHolder failed????", null);
            y0Var = new y0(new View(a3.f181960a), new w0(this));
            SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        return y0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(h3 h3Var) {
        SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        y0 y0Var = (y0) h3Var;
        SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        super.onViewDetachedFromWindow(y0Var);
        try {
            y0Var.getAdapterPosition();
            bv3.y0.c(y0Var.f359215h);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    public void w(int i16) {
        SnsMethodCalculate.markStartTimeMs("calcItemMaterialSize", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        if (i16 <= 0) {
            m2.e("SnsAd.SlideFullCardRecyclerViewAdapter", "calcItemMaterialSize, adDisplayWidth <= 0", null);
            SnsMethodCalculate.markEndTimeMs("calcItemMaterialSize", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            return;
        }
        int iB = i16 - is4.a.b(this.f359201f, 40);
        this.f359206n = iB;
        double d16 = (iB * 3.0d) / 4.0d;
        this.f359207o = (int) Math.ceil(d16);
        m2.j("SnsAd.SlideFullCardRecyclerViewAdapter", "calcItemMaterialSize, mItemMaterialWidth is " + this.f359206n + ", realInnerItemHeight is " + d16 + ", mItemMaterialHeight is " + this.f359207o, null);
        SnsMethodCalculate.markEndTimeMs("calcItemMaterialSize", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    public void x(View view, SnsInfo snsInfo, int i16) {
        uq3.a1 a1Var;
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adSliderFullCardInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            return;
        }
        uq3.x0 x0Var = snsInfo.getAdXml().adSliderFullCardInfo;
        List<uq3.u0> list = x0Var.resInfoList;
        if (list == null || list.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            return;
        }
        uq3.u0 u0Var = x0Var.resInfoList.get(i16);
        if (u0Var == null || (a1Var = u0Var.buttonInfo) == null || (adClickActionInfo = a1Var.btnClickActionInfo) == null) {
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            return;
        }
        vv3.h hVar = this.f359204i;
        if (hVar != null) {
            hVar.a(view, i16);
        }
        int iA = x0Var.a(i16);
        au3.n nVar = this.f359205m;
        nVar.p(adClickActionInfo, snsInfo, iA);
        nVar.k(view);
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
    }

    public uq3.u0 y(int i16) {
        SnsMethodCalculate.markStartTimeMs("getResInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        try {
            List list = this.f359202g;
            if (list != null && i16 >= 0 && i16 < list.size()) {
                uq3.u0 u0Var = (uq3.u0) this.f359202g.get(i16);
                SnsMethodCalculate.markEndTimeMs("getResInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
                return u0Var;
            }
        } catch (Throwable th6) {
            m2.s("SnsAd.SlideFullCardRecyclerViewAdapter", "the getResInfo has something wrong " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getResInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
        return null;
    }
}
