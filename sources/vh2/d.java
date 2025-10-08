package vh2;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import d05.u;
import ei2.x;
import ei2.y;
import ei2.z;
import java.io.IOException;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ld2.n2;
import ld2.t2;
import oh5.f0;
import wq4.ar2;
import y45.n;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f381767d;

    /* renamed from: e */
    public final /* synthetic */ ar2 f381768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, ar2 ar2Var) {
        super(0);
        this.f381767d = hVar;
        this.f381768e = ar2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, IOException {
        int i16;
        int i17;
        u uVar = u.f207372a;
        h hVar = this.f381767d;
        x xVar = (x) uVar.b(hVar.f381776a).e(x.class);
        ar2 data = this.f381768e;
        if (xVar != null) {
            xVar.C3(data);
        }
        Activity activity = hVar.f381776a;
        x xVar2 = (x) uVar.b(activity).e(x.class);
        if (xVar2 != null) {
            xVar2.E3(data);
        }
        z zVar = (z) uVar.b(activity).e(z.class);
        if (zVar != null) {
            o.g(data, "data");
            TextView textView = zVar.f221605d;
            if (textView == null) {
                o.o("contentTitleTextView");
                throw null;
            }
            textView.setText(data.f395032e);
            oj.o0(textView.getPaint(), 0.8f);
            t2 t2Var = t2.f297801a;
            LinkedList main_title_color = data.f395033f;
            o.f(main_title_color, "main_title_color");
            t2.e(t2Var, textView, main_title_color, n2.f297721d, null, 4, null);
            TextView textView2 = zVar.f221606e;
            if (textView2 == null) {
                o.o("contentSubTitleTextView");
                throw null;
            }
            textView2.setText(data.f395034g);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str = data.f395036i;
            if (str == null) {
                str = "";
            }
            boolean z16 = str.length() == 0;
            LinkedList sub_title_color = data.f395035h;
            if (z16) {
                String str2 = data.f395034g;
                String strConcat = str2 == null ? "" : str2;
                StaticLayout staticLayout = new StaticLayout(strConcat, 0, strConcat.length(), textView2.getPaint(), zVar.f221609h, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                if (staticLayout.getLineCount() <= 2) {
                    i16 = 0;
                } else {
                    i16 = 0;
                    String strSubstring = strConcat.substring(0, staticLayout.getLineEnd(1));
                    o.f(strSubstring, "substring(...)");
                    strConcat = strSubstring.concat("...");
                }
                SpannableString spannableString = new SpannableString(strConcat);
                o.f(sub_title_color, "sub_title_color");
                spannableString.setSpan(new fi2.a(sub_title_color), i16, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            } else {
                Drawable drawableE = fv4.a.e(zVar.getContext().getResources(), R.raw.finder_live_theme_detail_arrow, 0.0f);
                drawableE.setBounds(0, 0, zVar.f221607f, zVar.f221608g);
                drawableE.setAlpha(127);
                n nVar = new n(drawableE, 1);
                String str3 = zVar.getContext().getResources().getString(R.string.dq5) + "  ";
                SpannableString spannableString2 = new SpannableString(str3);
                spannableString2.setSpan(nVar, str3.length() - 1, str3.length(), 33);
                spannableString2.setSpan(new y(zVar, str, drawableE), 0, str3.length(), 33);
                String str4 = data.f395034g;
                String strConcat2 = str4 == null ? "" : str4;
                String str5 = strConcat2 + ((Object) spannableString2);
                StaticLayout staticLayout2 = new StaticLayout(str5, 0, str5.length(), textView2.getPaint(), zVar.f221609h, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                StaticLayout staticLayout3 = new StaticLayout(strConcat2, 0, strConcat2.length(), textView2.getPaint(), zVar.f221609h, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                if (staticLayout2.getLineCount() <= 2) {
                    i17 = 0;
                } else if (staticLayout3.getLineCount() <= 2) {
                    i17 = 0;
                    String strSubstring2 = strConcat2.substring(0, strConcat2.length() - 1);
                    o.f(strSubstring2, "substring(...)");
                    strConcat2 = strSubstring2.concat("...");
                } else {
                    i17 = 0;
                    String strSubstring3 = strConcat2.substring(0, staticLayout3.getLineEnd(1) - spannableString2.length());
                    o.f(strSubstring3, "substring(...)");
                    strConcat2 = strSubstring3.concat("...");
                }
                SpannableString spannableString3 = new SpannableString(strConcat2);
                o.f(sub_title_color, "sub_title_color");
                spannableString3.setSpan(new fi2.a(sub_title_color), i17, spannableString3.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString3);
                spannableStringBuilder.append((CharSequence) spannableString2);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            textView2.setText(spannableStringBuilder);
        }
        return f0.f319900a;
    }
}
