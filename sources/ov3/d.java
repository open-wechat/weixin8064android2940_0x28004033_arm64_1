package ov3;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.smiley.w1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import pw3.l0;

/* loaded from: classes3.dex */
public final class d extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final uq3.c f322682d;

    /* renamed from: e, reason: collision with root package name */
    public final int f322683e;

    /* renamed from: f, reason: collision with root package name */
    public final int f322684f;

    /* renamed from: g, reason: collision with root package name */
    public final int f322685g;

    public d(uq3.c bulletInfo, int i16, int i17, int i18) {
        o.g(bulletInfo, "bulletInfo");
        this.f322682d = bulletInfo;
        this.f322683e = i16;
        this.f322684f = i17;
        this.f322685g = i18;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        long itemId = super.getItemId(i16);
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        return itemId;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        int i17 = i16 < this.f322682d.a() ? 0 : 1;
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        return i17;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        b holder = (b) h3Var;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        o.g(holder, "holder");
        uq3.c cVar = this.f322682d;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getBulletTextList", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
        List list = cVar.f374854a;
        SnsMethodCalculate.markEndTimeMs("getBulletTextList", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int iA = cVar.a();
        if (i16 >= iA && size != 0 && (i17 = (i16 - iA) % size) >= 0 && i17 < size) {
            w1 w1VarGa = w1.ga();
            holder.itemView.getContext();
            SpannableString spannableStringSa = w1VarGa.sa((CharSequence) arrayList.get(i17), true);
            SnsMethodCalculate.markStartTimeMs("getTextView", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter$ViewHolder");
            SnsMethodCalculate.markEndTimeMs("getTextView", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter$ViewHolder");
            TextView textView = holder.f322680d;
            if (textView != null) {
                textView.setText(spannableStringSa);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        View view;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        o.g(parent, "parent");
        Context context = parent.getContext();
        o.f(context, "getContext(...)");
        SnsMethodCalculate.markStartTimeMs("buildDanmuItemView", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        int i17 = this.f322685g;
        int i18 = this.f322683e;
        if (i16 == 0) {
            View view2 = new View(context);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i18, i18);
            marginLayoutParams.bottomMargin = i17;
            view2.setLayoutParams(marginLayoutParams);
            view = view2;
        } else {
            TextView textView = new TextView(context);
            uq3.c cVar = this.f322682d;
            cVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getBackgroundColor", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            int i19 = cVar.f374857d;
            SnsMethodCalculate.markEndTimeMs("getBackgroundColor", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            textView.setBackgroundColor(i19);
            SnsMethodCalculate.markStartTimeMs("getTextColor", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            int i26 = cVar.f374856c;
            SnsMethodCalculate.markEndTimeMs("getTextColor", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            textView.setTextColor(i26);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            SnsMethodCalculate.markStartTimeMs("getFontSize", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            int i27 = cVar.f374855b;
            SnsMethodCalculate.markEndTimeMs("getFontSize", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            textView.setTextSize(0, i27);
            Typeface typeface = textView.getTypeface();
            SnsMethodCalculate.markStartTimeMs("getFontWeight", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            int i28 = cVar.f374858e;
            SnsMethodCalculate.markEndTimeMs("getFontWeight", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            textView.setTypeface(typeface, i28);
            textView.setGravity(17);
            int iR = l0.r(6);
            textView.setPadding(iR, 0, iR, 0);
            textView.setClipToOutline(true);
            textView.setOutlineProvider(new c(this));
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, i18);
            marginLayoutParams2.bottomMargin = i17;
            textView.setLayoutParams(marginLayoutParams2);
            view = textView;
        }
        SnsMethodCalculate.markEndTimeMs("buildDanmuItemView", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        b bVar = new b(view);
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        return bVar;
    }
}
