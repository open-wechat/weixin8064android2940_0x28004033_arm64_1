package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class nf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ag f127200d;

    public nf(ag agVar) {
        this.f127200d = agVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        TextPaint paint;
        ag agVar = this.f127200d;
        if (agVar.getActivity().isFinishing() || agVar.getActivity().isDestroyed()) {
            return;
        }
        View viewInflate = View.inflate(agVar.getContext(), R.layout.aco, null);
        tw4.d5 d5Var = agVar.f125749h;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        tw4.d5 d5Var2 = new tw4.d5(viewInflate);
        d5Var2.setAnimationStyle(R.style.f50339x2);
        agVar.f125749h = d5Var2;
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.g2p) : null;
        TextView textView2 = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.g2q) : null;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.g2n) : null;
        String string = agVar.getActivity().getResources().getString(R.string.cox);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        int iMeasureText = (textView2 == null || (paint = textView2.getPaint()) == null) ? 0 : (int) paint.measureText(string);
        String string2 = agVar.getActivity().getResources().getString(R.string.f47930f51, agVar.f125748g);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        if (textView != null) {
            int iB = (com.tencent.mm.ui.qg.a(agVar.getContext()).f196354a - is4.a.b(agVar.getContext(), 136)) - iMeasureText;
            if (iB <= 0) {
                agVar.f125749h = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", "showTipsBar error, availableWidth:" + iB, null);
                return;
            }
            TextPaint paint2 = textView.getPaint();
            kotlin.jvm.internal.o.f(paint2, "getPaint(...)");
            StaticLayout staticLayout = new StaticLayout(string2, 0, string2.length(), paint2, iB, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
            if (staticLayout.getLineCount() > 2) {
                String string3 = textView.getContext().getString(R.string.f47931f52);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                int iMeasureText2 = (int) textView.getPaint().measureText(string3);
                int lineEnd = staticLayout.getLineEnd(0);
                String strSubstring = string2.substring(0, lineEnd);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                int lineStart = staticLayout.getLineStart(1);
                String strSubstring2 = string2.substring(lineStart, string2.length());
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                int i16 = iB - iMeasureText2;
                if (i16 <= 0) {
                    agVar.f125749h = null;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", "showTipsBar error, leftAvailableWidth:" + i16, null);
                    return;
                }
                TextPaint paint3 = textView.getPaint();
                kotlin.jvm.internal.o.f(paint3, "getPaint(...)");
                int lineEnd2 = new StaticLayout(strSubstring2, 0, strSubstring2.length(), paint3, i16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true).getLineEnd(0);
                String strSubstring3 = strSubstring2.substring(0, lineEnd2);
                kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                SpannableString spannableString = new SpannableString(strSubstring + strSubstring3 + string3);
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", lineEnd + ' ' + lineStart + ' ' + lineEnd2 + " textLine0=" + strSubstring + " textLine1=" + strSubstring3 + " textStartFromLine1=" + strSubstring2, null);
                textView.setText(spannableString);
            } else {
                textView.setText(string2);
            }
        }
        if (textView2 != null) {
            textView2.setOnClickListener(new yf(agVar));
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new zf(agVar));
        }
        FinderItem finderItem = agVar.f125747f;
        String strT = ah0.v.t(finderItem != null ? finderItem.getExpectId() : 0L);
        kotlin.jvm.internal.o.d(viewInflate);
        agVar.C3(viewInflate, "guide_bubble", strT, agVar.f125748g, 32);
        if (textView2 != null) {
            agVar.C3(textView2, "guide_bubble_comment_button", strT, agVar.f125748g, 8);
        }
        if (viewFindViewById != null) {
            agVar.C3(viewFindViewById, "guide_bubble_close_button", strT, agVar.f125748g, 8);
        }
        tw4.d5 d5Var3 = agVar.f125749h;
        if (d5Var3 != null) {
            d5Var3.setWidth(-1);
        }
        tw4.d5 d5Var4 = agVar.f125749h;
        if (d5Var4 != null) {
            d5Var4.setHeight(-2);
        }
        int dimensionPixelSize = agVar.getContext().getResources().getDimensionPixelSize(R.dimen.f36467ab4);
        tw4.d5 d5Var5 = agVar.f125749h;
        if (d5Var5 != null) {
            d5Var5.showAtLocation(agVar.getContext().getWindow().getDecorView(), 80, 0, dimensionPixelSize);
        }
        agVar.D3(true);
    }
}
