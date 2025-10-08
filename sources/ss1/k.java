package ss1;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PBool;

@cv4.b
/* loaded from: classes9.dex */
public class k extends bv4.w implements ts1.r {
    public void aa(Context context, String str, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, long j16) {
        PBool pBool = new PBool();
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
        f0Var.g(R.string.gow);
        String string = context.getString(R.string.gou);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        if (j16 > 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.a49, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.czx)).setText(string);
            TextView textView = (TextView) viewInflate.findViewById(R.id.czw);
            StringBuilder sb6 = new StringBuilder(context.getString(R.string.bqg));
            int length = sb6.length();
            float f16 = j16;
            float f17 = f16 / 1.0737418E9f;
            String str2 = f17 >= 1.0f ? String.format("%.1fGB", Float.valueOf(f17)) : String.format("%.1fMB", Float.valueOf(f16 / 1048576.0f));
            sb6.append(str2);
            SpannableString spannableString = new SpannableString(sb6);
            Object obj = u3.j.f369215a;
            spannableString.setSpan(new ForegroundColorSpan(u3.f.a(context, R.color.f36036su)), length, str2.length() + length, 18);
            textView.setText(spannableString);
            aVar.L = viewInflate;
        } else {
            aVar.f198335s = string;
        }
        f0Var.f(R.string.gox);
        aVar.E = new a(this, onClickListener, pBool, str);
        f0Var.e(R.string.f46327so);
        aVar.F = new c(this, onClickListener2, pBool, str);
        aVar.A = true;
        aVar.G = new d(this, onCancelListener);
        f0Var.h();
        vs1.a.b(15, com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX, 1, 1, str, "", "");
    }
}
