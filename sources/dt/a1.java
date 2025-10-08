package dt;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.ad;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class a1 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        xn4.h hVar = item.f348870e;
        String input = hVar.getString(hVar.f329097d + 1);
        TextView textView = (TextView) containerView.findViewById(R.id.tr9);
        if (textView == null) {
            return;
        }
        rs.f fVar = this.f215885e;
        String strT = fVar.t();
        if (input instanceof String) {
            Pattern patternCompile = Pattern.compile(APLogFileUtil.SEPARATOR_LINE);
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            kotlin.jvm.internal.o.g(input, "input");
            String strReplaceAll = patternCompile.matcher(input).replaceAll("\n");
            kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
            Pattern patternCompile2 = Pattern.compile("\r");
            kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
            input = patternCompile2.matcher(strReplaceAll).replaceAll("\n");
            kotlin.jvm.internal.o.f(input, "replaceAll(...)");
        }
        String string = new SpannableString(input).toString();
        int iA = vt0.d.a(strT);
        Bundle bundleA = com.tencent.mm.pluginsdk.ui.span.j1.f180777f.a(iA);
        bundleA.putInt("key_wxa_short_link_launch_chat_type", iA);
        bundleA.putString("geta8key_username", strT);
        bundleA.putInt("KMsgType", 1);
        bundleA.putString("msgUsername", fVar.r());
        Long lS = fVar.s();
        bundleA.putString("serverMsgID", lS != null ? lS.toString() : null);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textView.getContext();
        int textSize = (int) textView.getTextSize();
        x90.r rVar = x90.x.f421566i1;
        ((w90.e) xVar).getClass();
        SpannableString spannableStringS = com.tencent.mm.pluginsdk.ui.span.a0.s(context, string, textSize, 1, bundleA, null, 4, rVar, true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringS);
        textView.setOnLongClickListener(new y0(spannableStringS, this));
        textView.setOnTouchListener(new z0());
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.h hVar = item.f348870e;
        String string = hVar.getString(hVar.f329097d + 1);
        Intent intent = new Intent();
        intent.putExtra("key_chat_from", context.getClass().getName());
        intent.putExtra("key_chat_text", string);
        intent.putExtra("key_chat_preview_hide_toolbar", true);
        oq4.l.u(context, ".ui.chatting.TextPreviewUI", intent, null);
        tw4.f.h(context);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ad.b(containerView.getContext()).inflate(R.layout.eab, (ViewGroup) containerView, true);
    }
}
