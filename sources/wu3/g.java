package wu3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import nr3.s3;
import nr3.u4;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g extends c2 {

    /* renamed from: d */
    public final Context f417371d;

    /* renamed from: e */
    public final SnsInfo f417372e;

    /* renamed from: f */
    public final s f417373f;

    /* renamed from: g */
    public final m f417374g;

    /* renamed from: h */
    public final RecyclerView f417375h;

    /* renamed from: i */
    public b f417376i;

    /* renamed from: m */
    public boolean f417377m;

    /* renamed from: n */
    public final oh5.g f417378n;

    /* renamed from: o */
    public final View.OnClickListener f417379o;

    /* renamed from: p */
    public final View.OnClickListener f417380p;

    /* renamed from: q */
    public c f417381q;

    public g(Context mContext, SnsInfo mSnsInfo, s mItemSize, m mLookbookCardInfo, RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mSnsInfo, "mSnsInfo");
        kotlin.jvm.internal.o.g(mItemSize, "mItemSize");
        kotlin.jvm.internal.o.g(mLookbookCardInfo, "mLookbookCardInfo");
        this.f417371d = mContext;
        this.f417372e = mSnsInfo;
        this.f417373f = mItemSize;
        this.f417374g = mLookbookCardInfo;
        this.f417375h = recyclerView;
        this.f417378n = oh5.h.a(new f(this));
        this.f417379o = new d(this);
        this.f417380p = e.f417361d;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        int size = this.f417374g.c().size() + 1;
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        return j16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        if (i16 == getItemCount() - 1) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            return 2;
        }
        q qVarV = v(i16);
        if (qVarV != null && qVarV.c()) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            return 1;
        }
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        String str;
        boolean z16;
        boolean z17;
        boolean z18;
        String str2 = "onBindViewHolder";
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        b holder = (b) h3Var;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.hashCode();
        if (holder.getItemViewType() != 2) {
            q qVarV = v(i16);
            if (qVarV == null) {
                m2.e("AdLookbookLogic", "onBindViewHolder, itemInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            }
            SnsMethodCalculate.markStartTimeMs("getTitleContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
            SnsMethodCalculate.markEndTimeMs("getTitleContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
            View view = holder.f417348e;
            if (view != null) {
                m mVar = this.f417374g;
                mVar.getClass();
                SnsMethodCalculate.markStartTimeMs("isHideItemTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                boolean z19 = mVar.f417455e;
                SnsMethodCalculate.markEndTimeMs("isHideItemTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                int i17 = z19 ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookAdapter$ItemViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookAdapter$ItemViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markStartTimeMs("bindTitleAndIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            SnsMethodCalculate.markStartTimeMs("getTitleText", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
            SnsMethodCalculate.markEndTimeMs("getTitleText", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
            Context context = this.f417371d;
            TextView textView = holder.f417347d;
            if (textView != null) {
                SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
                String str3 = qVarV.f417465a;
                SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookItem");
                textView.setText(str3);
                int iB = is4.a.b(context, 12);
                int iB2 = is4.a.b(context, 4);
                AdClickActionInfo adClickActionInfoA = qVarV.a();
                Map map = s3.f313841a;
                SnsMethodCalculate.markStartTimeMs("isWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
                if (adClickActionInfoA == null) {
                    SnsMethodCalculate.markEndTimeMs("isWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
                    str = "onBindViewHolder";
                    z18 = false;
                } else {
                    str = "onBindViewHolder";
                    z18 = adClickActionInfoA.f152821b == 4 && !x8.K0(adClickActionInfoA.f152833h);
                    SnsMethodCalculate.markEndTimeMs("isWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
                }
                if (z18) {
                    SnsMethodCalculate.markStartTimeMs("getIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                    int i18 = holder.f417353m;
                    SnsMethodCalculate.markEndTimeMs("getIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                    if (i18 != 1) {
                        Drawable drawable = context.getResources().getDrawable(oj.C() ? R.raw.sns_ad_lookbook_weapp_dark_icon : R.raw.sns_ad_lookbook_weapp_light_icon);
                        if (drawable != null) {
                            drawable.setBounds(0, 0, iB, iB);
                        }
                        textView.setCompoundDrawables(drawable, null, null, null);
                        textView.setCompoundDrawablePadding(iB2);
                        z17 = true;
                        holder.j(1);
                    } else {
                        z17 = true;
                    }
                } else {
                    z17 = true;
                    if (u4.i(qVarV.a())) {
                        SnsMethodCalculate.markStartTimeMs("getIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                        int i19 = holder.f417353m;
                        SnsMethodCalculate.markEndTimeMs("getIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                        if (i19 != 2) {
                            Drawable drawable2 = context.getResources().getDrawable(oj.C() ? R.raw.sns_ad_lookbook_finder_dark_icon : R.raw.sns_ad_lookbook_finder_light_icon);
                            if (drawable2 != null) {
                                drawable2.setBounds(0, 0, iB, iB);
                            }
                            textView.setCompoundDrawables(drawable2, null, null, null);
                            textView.setCompoundDrawablePadding(iB2);
                            holder.j(2);
                        }
                    } else if (qu3.i0.a(qVarV.a())) {
                        SnsMethodCalculate.markStartTimeMs("getIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                        int i26 = holder.f417353m;
                        SnsMethodCalculate.markEndTimeMs("getIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                        if (i26 != 3) {
                            Drawable drawable3 = context.getResources().getDrawable(oj.C() ? R.raw.sns_ad_mini_shop_dark_icon : R.raw.sns_ad_mini_shop_icon);
                            z16 = false;
                            if (drawable3 != null) {
                                drawable3.setBounds(0, 0, iB, iB);
                            }
                            textView.setCompoundDrawables(drawable3, null, null, null);
                            textView.setCompoundDrawablePadding(iB2);
                            holder.j(3);
                        }
                    } else {
                        z16 = false;
                        textView.setCompoundDrawables(null, null, null, null);
                        textView.setCompoundDrawablePadding(0);
                        holder.j(0);
                    }
                }
                z16 = false;
            } else {
                str = "onBindViewHolder";
                z16 = false;
                z17 = true;
            }
            SnsMethodCalculate.markEndTimeMs("bindTitleAndIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            if (qVarV.b() != null) {
                q84 q84VarB = qVarV.b();
                kotlin.jvm.internal.o.d(q84VarB);
                or3.a.g(q84VarB);
            }
            if (holder.getItemViewType() == 0) {
                q84 q84VarB2 = qVarV.b();
                String str4 = q84VarB2 != null ? q84VarB2.f408104i : null;
                boolean z26 = (str4 == null || str4.length() == 0) ? z17 : z16;
                ImageView imageView = holder.f417349f;
                if (z26) {
                    SnsMethodCalculate.markStartTimeMs("getCoverImg", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                    SnsMethodCalculate.markEndTimeMs("getCoverImg", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                    if (imageView != null) {
                        imageView.setImageDrawable(null);
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("getCoverImg", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                    SnsMethodCalculate.markEndTimeMs("getCoverImg", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                    bv3.m.b(str4, imageView);
                }
            } else if (qVarV.b() != null) {
                q84 q84VarB3 = qVarV.b();
                SnsInfo snsInfo = this.f417372e;
                nr3.e0.b(snsInfo, q84VarB3);
                i1 i1VarNa = l4.Na();
                q84 q84VarB4 = qVarV.b();
                SnsMethodCalculate.markStartTimeMs("getCoverImg", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                SnsMethodCalculate.markEndTimeMs("getCoverImg", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
                ImageView imageView2 = holder.f417349f;
                int iHashCode = context.hashCode();
                w6 w6Var = w6.f183866l;
                w6Var.f183871b = snsInfo.getTimeLine().CreateTime;
                i1VarNa.n0(q84VarB4, imageView2, -1, iHashCode, w6Var);
            } else {
                m2.e("AdLookbookLogic", "media==null", null);
            }
        } else {
            str = "onBindViewHolder";
            x(this.f417377m);
        }
        str2 = str;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        View viewInflate;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 0) {
            viewInflate = layoutInflaterFrom.inflate(R.layout.cu5, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        } else if (i16 != 1) {
            viewInflate = layoutInflaterFrom.inflate(R.layout.cu8, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        } else {
            viewInflate = layoutInflaterFrom.inflate(R.layout.cu7, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        }
        viewInflate.hashCode();
        b bVar = new b(viewInflate, i16, this.f417373f);
        SnsMethodCalculate.markStartTimeMs("getTitleContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getTitleContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        View view = bVar.f417348e;
        if (view != null) {
            view.setOnClickListener(this.f417380p);
        }
        viewInflate.setOnClickListener(this.f417379o);
        if (i16 == 2) {
            this.f417376i = bVar;
            View view2 = bVar.itemView;
            if (view2 != null) {
                view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), w() > 0 ? w() + view2.getPaddingRight() : view2.getPaddingRight(), view2.getPaddingBottom());
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        return bVar;
    }

    public final q v(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        if (i16 >= 0) {
            m mVar = this.f417374g;
            if (i16 < mVar.c().size()) {
                q qVar = (q) mVar.c().get(i16);
                SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
                return qVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        return null;
    }

    public final int w() {
        SnsMethodCalculate.markStartTimeMs("getMTipLayoutExtraRightPadding", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        int iIntValue = ((Number) ((oh5.n) this.f417378n).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getMTipLayoutExtraRightPadding", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        return iIntValue;
    }

    public final void x(boolean z16) {
        String string;
        String string2;
        SnsMethodCalculate.markStartTimeMs("updateOverScrollState", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
        this.f417377m = z16;
        m2.j("AdLookbookLogic", "updateOverScrollState, isOverMinDistance=" + z16, null);
        b bVar = this.f417376i;
        if (bVar != null) {
            SnsMethodCalculate.markStartTimeMs("getSlideTipText", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
            SnsMethodCalculate.markEndTimeMs("getSlideTipText", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
            TextView textView = bVar.f417352i;
            if (textView != null) {
                boolean z17 = this.f417377m;
                Context context = this.f417371d;
                m mVar = this.f417374g;
                if (z17) {
                    mVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("getSlideJumpTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                    String str = mVar.f417452b;
                    SnsMethodCalculate.markEndTimeMs("getSlideJumpTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                    if (str == null || str.length() == 0) {
                        string2 = context.getString(R.string.ly5);
                    } else {
                        SnsMethodCalculate.markStartTimeMs("getSlideJumpTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                        String str2 = mVar.f417452b;
                        SnsMethodCalculate.markEndTimeMs("getSlideJumpTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                        string2 = str2;
                    }
                    textView.setText(string2);
                } else {
                    mVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("getSlideTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                    String str3 = mVar.f417451a;
                    SnsMethodCalculate.markEndTimeMs("getSlideTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                    if (str3 == null || str3.length() == 0) {
                        string = context.getString(R.string.j7x);
                    } else {
                        SnsMethodCalculate.markStartTimeMs("getSlideTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                        String str4 = mVar.f417451a;
                        SnsMethodCalculate.markEndTimeMs("getSlideTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                        string = str4;
                    }
                    textView.setText(string);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateOverScrollState", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
    }
}
