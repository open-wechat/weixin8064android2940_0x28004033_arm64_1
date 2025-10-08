package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes2.dex */
public final class gp extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f97894e;

    public gp(boolean z16) {
        this.f97894e = z16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderNearbyLiveFollowAllDividerConvert", "#init", null);
    }

    @Override // c75.r
    public int e() {
        return R.layout.b4f;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String string;
        int i18;
        com.tencent.mm.plugin.finder.feed.kr item = (com.tencent.mm.plugin.finder.feed.kr) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("FinderNearbyLiveFollowAllDividerConvert", "onBindViewHolder size:" + item.f101354f.size() + " continueAtTheEnd:" + item.f101352d.getBoolean(10), null);
        item.f101356h = i16;
        View viewFindViewById = holder.itemView.findViewById(R.id.k6_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        boolean z17 = this.f97894e;
        if (z17) {
            viewFindViewById.setBackground(viewFindViewById.getResources().getDrawable(R.drawable.ast));
        } else {
            viewFindViewById.setBackground(viewFindViewById.getResources().getDrawable(R.drawable.ass));
        }
        View viewFindViewById2 = holder.itemView.findViewById(R.id.k6b);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        if (z17) {
            textView.setTextColor(textView.getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView.setTextSize(0, is4.a.f(textView.getContext(), R.dimen.f37251xt));
        }
        View viewFindViewById3 = holder.itemView.findViewById(R.id.i_c);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        if (z17) {
            weImageView.setIconColor(weImageView.getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        String strValueOf = item.f101354f.size() > 0 ? String.valueOf(((BaseFinderFeed) item.f101354f.get(0)).getFeedObject().getNickNameSpan()) : "";
        boolean z18 = true;
        String strValueOf2 = item.f101354f.size() > 1 ? String.valueOf(((BaseFinderFeed) item.f101354f.get(1)).getFeedObject().getNickNameSpan()) : "";
        int integer = item.f101352d.getInteger(24);
        int size = item.f101354f.size();
        Context context = holder.f20431e;
        String string2 = size == 2 ? context.getResources().getString(R.string.h6p) : context.getResources().getString(R.string.h6o, Integer.valueOf(integer));
        kotlin.jvm.internal.o.d(string2);
        if (TextUtils.isEmpty(strValueOf) || TextUtils.isEmpty(strValueOf2)) {
            string = context.getResources().getString(R.string.h6q);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = strValueOf + '\u3001' + strValueOf2 + ' ' + string2;
        }
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.k6b);
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        if (!com.tencent.mm.ui.oj.y() && !com.tencent.mm.ui.oj.Q() && !com.tencent.mm.ui.oj.A()) {
            z18 = false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i19 = pgVarA.f196354a;
        if (!z18 && i19 > (i18 = pgVarA.f196355b)) {
            i19 = i18;
        }
        int dimensionPixelOffset = (i19 - textView2.getResources().getDimensionPixelOffset(R.dimen.f36518cz)) - textView2.getResources().getDimensionPixelOffset(R.dimen.f36535df);
        TextPaint paint = textView2.getPaint();
        float fMeasureText = paint.measureText(string);
        com.tencent.mm.sdk.platformtools.m2.j("FinderNearbyLiveFollowAllDividerConvert", "setTips before textShowWidth:" + dimensionPixelOffset + " textPaintWidth:" + fMeasureText + " nickname1:" + strValueOf + " nickname2:" + strValueOf2 + " dividerTips:" + string, null);
        float f16 = (float) dimensionPixelOffset;
        if (fMeasureText > f16) {
            if (strValueOf2.length() > 4) {
                String strSubstring = strValueOf2.substring(0, 4);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                strValueOf2 = strSubstring.concat("...");
            }
            string = strValueOf + '\u3001' + strValueOf2 + ' ' + string2;
        }
        float fMeasureText2 = paint.measureText(string);
        com.tencent.mm.sdk.platformtools.m2.j("FinderNearbyLiveFollowAllDividerConvert", "setTips after nickname1 textShowWidth:" + dimensionPixelOffset + " textPaintWidth:" + fMeasureText2 + " nickname1:" + strValueOf + " nickname2:" + strValueOf2 + " dividerTips:" + string, null);
        if (fMeasureText2 > f16) {
            if (strValueOf.length() > 4) {
                String strSubstring2 = strValueOf.substring(0, 4);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                strValueOf = strSubstring2.concat("...");
            }
            string = strValueOf + '\u3001' + strValueOf2 + ' ' + string2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderNearbyLiveFollowAllDividerConvert", "setTips after nickname2 textShowWidth:" + dimensionPixelOffset + " textPaintWidth:" + paint.measureText(string) + " nickname1:" + strValueOf + " nickname2:" + strValueOf2 + " dividerTips:" + string, null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        holder.q(R.id.k6b, string);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
