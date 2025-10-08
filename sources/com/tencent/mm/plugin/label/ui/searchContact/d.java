package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import fs2.w;
import java.util.regex.Pattern;
import wk5.i0;
import x90.x;

/* loaded from: classes.dex */
public final class d extends pb3.a {

    /* renamed from: d */
    public final int f134859d;

    /* renamed from: e */
    public w f134860e;

    /* renamed from: f */
    public String f134861f;

    /* renamed from: g */
    public CharSequence f134862g;

    /* renamed from: h */
    public CharSequence f134863h;

    /* renamed from: i */
    public String f134864i;

    /* renamed from: m */
    public d3 f134865m;

    /* renamed from: n */
    public String f134866n;

    /* renamed from: o */
    public fs2.q f134867o;

    public d(int i16) {
        this.f134859d = i16;
        Pattern.compile(",");
        int iH = is4.a.h(a3.f181960a, R.dimen.ia);
        int iH2 = is4.a.h(a3.f181960a, R.dimen.h2);
        TextPaint textPaint = new TextPaint();
        TextPaint textPaint2 = new TextPaint();
        textPaint.setTextSize(iH);
        textPaint2.setTextSize(iH2);
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        d3 d3Var = this.f134865m;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        d3 d3Var2 = other.f134865m;
        return i0.o(strH1, d3Var2 != null ? d3Var2.h1() : null, false, 2, null);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 2;
    }

    public final SpannableString k(Context context, String str, int i16) {
        return ((w90.e) ((x) n0.c(x.class))).Ia(context, str, i16);
    }

    @Override // pb3.d
    public String v() {
        d3 d3Var = this.f134865m;
        return String.valueOf(d3Var != null ? d3Var.h1() : null);
    }
}
