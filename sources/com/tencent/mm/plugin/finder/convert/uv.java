package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class uv extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final Context f99038e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f99039f;

    /* renamed from: g, reason: collision with root package name */
    public final int f99040g;

    /* renamed from: h, reason: collision with root package name */
    public final int f99041h;

    /* renamed from: i, reason: collision with root package name */
    public final int f99042i;

    /* renamed from: m, reason: collision with root package name */
    public final int f99043m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f99044n;

    public uv(Context context, di5.l onRevert) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onRevert, "onRevert");
        this.f99038e = context;
        this.f99039f = onRevert;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36477bx);
        this.f99040g = context.getResources().getDimensionPixelSize(R.dimen.f36530db);
        this.f99041h = pgVarA.f196354a - dimensionPixelSize;
        Object obj = u3.j.f369215a;
        this.f99042i = u3.f.a(context, R.color.FG_1);
        this.f99043m = u3.f.a(context, R.color.FG_0);
        Paint paint = new Paint();
        paint.setTextSize(is4.a.b(context, 15));
        this.f99044n = paint;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e79;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        boolean z17;
        int i18;
        Iterator it;
        int i19;
        sf2.o6 item = (sf2.o6) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.t5a);
        int i26 = 0;
        imageView.setVisibility(0);
        sf2.n6 n6Var = item.f355511d;
        imageView.setOnClickListener(new tv(this, n6Var));
        View viewN = holder.n(R.id.tc8);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        LinearLayout linearLayout = (LinearLayout) viewN;
        linearLayout.removeAllViews();
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str = n6Var.f355487a;
        String str2 = n6Var.f355492f == sf2.a.f355240f ? "" : n6Var.f355488b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i27 = this.f99041h;
        Paint paint = this.f99044n;
        ArrayList arrayList3 = (ArrayList) n(str, i27, i27, paint, this.f99042i, null);
        int size = arrayList3.size();
        int i28 = this.f99043m;
        int i29 = this.f99040g;
        int i36 = this.f99041h;
        if (size == 2) {
            arrayList.add(arrayList3.get(0));
            arrayList2.add(arrayList3.get(1));
            arrayList2.add(new qv(rv.f98792e, "", i28, i29, i29, null));
            arrayList2.add(o(str2, this.f99043m, paint, i36 - (((qv) arrayList3.get(1)).f98705d + i29), n6Var));
            i18 = 2;
            z17 = true;
        } else {
            arrayList.add(arrayList3.get(0));
            int i37 = ((qv) arrayList3.get(0)).f98705d + i29;
            if (i37 <= i36) {
                arrayList.add(new qv(rv.f98792e, "", i28, i29, i29, null));
                int i38 = i36 - i37;
                if (i38 > 0) {
                    ArrayList arrayList4 = (ArrayList) n(str2, i38, this.f99041h, paint, this.f99043m, n6Var);
                    if (arrayList4.size() == 1) {
                        arrayList.add(arrayList4.get(0));
                    } else {
                        arrayList.add(arrayList4.get(0));
                        arrayList2.add(arrayList4.get(1));
                    }
                    z17 = true;
                } else {
                    z17 = true;
                    arrayList2.add(o(str2, this.f99043m, paint, this.f99041h, n6Var));
                }
            } else {
                z17 = true;
                arrayList2.add(new qv(rv.f98792e, "", i28, i29, i29, null));
                arrayList2.add(o(str2, this.f99043m, paint, i36 - i29, n6Var));
            }
            i18 = 2;
        }
        List[] listArr = new List[i18];
        listArr[0] = arrayList;
        listArr[z17 ? 1 : 0] = arrayList2;
        Iterator it5 = ph5.c0.i(listArr).iterator();
        while (it5.hasNext()) {
            List<qv> list2 = (List) it5.next();
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(i26);
            linearLayout2.setGravity(16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (linearLayout.getChildCount() > 0) {
                layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.f36459bj);
            }
            linearLayout2.setLayoutParams(layoutParams);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36489c8);
            for (qv qvVar : list2) {
                int iOrdinal = qvVar.f98702a.ordinal();
                int i39 = qvVar.f98705d;
                int i46 = qvVar.f98704c;
                if (iOrdinal == 0) {
                    TextView textView = new TextView(context);
                    textView.setText(qvVar.f98703b);
                    textView.setTextSize(15.0f);
                    textView.setTextColor(i46);
                    textView.setMaxLines(z17 ? 1 : 0);
                    textView.setSingleLine(z17);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxWidth(Math.min(i39, qvVar.f98706e));
                    sf2.n6 n6Var2 = qvVar.f98707f;
                    if (n6Var2 != null) {
                        String str3 = qvVar.f98703b;
                        if (n6Var2.f355493g == sf2.k.f355437e) {
                            Context context2 = textView.getContext();
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            SpannableString spannableString = new SpannableString(str3);
                            it = it5;
                            i19 = 0;
                            spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(str3, context2.getResources().getColor(R.color.Link_100), context2.getResources().getColor(R.color.a9e), false, false, new sv(context2, n6Var2)), 0, str3.length(), 17);
                            textView.setText(spannableString);
                            com.tencent.mm.ui.sj.c(textView);
                            textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(textView.getContext()));
                        } else {
                            it = it5;
                            i19 = i26;
                            textView.setText(str3);
                            com.tencent.mm.ui.sj.a(textView);
                            textView.setOnTouchListener(null);
                        }
                    } else {
                        it = it5;
                        i19 = i26;
                    }
                    linearLayout2.addView(textView);
                    it5 = it;
                    i26 = i19;
                    z17 = true;
                } else if (iOrdinal == z17) {
                    int i47 = i39 - (dimensionPixelSize * 2);
                    WeImageView weImageView = new WeImageView(context);
                    weImageView.setImageResource(R.raw.icons_arrow_down_line_regular);
                    weImageView.setRotation(270.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i47, i47);
                    layoutParams2.leftMargin = dimensionPixelSize;
                    layoutParams2.rightMargin = dimensionPixelSize;
                    weImageView.setLayoutParams(layoutParams2);
                    weImageView.setIconColor(i46);
                    linearLayout2.addView(weImageView);
                }
            }
            linearLayout.addView(linearLayout2);
            z17 = true;
        }
    }

    public final List n(String str, int i16, int i17, Paint paint, int i18, sf2.n6 n6Var) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        float fMeasureText = 0.0f;
        int i19 = 0;
        for (int i26 = 0; i26 < length; i26++) {
            fMeasureText += paint.measureText(String.valueOf(str.charAt(i26)));
            if (fMeasureText > i16) {
                break;
            }
            i19++;
        }
        if (i19 <= 0 || i19 >= str.length()) {
            arrayList.add(new qv(rv.f98791d, str, i18, (int) paint.measureText(str), i16, n6Var));
        } else {
            String strSubstring = str.substring(0, i19);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            String strSubstring2 = str.substring(i19, str.length());
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            int iMeasureText = (int) paint.measureText(strSubstring);
            int iMeasureText2 = (int) paint.measureText(strSubstring2);
            rv rvVar = rv.f98791d;
            arrayList.add(new qv(rvVar, strSubstring, i18, iMeasureText, i16, n6Var));
            arrayList.add(new qv(rvVar, strSubstring2, i18, iMeasureText2, i17, n6Var));
        }
        return arrayList;
    }

    public final qv o(String str, int i16, Paint paint, int i17, sf2.n6 n6Var) {
        return new qv(rv.f98791d, str, i16, (int) paint.measureText(str), i17, n6Var);
    }
}
