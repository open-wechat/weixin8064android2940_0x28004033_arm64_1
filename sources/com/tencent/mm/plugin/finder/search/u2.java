package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class u2 extends androidx.recyclerview.widget.h3 {
    public static final /* synthetic */ int B = 0;
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f118457d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f118458e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f118459f;

    /* renamed from: g, reason: collision with root package name */
    public final String f118460g;

    /* renamed from: h, reason: collision with root package name */
    public final View f118461h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f118462i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f118463m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f118464n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewGroup f118465o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f118466p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f118467q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f118468r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f118469s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f118470t;

    /* renamed from: u, reason: collision with root package name */
    public final int f118471u;

    /* renamed from: v, reason: collision with root package name */
    public final int f118472v;

    /* renamed from: w, reason: collision with root package name */
    public final Drawable f118473w;

    /* renamed from: x, reason: collision with root package name */
    public final Drawable f118474x;

    /* renamed from: y, reason: collision with root package name */
    public final Drawable f118475y;

    /* renamed from: z, reason: collision with root package name */
    public final Drawable f118476z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(View itemView, boolean z16, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        super(itemView);
        z16 = (i16 & 2) != 0 ? true : z16;
        z17 = (i16 & 4) != 0 ? false : z17;
        z18 = (i16 & 8) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f118457d = z16;
        this.f118458e = z17;
        this.f118459f = z18;
        this.f118460g = "Finder.MixSearchContactItemHolder";
        View viewFindViewById = itemView.findViewById(R.id.d1y);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f118461h = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f118462i = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f118463m = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.gbd);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f118464n = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.hcq);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f118465o = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.l7x);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f118466p = (TextView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.cub);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f118467q = (TextView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.cuc);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f118468r = (TextView) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.a86);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f118469s = (ImageView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.ffc);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById10;
        this.f118470t = viewGroup;
        this.f118471u = itemView.getResources().getColor(R.color.Blue_100);
        this.f118472v = itemView.getResources().getColor(R.color.Brand_100);
        this.f118473w = itemView.getResources().getDrawable(R.drawable.ac_);
        this.f118474x = itemView.getResources().getDrawable(R.drawable.ac9);
        this.f118475y = itemView.getResources().getDrawable(R.drawable.acb);
        this.f118476z = itemView.getResources().getDrawable(R.drawable.aca);
        this.A = 1;
        viewGroup.post(new r2(this));
    }

    public final void h(String str, String str2) {
        TextView textView = this.f118467q;
        textView.setVisibility(0);
        this.f118468r.setVisibility(8);
        if (x8.K0(str)) {
            if (x8.K0(str2)) {
                textView.setVisibility(8);
                return;
            } else {
                textView.setText(wk5.i0.r(str2, "\n", " ", false));
                this.A++;
                return;
            }
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        k4 k4Var = k4.f118307a;
        String strR = wk5.i0.r(str, "\n", " ", false);
        String str3 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & textView.getCurrentTextColor())}, 1));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        if (this.f118457d) {
            str3 = "";
        }
        Spanned spannedC = k4Var.c(strR, str3);
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.n(context, spannedC, textSize));
        this.A++;
    }

    public final void i(boolean z16, int i16) {
        Drawable drawable;
        Drawable drawable2;
        int i17 = (z16 || i16 > 0) ? 0 : 8;
        TextView textView = this.f118464n;
        textView.setVisibility(i17);
        boolean z17 = this.f118458e;
        if (z16) {
            textView.setText(this.itemView.getResources().getString(R.string.f48108fw4));
            int i18 = this.f118471u;
            if (z17) {
                textView.setTextColor(i18);
                drawable2 = this.f118474x;
            } else {
                textView.setTextColor(i18);
                drawable2 = this.f118473w;
            }
            textView.setBackground(drawable2);
            return;
        }
        if (i16 > 0) {
            textView.setText(this.itemView.getResources().getString(R.string.f2t, com.tencent.mm.plugin.finder.assist.w2.o(i16, false)));
            int i19 = this.f118472v;
            if (z17) {
                textView.setTextColor(i19);
                drawable = this.f118476z;
            } else {
                textView.setTextColor(i19);
                drawable = this.f118475y;
            }
            textView.setBackground(drawable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x02a8  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [com.tencent.mm.plugin.finder.storage.f40, kotlin.jvm.internal.i] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.tencent.mm.plugin.finder.storage.f40, kotlin.jvm.internal.i] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(wq4.wl2 r35, android.view.View.OnClickListener r36, android.view.View.OnLongClickListener r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.u2.j(wq4.wl2, android.view.View$OnClickListener, android.view.View$OnLongClickListener, boolean):void");
    }
}
