package fd;

import android.content.Context;
import android.view.View;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: i */
    public static final String f227824i = "wagame://" + w9.a(R.string.fyj) + "/WAGameVConsole.html";

    /* renamed from: a */
    public final y f227825a;

    /* renamed from: b */
    public final c0 f227826b;

    /* renamed from: c */
    public final Context f227827c;

    /* renamed from: e */
    public View f227829e;

    /* renamed from: f */
    public LinkedList f227830f;

    /* renamed from: h */
    public final MagicBrush f227832h;

    /* renamed from: d */
    public boolean f227828d = false;

    /* renamed from: g */
    public boolean f227831g = false;

    public e(y yVar, MagicBrush magicBrush, Context context, c0 c0Var) {
        this.f227826b = c0Var;
        this.f227825a = yVar;
        this.f227827c = context;
        this.f227832h = magicBrush;
        yVar.oe(context);
        yVar.j4().a(true);
        com.tencent.mm.plugin.appbrand.widget.b0 b0Var = new com.tencent.mm.plugin.appbrand.widget.b0(context);
        this.f227829e = b0Var;
        b0Var.setOnClickListener(new a(this));
        yVar.gg(new b(this));
        yVar.loadUrl(f227824i);
        yVar.h(100000.0f);
        yVar.setVisibility(8);
    }

    public final int a() {
        return ((int) (this.f227832h.f30029m.find(0).getWidth() * this.f227827c.getResources().getDisplayMetrics().density)) + 1;
    }

    public final void b(String str) {
        this.f227825a.H0("console._log('" + w2.a(str) + "')");
    }
}
