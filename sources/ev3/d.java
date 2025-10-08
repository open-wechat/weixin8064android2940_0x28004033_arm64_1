package ev3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.List;

/* loaded from: classes4.dex */
public final class d extends c2 {

    /* renamed from: d */
    public final Context f224233d;

    /* renamed from: e */
    public final v f224234e;

    /* renamed from: f */
    public final RecyclerView f224235f;

    /* renamed from: g */
    public final int f224236g;

    /* renamed from: h */
    public b f224237h;

    /* renamed from: i */
    public final View.OnClickListener f224238i;

    public d(Context mContext, SnsInfo mSnsInfo, v mAdBrandTopicInfo, RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mSnsInfo, "mSnsInfo");
        kotlin.jvm.internal.o.g(mAdBrandTopicInfo, "mAdBrandTopicInfo");
        this.f224233d = mContext;
        this.f224234e = mAdBrandTopicInfo;
        this.f224235f = recyclerView;
        this.f224236g = i16;
        this.f224238i = new c(this);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        List listB = this.f224234e.b();
        int size = listB != null ? listB.size() : 0;
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        return j16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ImageView imageView;
        int i17;
        int i18;
        int i19;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        v vVar;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        a holder = (a) h3Var;
        v vVar2 = this.f224234e;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        kotlin.jvm.internal.o.g(holder, "holder");
        try {
            m2.j("AdBrandTopicAdapter", "onBindHolder, view.hash is " + holder.itemView.hashCode() + ", pos=" + i16, null);
        } catch (Throwable th6) {
            th = th6;
            str = "onBindViewHolder";
        }
        if (holder.getItemViewType() == 0) {
            b0 b0VarV = v(i16);
            if (b0VarV == null) {
                m2.e("AdBrandTopicAdapter", "onBindViewHolder, itemInfo is null", null);
                SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                str5 = "onBindViewHolder";
                str4 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                SnsMethodCalculate.markEndTimeMs(str5, str4);
            }
            boolean zC = oj.C();
            String strE = zC ? b0VarV.e() : b0VarV.d();
            String strB = zC ? b0VarV.b() : b0VarV.a();
            if (holder.getItemViewType() == 0) {
                try {
                    boolean zN0 = x8.N0(strE, strB);
                    imageView = holder.f224226f;
                    if (zN0) {
                        ImageView imageViewH = holder.h();
                        if (imageViewH != null) {
                            imageViewH.setImageDrawable(null);
                        }
                        try {
                            SnsMethodCalculate.markStartTimeMs("getBottomImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                            SnsMethodCalculate.markEndTimeMs("getBottomImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                            if (imageView != null) {
                                imageView.setImageDrawable(null);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            str = "onBindViewHolder";
                            str2 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                            str6 = "AdBrandTopicAdapter";
                            str3 = str6;
                            pw3.p.c(str3, th);
                            str5 = str;
                            str4 = str2;
                            SnsMethodCalculate.markEndTimeMs(str5, str4);
                            SnsMethodCalculate.markEndTimeMs(str5, str4);
                        }
                    } else {
                        bv3.m.b(strE, holder.h());
                        SnsMethodCalculate.markStartTimeMs("getBottomImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                        SnsMethodCalculate.markEndTimeMs("getBottomImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                        bv3.m.b(strB, imageView);
                    }
                    vVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("getContainerWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
                    i17 = vVar2.f224273a;
                    SnsMethodCalculate.markEndTimeMs("getContainerWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
                    SnsMethodCalculate.markStartTimeMs("getTopicWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                    i18 = b0VarV.f224228a;
                    SnsMethodCalculate.markEndTimeMs("getTopicWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                    SnsMethodCalculate.markStartTimeMs("getBottomImageWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                    i19 = b0VarV.f224230c;
                    SnsMethodCalculate.markEndTimeMs("getBottomImageWidth", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                } catch (Throwable th8) {
                    th = th8;
                    str = "onBindViewHolder";
                }
                if (i17 > 0 && i18 > 0 && i19 > 0) {
                    ImageView imageViewH2 = holder.h();
                    if (imageViewH2 != null) {
                        layoutParams = imageViewH2.getLayoutParams();
                        str = "onBindViewHolder";
                    } else {
                        str = "onBindViewHolder";
                        layoutParams = null;
                    }
                    try {
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            try {
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            } catch (Throwable th9) {
                                th = th9;
                                str2 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                                str3 = "AdBrandTopicAdapter";
                                pw3.p.c(str3, th);
                                str5 = str;
                                str4 = str2;
                                SnsMethodCalculate.markEndTimeMs(str5, str4);
                                SnsMethodCalculate.markEndTimeMs(str5, str4);
                            }
                        } else {
                            marginLayoutParams = null;
                        }
                        int i26 = this.f224236g;
                        if (marginLayoutParams != null) {
                            str2 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                            try {
                                int i27 = (i26 * i18) / i17;
                                marginLayoutParams.width = i27;
                                str6 = "AdBrandTopicAdapter";
                                try {
                                    SnsMethodCalculate.markStartTimeMs("getTopicHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                                    vVar = vVar2;
                                    int i28 = b0VarV.f224229b;
                                    SnsMethodCalculate.markEndTimeMs("getTopicHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                                    marginLayoutParams.height = (i27 * i28) / i18;
                                } catch (Throwable th10) {
                                    th = th10;
                                    str3 = str6;
                                    pw3.p.c(str3, th);
                                    str5 = str;
                                    str4 = str2;
                                    SnsMethodCalculate.markEndTimeMs(str5, str4);
                                    SnsMethodCalculate.markEndTimeMs(str5, str4);
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                str6 = "AdBrandTopicAdapter";
                                str3 = str6;
                                pw3.p.c(str3, th);
                                str5 = str;
                                str4 = str2;
                                SnsMethodCalculate.markEndTimeMs(str5, str4);
                                SnsMethodCalculate.markEndTimeMs(str5, str4);
                            }
                        } else {
                            str2 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                            vVar = vVar2;
                            str6 = "AdBrandTopicAdapter";
                        }
                        SnsMethodCalculate.markStartTimeMs("getBottomImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                        SnsMethodCalculate.markEndTimeMs("getBottomImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                        ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                        if (marginLayoutParams2 != null) {
                            int i29 = (i26 * i19) / i17;
                            marginLayoutParams2.width = i29;
                            SnsMethodCalculate.markStartTimeMs("getBottomImageHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                            int i36 = b0VarV.f224231d;
                            SnsMethodCalculate.markEndTimeMs("getBottomImageHeight", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
                            marginLayoutParams2.height = (i29 * i36) / i19;
                        }
                        ImageView imageViewH3 = holder.h();
                        MMRoundCornerImageView mMRoundCornerImageView = imageViewH3 instanceof MMRoundCornerImageView ? (MMRoundCornerImageView) imageViewH3 : null;
                        if (mMRoundCornerImageView != null) {
                            Context context = this.f224233d;
                            SnsMethodCalculate.markStartTimeMs("getContainerCornerRadius", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
                            int i37 = vVar.f224275c;
                            SnsMethodCalculate.markEndTimeMs("getContainerCornerRadius", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
                            mMRoundCornerImageView.setRadius(is4.a.b(context, i37));
                        }
                        SnsMethodCalculate.markStartTimeMs("getContainer", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                        SnsMethodCalculate.markEndTimeMs("getContainer", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
                        FrameLayout frameLayout = holder.f224224d;
                        if (frameLayout != null) {
                            frameLayout.requestLayout();
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        str2 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                        str6 = "AdBrandTopicAdapter";
                        str3 = str6;
                        pw3.p.c(str3, th);
                        str5 = str;
                        str4 = str2;
                        SnsMethodCalculate.markEndTimeMs(str5, str4);
                        SnsMethodCalculate.markEndTimeMs(str5, str4);
                    }
                    str5 = str;
                    str4 = str2;
                    SnsMethodCalculate.markEndTimeMs(str5, str4);
                }
            } else {
                str = "onBindViewHolder";
                str2 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
                str3 = "AdBrandTopicAdapter";
                try {
                    m2.e(str3, "onBindViewHolder, wrong view type", null);
                } catch (Throwable th13) {
                    th = th13;
                    pw3.p.c(str3, th);
                    str5 = str;
                    str4 = str2;
                    SnsMethodCalculate.markEndTimeMs(str5, str4);
                    SnsMethodCalculate.markEndTimeMs(str5, str4);
                }
                str5 = str;
                str4 = str2;
                SnsMethodCalculate.markEndTimeMs(str5, str4);
            }
            SnsMethodCalculate.markEndTimeMs(str5, str4);
        }
        str5 = "onBindViewHolder";
        str4 = "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter";
        SnsMethodCalculate.markEndTimeMs(str5, str4);
        SnsMethodCalculate.markEndTimeMs(str5, str4);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        a aVar;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        Context context = this.f224233d;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        kotlin.jvm.internal.o.g(parent, "parent");
        try {
            View viewInflate = i16 == 0 ? LayoutInflater.from(parent.getContext()).inflate(R.layout.ecv, parent, false) : new View(context);
            viewInflate.setOnClickListener(this.f224238i);
            m2.j("AdBrandTopicAdapter", "onCreateHolder, view.hash is " + viewInflate.hashCode(), null);
            aVar = new a(viewInflate, i16);
            SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        } catch (Throwable th6) {
            pw3.p.c("AdBrandTopicAdapter", th6);
            aVar = new a(new View(context), i16);
            SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        return aVar;
    }

    public final b0 v(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        List listB = this.f224234e.b();
        if (listB == null) {
            SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
            return null;
        }
        if (i16 < 0 || i16 >= listB.size()) {
            SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
            return null;
        }
        b0 b0Var = (b0) listB.get(i16);
        SnsMethodCalculate.markEndTimeMs("getItemData", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
        return b0Var;
    }
}
