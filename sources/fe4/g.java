package fe4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wk5.m;
import wk5.n0;
import wk5.u;

/* loaded from: classes.dex */
public final class g extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f228421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(1);
        this.f228421d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.pyg);
        TextView textView2 = (TextView) it.findViewById(R.id.pyh);
        TextView textView3 = (TextView) it.findViewById(R.id.pye);
        h hVar = this.f228421d;
        String string = hVar.getContext().getString(R.string.lgl, textView.getText(), textView3.getText());
        o.f(string, "getString(...)");
        CharSequence text = textView2.getText();
        o.f(text, "getText(...)");
        List listB0 = n0.b0(text, new String[]{" "}, false, 0, 6, null);
        if (!listB0.isEmpty()) {
            string = string + ' ' + ((String) listB0.get(0));
        }
        Pattern patternCompile = Pattern.compile("(\\d{1,2}):(\\d{2})");
        o.f(patternCompile, "compile(...)");
        CharSequence text2 = textView2.getText();
        o.f(text2, "getText(...)");
        Matcher matcher = patternCompile.matcher(text2);
        o.f(matcher, "matcher(...)");
        m mVarA = u.a(matcher, 0, text2);
        if (mVarA == null) {
            return string;
        }
        wk5.q qVar = (wk5.q) mVarA;
        String string2 = hVar.getContext().getString(R.string.lgk, (String) qVar.a().get(1), (String) qVar.a().get(2));
        o.f(string2, "getString(...)");
        return string + ' ' + string2;
    }
}
