package w60;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import oh5.n;
import tw4.g3;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f389117b;

    /* renamed from: a, reason: collision with root package name */
    public static final e f389116a = new e();

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f389118c = oh5.h.a(a.f389111d);

    public final void a(Context context, di5.a block) {
        o.g(context, "context");
        o.g(block, "block");
        if (f389117b) {
            block.invoke();
            return;
        }
        oh5.g gVar = f389118c;
        if (((r4) ((n) gVar).getValue()).getBoolean("key_show_tips", false)) {
            f389117b = true;
            block.invoke();
            return;
        }
        f389117b = true;
        ((r4) ((n) gVar).getValue()).putBoolean("key_show_tips", true);
        g3 g3Var = new g3(context);
        g3Var.Q.setVisibility(8);
        g3Var.S.setVisibility(8);
        b bVar = new b(g3Var, block);
        Button button = g3Var.N;
        button.setOnClickListener(bVar);
        g3Var.P.setOnClickListener(new c(g3Var));
        String string = context.getString(R.string.med);
        o.f(string, "getString(...)");
        String string2 = context.getString(R.string.oaf);
        TextView textView = g3Var.L;
        textView.setText(string2);
        textView.setVisibility(0);
        button.setText(context.getString(R.string.f46329sq));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context.getString(R.string.o1q, string));
        spannableStringBuilder.setSpan(new d(context), spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 33);
        TextView textView2 = g3Var.M;
        textView2.setVisibility(0);
        textView2.setGravity(8388611);
        textView2.setText(spannableStringBuilder);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setTextSize(14.0f);
        g3Var.A();
    }
}
