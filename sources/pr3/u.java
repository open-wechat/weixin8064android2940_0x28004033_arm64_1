package pr3;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.util.HashMap;
import java.util.LinkedList;
import tw4.q8;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class u extends q8 {

    /* renamed from: g */
    public final Context f330373g;

    /* renamed from: h */
    public final mt3.y f330374h;

    /* renamed from: i */
    public final FrameLayout f330375i;

    /* renamed from: m */
    public final ct3.a f330376m;

    /* renamed from: n */
    public final LinkedList f330377n;

    /* renamed from: o */
    public final LinkedList f330378o;

    /* renamed from: p */
    public final HashMap f330379p;

    /* renamed from: q */
    public final LinkedList f330380q;

    /* renamed from: r */
    public final SparseArray f330381r;

    /* renamed from: s */
    public final oh5.g f330382s;

    public u(Context context, mt3.y yVar, FrameLayout frameLayout, ct3.a contentSizeAttr, LinkedList topMaterialSizeDataList, LinkedList fullScreenMaterialSizeDataList) {
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        kotlin.jvm.internal.o.g(topMaterialSizeDataList, "topMaterialSizeDataList");
        kotlin.jvm.internal.o.g(fullScreenMaterialSizeDataList, "fullScreenMaterialSizeDataList");
        this.f330373g = context;
        this.f330374h = yVar;
        this.f330375i = frameLayout;
        this.f330376m = contentSizeAttr;
        this.f330377n = topMaterialSizeDataList;
        this.f330378o = fullScreenMaterialSizeDataList;
        this.f330379p = new HashMap();
        this.f330380q = new LinkedList();
        this.f330381r = new SparseArray();
        this.f330382s = oh5.h.a(new t(this));
    }

    @Override // tw4.q8
    public MultiTouchImageView c(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        SnsMethodCalculate.markEndTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return null;
    }

    @Override // tw4.q8
    public /* bridge */ /* synthetic */ Object d(int i16, View view, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        View viewI = i(i16, view, viewGroup);
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return viewI;
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object itemView) {
        SnsMethodCalculate.markStartTimeMs("destroyItem", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View view = itemView instanceof View ? (View) itemView : null;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("destroyItem", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
            return;
        }
        this.f330380q.add(view);
        this.f330379p.remove(view);
        this.f330381r.remove(i16);
        bv3.y0.h(view);
        SnsMethodCalculate.markEndTimeMs("destroyItem", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
    }

    @Override // tw4.q8
    public View e(int i16) {
        SnsMethodCalculate.markStartTimeMs("getViewByPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        Object obj = this.f330381r.get(i16);
        View view = obj instanceof View ? (View) obj : null;
        SnsMethodCalculate.markEndTimeMs("getViewByPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return view;
    }

    @Override // tw4.q8
    public WxImageView f(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        SnsMethodCalculate.markEndTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        LinkedList linkedListF;
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        mt3.y yVar = this.f330374h;
        int size = (yVar == null || (linkedListF = yVar.f()) == null) ? 0 : linkedListF.size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return size;
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public int getItemPosition(Object item) {
        Integer num;
        SnsMethodCalculate.markStartTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        kotlin.jvm.internal.o.g(item, "item");
        HashMap map = this.f330379p;
        int iIntValue = -2;
        if (map.containsKey(item) && (num = (Integer) map.get(item)) != null) {
            iIntValue = num.intValue();
        }
        SnsMethodCalculate.markEndTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return iIntValue;
    }

    public View i(int i16, View view, ViewGroup viewGroup) {
        v vVar;
        View viewInflate;
        LinkedList linkedListF;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        mt3.y yVar = this.f330374h;
        q84 q84Var = (yVar == null || (linkedListF = yVar.f()) == null) ? null : (q84) linkedListF.get(i16);
        boolean z16 = q84Var != null && q84Var.f408100e == 2;
        Context context = this.f330373g;
        if (!z16) {
            View view2 = new View(context);
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
            return view2;
        }
        SnsMethodCalculate.markStartTimeMs("fillViewImage", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        if (view == null || view.getTag() == null) {
            vVar = new v();
            ImageView imageView = new ImageView(context);
            SnsMethodCalculate.markStartTimeMs("setImageView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$ViewHolder");
            vVar.f330387a = imageView;
            SnsMethodCalculate.markEndTimeMs("setImageView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$ViewHolder");
            ImageView imageViewA = vVar.a();
            if (imageViewA != null) {
                imageViewA.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            viewInflate = LayoutInflater.from(context).inflate(R.layout.wy, viewGroup, false);
            if (viewInflate != null) {
                viewInflate.setTag(vVar);
            }
        } else {
            Object tag = view.getTag();
            vVar = tag instanceof v ? (v) tag : null;
            viewInflate = view;
        }
        if (viewInflate == null) {
            viewInflate = new View(context);
            SnsMethodCalculate.markEndTimeMs("fillViewImage", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        } else {
            ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.fcs);
            FrameLayout frameLayout = this.f330375i;
            if (frameLayout != null) {
                ct3.b bVar = new ct3.b(0, 0, 0, 0, 15, null);
                a0 a0Var = m0.f330304s;
                s84 s84Var = q84Var.f408109p;
                a0Var.a(s84Var.f409681d, s84Var.f409682e, frameLayout.getLayoutParams().width, frameLayout.getLayoutParams().height, true, bVar);
                ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = bVar.d();
                    marginLayoutParams.height = bVar.a();
                    marginLayoutParams.leftMargin = bVar.b();
                    marginLayoutParams.topMargin = bVar.c();
                    marginLayoutParams.rightMargin = (frameLayout.getLayoutParams().width - bVar.d()) - bVar.b();
                    marginLayoutParams.bottomMargin = (frameLayout.getLayoutParams().height - bVar.a()) - bVar.c();
                }
            }
            or3.a.g(q84Var);
            if (pw3.l0.l0(iw1.c0.clicfg_sns_ad_half_screen_disable_use_mm_image_loader, 0) == 1) {
                bv3.z.h(q84Var.f408104i, vVar != null ? vVar.a() : null);
            } else {
                bv3.m.a(q84Var.f408104i, vVar != null ? vVar.a() : null);
            }
            bv3.y0.b(viewGroup2, vVar != null ? vVar.a() : null, 0);
            SnsMethodCalculate.markEndTimeMs("fillViewImage", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return viewInflate;
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        SnsMethodCalculate.markStartTimeMs("instantiateItem", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        kotlin.jvm.internal.o.g(container, "container");
        LinkedList linkedList = this.f330380q;
        View viewI = i(i16, linkedList.size() > 0 ? (View) linkedList.poll() : null, container);
        viewI.setOnClickListener(s.f330365d);
        this.f330379p.put(viewI, Integer.valueOf(i16));
        this.f330381r.put(i16, viewI);
        bv3.y0.b(container, viewI, 0);
        SnsMethodCalculate.markEndTimeMs("instantiateItem", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter");
        return viewI;
    }
}
