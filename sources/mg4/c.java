package mg4;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.b4;

/* loaded from: classes10.dex */
public abstract class c {
    public static void a(Context context, TextView textView) {
        nh5.a.g(null, (context == null || textView == null) ? false : true);
        b4 b4Var = new b4(context);
        b4Var.f170114d = new a(context);
        b4 b4Var2 = new b4(context);
        b4Var2.f170114d = new b(context);
        String string = context.getText(R.string.kwe).toString();
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(b4Var, 94, 115, 33);
        spannableString.setSpan(b4Var2, string.length() - 3, string.length(), 33);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
