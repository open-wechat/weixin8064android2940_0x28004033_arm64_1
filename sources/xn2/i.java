package xn2;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import nt0.t1;
import nt0.x1;
import p53.u0;
import qt1.r;

/* loaded from: classes7.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f425472a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f425473b;

    /* renamed from: c, reason: collision with root package name */
    public g0 f425474c;

    /* renamed from: d, reason: collision with root package name */
    public String f425475d = null;

    /* renamed from: e, reason: collision with root package name */
    public DialogInterface.OnDismissListener f425476e;

    public i(Context context) {
        this.f425472a = context;
        f0 f0Var = new f0(context);
        this.f425473b = f0Var;
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.A = false;
        aVar.B = false;
        aVar.f198331o = new h(this);
    }

    public i a(com.tencent.mm.ui.widget.dialog.g gVar) {
        g0 g0VarA = this.f425473b.a();
        this.f425474c = g0VarA;
        DialogInterface.OnDismissListener onDismissListener = this.f425476e;
        if (onDismissListener != null) {
            g0VarA.setOnDismissListener(onDismissListener);
        }
        g0 g0Var = this.f425474c;
        String string = this.f425475d;
        boolean zK0 = x8.K0(string);
        Context context = this.f425472a;
        if (zK0 || string.length() == 0) {
            string = context.getResources().getString(R.string.f46914bb3);
        }
        if (!x8.K0(null)) {
            throw null;
        }
        String string2 = context.getResources().getString(R.string.f46319sg);
        g0Var.x(string, true, new f(g0Var, gVar));
        g0Var.u(string2, true, new g(g0Var, gVar));
        return this;
    }

    public i b(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        f0 f0Var = this.f425473b;
        f0Var.f198396b.f198322f = zBooleanValue;
        if (bool.booleanValue()) {
            f0Var.f198396b.f198320d = this.f425472a.getString(R.string.f46911bb0);
        }
        return this;
    }

    public i c(Object obj) {
        f0 f0Var = this.f425473b;
        if (obj != null) {
            List<String> listP1 = obj instanceof String ? x8.P1(((String) obj).split(",")) : obj instanceof List ? (List) obj : null;
            if (!x8.L0(listP1)) {
                int size = listP1.size();
                Context context = this.f425472a;
                if (size == 1) {
                    String str = (String) listP1.get(0);
                    is4.a.b(context, (int) (is4.a.q(context) * 20.0f));
                    SpannableString spannableStringDa = ((nt1.b) ((r) n0.c(r.class))).da(context, context.getString(R.string.i27).toString());
                    com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
                    aVar.f198315a = spannableStringDa;
                    aVar.S = 3;
                    ((o53.a) ((u0) n0.c(u0.class))).getClass();
                    String strC = x1.c(str);
                    is4.a.b(context, (int) (is4.a.q(context) * 14.0f));
                    if (d3.E4(str)) {
                        ((t1) ((ao1.e) n0.c(ao1.e.class))).getClass();
                        SpannableString spannableStringDa2 = ((nt1.b) ((r) n0.c(r.class))).da(context, (strC + context.getString(R.string.ifs, Integer.valueOf(s1.o(str)))).toString());
                        View viewInflate = ad.b(context).inflate(R.layout.a48, (ViewGroup) null);
                        GridView gridView = (GridView) viewInflate.findViewById(R.id.bgk);
                        ArrayList arrayList = new ArrayList();
                        ((t1) ((ao1.e) n0.c(ao1.e.class))).getClass();
                        List listM = s1.m(str);
                        f0Var.c(str, spannableStringDa2, Boolean.TRUE, new a(viewInflate, arrayList, str, listM), new b());
                        d dVar = new d(f0Var, context, str);
                        com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var.f198396b;
                        aVar2.f198329m = dVar;
                        gridView.setAdapter((ListAdapter) new m(context, listM, arrayList));
                        gridView.setSelector(new ColorDrawable(context.getResources().getColor(R.color.a9e)));
                        if (listM != null) {
                            if (((LinkedList) listM).size() > 16) {
                                gridView.setLayoutParams(new LinearLayout.LayoutParams(-1, is4.a.h(context, R.dimen.f36450ba)));
                                gridView.setPadding(is4.a.h(context, R.dimen.f36447b7), 0, is4.a.h(context, R.dimen.f36447b7), 0);
                            } else {
                                gridView.setPadding(0, 0, 0, is4.a.h(context, R.dimen.f36444b4));
                            }
                        }
                        aVar2.N = viewInflate;
                    } else {
                        f0Var.c(str, ((nt1.b) ((r) n0.c(r.class))).da(context, strC.toString()), Boolean.FALSE, null, new e());
                    }
                } else {
                    View viewInflate2 = View.inflate(context, R.layout.a09, null);
                    int i16 = 0;
                    for (String str2 : listP1) {
                        if (i16 <= 8 && viewInflate2 != null) {
                            ImageView imageView = (ImageView) viewInflate2.findViewById(j.f425477a[i16]);
                            if (str2 != null) {
                                imageView.setVisibility(0);
                                x05.a.a(imageView, str2);
                                i16++;
                            }
                        }
                    }
                    f0Var.f198396b.M = viewInflate2;
                    String string = context.getString(R.string.h0p);
                    com.tencent.mm.ui.widget.dialog.a aVar3 = f0Var.f198396b;
                    aVar3.f198315a = string;
                    aVar3.S = 3;
                }
            }
        }
        f0Var.f198396b.C = true;
        return this;
    }
}
