package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public abstract class d {

    /* renamed from: a */
    public final int f193910a;

    /* renamed from: b */
    public final int f193911b;

    /* renamed from: d */
    public boolean f193913d;

    /* renamed from: e */
    public boolean f193914e;

    /* renamed from: f */
    public String f193915f;

    /* renamed from: g */
    public boolean f193916g;

    /* renamed from: h */
    public boolean f193917h;

    /* renamed from: i */
    public boolean f193918i;

    /* renamed from: p */
    public String f193925p;

    /* renamed from: q */
    public String f193926q;

    /* renamed from: r */
    public String f193927r;

    /* renamed from: s */
    public int f193928s;

    /* renamed from: t */
    public int f193929t;

    /* renamed from: u */
    public int f193930u;

    /* renamed from: v */
    public int f193931v;

    /* renamed from: w */
    public boolean f193932w;

    /* renamed from: c */
    public boolean f193912c = false;

    /* renamed from: j */
    public boolean f193919j = false;

    /* renamed from: k */
    public boolean f193920k = false;

    /* renamed from: l */
    public boolean f193921l = false;

    /* renamed from: m */
    public boolean f193922m = false;

    /* renamed from: n */
    public boolean f193923n = false;

    /* renamed from: o */
    public boolean f193924o = true;

    static {
        int iH = is4.a.h(a3.f181960a, R.dimen.ia);
        int iH2 = is4.a.h(a3.f181960a, R.dimen.h2);
        TextPaint textPaint = new TextPaint();
        TextPaint textPaint2 = new TextPaint();
        textPaint.setTextSize(iH);
        textPaint2.setTextSize(iH2);
    }

    public d(int i16, int i17) {
        this.f193910a = i16;
        this.f193911b = i17;
        m2.j("MicroMsg.BaseContactDataItem", "Create BaseContactDataItem viewType=%d | position=%d", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public abstract void a(Context context, b bVar);

    public abstract c b();

    public boolean c() {
        return false;
    }

    public boolean d() {
        return this.f193914e;
    }

    public SpannableString e(Context context, String str, int i16) {
        return ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, str, i16);
    }
}
