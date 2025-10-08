package vq0;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.SizeF;
import com.tencent.mm.R;
import js4.m;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f385411a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f385412b;

    /* renamed from: c, reason: collision with root package name */
    public final int f385413c;

    /* renamed from: d, reason: collision with root package name */
    public final int f385414d;

    /* renamed from: e, reason: collision with root package name */
    public final int f385415e;

    /* renamed from: f, reason: collision with root package name */
    public final int f385416f;

    /* renamed from: g, reason: collision with root package name */
    public final int f385417g;

    /* renamed from: h, reason: collision with root package name */
    public final SizeF f385418h;

    /* renamed from: i, reason: collision with root package name */
    public final SizeF f385419i;

    /* renamed from: j, reason: collision with root package name */
    public final SizeF f385420j;

    /* renamed from: k, reason: collision with root package name */
    public final SizeF f385421k;

    /* renamed from: l, reason: collision with root package name */
    public final SizeF f385422l;

    /* renamed from: n, reason: collision with root package name */
    public final float f385424n;

    /* renamed from: o, reason: collision with root package name */
    public final float f385425o;

    /* renamed from: p, reason: collision with root package name */
    public float f385426p;

    /* renamed from: r, reason: collision with root package name */
    public final float f385428r;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f385423m = new RectF();

    /* renamed from: q, reason: collision with root package name */
    public float f385427q = 0.0f;

    public i(Context context, h hVar) {
        if (hVar == h.RECORD) {
            this.f385411a = m.a(context).getDrawable(R.drawable.cpn, null);
            this.f385412b = m.a(context).getDrawable(R.drawable.cp5, null);
            this.f385413c = is4.a.d(context, R.color.f35342m);
            this.f385414d = is4.a.d(context, R.color.f35342m);
            this.f385415e = is4.a.d(context, R.color.adx);
            this.f385416f = is4.a.d(context, R.color.f36232ad0);
            this.f385417g = is4.a.d(context, R.color.ae9);
            this.f385418h = new SizeF(is4.a.f(context, R.dimen.aja), is4.a.f(context, R.dimen.aja));
            this.f385419i = new SizeF(is4.a.f(context, R.dimen.aja), is4.a.f(context, R.dimen.aja));
            this.f385420j = new SizeF(is4.a.f(context, R.dimen.aja), is4.a.f(context, R.dimen.aja));
            this.f385421k = new SizeF(is4.a.f(context, R.dimen.aht), is4.a.f(context, R.dimen.aht));
            SizeF sizeF = new SizeF(is4.a.f(context, R.dimen.f37368aj4), is4.a.f(context, R.dimen.f37368aj4));
            this.f385422l = sizeF;
            float f16 = is4.a.f(context, R.dimen.ajc);
            this.f385424n = f16;
            this.f385425o = is4.a.f(context, R.dimen.ajb);
            this.f385428r = Math.min(f16 - (sizeF.getWidth() / 2.0f), 12.0f);
            return;
        }
        this.f385411a = m.a(context).getDrawable(R.drawable.a8h, null);
        this.f385412b = m.a(context).getDrawable(R.drawable.a8h, null);
        this.f385413c = is4.a.d(context, R.color.f36232ad0);
        this.f385414d = is4.a.d(context, R.color.a6p);
        this.f385415e = is4.a.d(context, R.color.f36232ad0);
        this.f385416f = is4.a.d(context, R.color.f36232ad0);
        this.f385417g = is4.a.d(context, R.color.f36231a23);
        this.f385418h = new SizeF(is4.a.f(context, R.dimen.aj7), is4.a.f(context, R.dimen.aj7));
        this.f385419i = new SizeF(is4.a.f(context, R.dimen.aj8), is4.a.f(context, R.dimen.aj8));
        this.f385420j = new SizeF(is4.a.f(context, R.dimen.aj7), is4.a.f(context, R.dimen.aj7));
        this.f385421k = new SizeF(is4.a.f(context, R.dimen.f37369aj5), is4.a.f(context, R.dimen.f37369aj5));
        SizeF sizeF2 = new SizeF(is4.a.f(context, R.dimen.aj6), is4.a.f(context, R.dimen.aj6));
        this.f385422l = sizeF2;
        float f17 = is4.a.f(context, R.dimen.aj_);
        this.f385424n = f17;
        this.f385425o = is4.a.f(context, R.dimen.aj9);
        this.f385428r = Math.min(f17 - (sizeF2.getWidth() / 2.0f), 8.0f);
    }
}
