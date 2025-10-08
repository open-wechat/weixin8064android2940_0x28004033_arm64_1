package jo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import ja0.k0;
import tq4.lf;
import tw4.e1;

/* loaded from: classes9.dex */
public class s implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281553a = 0;

    static {
        so4.b.b(new s(), "//version");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(String.format("[ver  ] %s %08X\n", a0.b(context, lf.f366626g, true), Integer.valueOf(lf.f366626g)));
        sb6.append(z.a());
        sb6.append(String.format("[cid  ] %d\n", Integer.valueOf(a0.f181947b)));
        sb6.append(String.format("[s.ver] %d\n", Integer.valueOf(o1.a(0))));
        Integer numValueOf = Integer.valueOf(o1.a(1));
        ((g94.m) ((h94.v) n0.c(h94.v.class))).getClass();
        f1 f1Var = WebView.f204177m;
        sb6.append(String.format("[l.ver] %d %s\n", numValueOf, f1.WV_KIND_PINUS));
        sb6.append(String.format("[w.ver] %d\n", Integer.valueOf(o1.a(3))));
        sb6.append(String.format("[b.ver] %d\n", Integer.valueOf(o1.a(2))));
        ((ia0.f1) ((k0) n0.c(k0.class))).getClass();
        sb6.append(String.format("[ts.ver] %d\n", Long.valueOf(p64.i.a().o())));
        sb6.append(String.format("[r.ver] %s\n", z.f182622g));
        TextView textView = new TextView(context);
        textView.setText(sb6);
        textView.setGravity(19);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        e1.p(context, null, textView, null);
        return true;
    }
}
