package y31;

import android.text.Html;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.autofill.URLSpanNoUnderline;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import wd1.g2;
import wq4.bb;

/* loaded from: classes8.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p5 f429011d;

    /* renamed from: e */
    public final /* synthetic */ int f429012e;

    /* renamed from: f */
    public final /* synthetic */ bb f429013f;

    /* renamed from: g */
    public final /* synthetic */ String f429014g;

    /* renamed from: h */
    public final /* synthetic */ y0 f429015h;

    public p0(y0 y0Var, p5 p5Var, int i16, bb bbVar, String str) {
        this.f429015h = y0Var;
        this.f429011d = p5Var;
        this.f429012e = i16;
        this.f429013f = bbVar;
        this.f429014g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f429015h;
        y0Var.getClass();
        p5 p5Var = this.f429011d;
        View viewInflate = ((LayoutInflater) p5Var.getF139119d().getSystemService("layout_inflater")).inflate(R.layout.ea, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.a9e);
        Button button = (Button) viewInflate.findViewById(R.id.a9d);
        Button button2 = (Button) viewInflate.findViewById(R.id.a9f);
        textView.setText(Html.fromHtml(this.f429014g));
        SpannableString spannableString = new SpannableString(textView.getText());
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spanStart, spanEnd, 0);
        }
        textView.setText(spannableString);
        textView.setMovementMethod(new r0(y0Var, p5Var));
        bb bbVar = this.f429013f;
        int i16 = this.f429012e;
        button.setOnClickListener(new s0(y0Var, bbVar, p5Var, i16));
        button2.setOnClickListener(new t0(y0Var, bbVar, p5Var, i16));
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "showAlertImplNew, show the new bottom dialog!", null);
        k1 k1Var = new k1(p5Var.getF139119d());
        y0Var.f429066g = k1Var;
        k1Var.setContentView(viewInflate);
        y0Var.f429066g.setCancelable(false);
        y0Var.f429066g.setCanceledOnTouchOutside(false);
        g2 g2VarS = p5Var.getRuntime().S();
        if (g2VarS != null) {
            ((wd1.c0) g2VarS).b(y0Var.f429066g);
        }
    }
}
