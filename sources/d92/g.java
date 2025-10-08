package d92;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;

/* loaded from: classes14.dex */
public final class g {
    public final Rect A;
    public final float B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f209194a;

    /* renamed from: b, reason: collision with root package name */
    public final float f209195b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f209196c;

    /* renamed from: d, reason: collision with root package name */
    public tg5.a f209197d;

    /* renamed from: e, reason: collision with root package name */
    public final float f209198e;

    /* renamed from: f, reason: collision with root package name */
    public final float f209199f;

    /* renamed from: g, reason: collision with root package name */
    public final float f209200g;

    /* renamed from: h, reason: collision with root package name */
    public final int f209201h;

    /* renamed from: i, reason: collision with root package name */
    public final int f209202i;

    /* renamed from: j, reason: collision with root package name */
    public final float f209203j;

    /* renamed from: k, reason: collision with root package name */
    public final float f209204k;

    /* renamed from: l, reason: collision with root package name */
    public float f209205l;

    /* renamed from: m, reason: collision with root package name */
    public float f209206m;

    /* renamed from: n, reason: collision with root package name */
    public final float f209207n;

    /* renamed from: o, reason: collision with root package name */
    public float f209208o;

    /* renamed from: p, reason: collision with root package name */
    public float f209209p;

    /* renamed from: q, reason: collision with root package name */
    public float f209210q;

    /* renamed from: r, reason: collision with root package name */
    public float f209211r;

    /* renamed from: s, reason: collision with root package name */
    public float f209212s;

    /* renamed from: t, reason: collision with root package name */
    public float f209213t;

    /* renamed from: u, reason: collision with root package name */
    public int f209214u;

    /* renamed from: v, reason: collision with root package name */
    public int f209215v;

    /* renamed from: w, reason: collision with root package name */
    public int f209216w;

    /* renamed from: x, reason: collision with root package name */
    public final int f209217x;

    /* renamed from: y, reason: collision with root package name */
    public float f209218y;

    /* renamed from: z, reason: collision with root package name */
    public final float f209219z;

    public g(Context context) {
        o.g(context, "context");
        this.f209194a = context;
        float fA = is4.a.a(context, 17.0f);
        this.f209195b = fA;
        Paint paint = new Paint();
        paint.setTextSize(fA);
        paint.setAntiAlias(true);
        this.f209196c = paint;
        this.f209198e = is4.a.a(context, 0.0f);
        paint.setTextSize(fA);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        this.f209199f = fontMetrics.descent - fontMetrics.ascent;
        paint.setTextSize(fA * 1.2f);
        Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
        this.f209200g = fontMetrics2.descent - fontMetrics2.ascent;
        this.f209201h = -1;
        this.f209202i = -1;
        this.f209203j = is4.a.a(context, 28.0f);
        this.f209204k = is4.a.a(context, 0.0f);
        this.f209205l = is4.a.a(context, 24.0f);
        this.f209206m = is4.a.a(context, 24.0f);
        this.f209207n = is4.a.a(context, 52.0f);
        this.f209209p = 1.4f;
        this.f209210q = 1.0f;
        this.f209211r = 1.0f;
        this.f209212s = 0.5f;
        this.f209214u = -1;
        this.f209215v = -1;
        this.f209216w = -1;
        this.f209217x = 2;
        this.f209218y = (nk.b(a3.f181960a).x - this.f209205l) - this.f209206m;
        this.f209219z = is4.a.a(context, 80.0f);
        this.A = new Rect();
        this.B = 0.1f;
    }

    public final float a(tg5.c cVar, int i16) {
        ArrayList mCharacters = cVar.f364362d;
        o.f(mCharacters, "mCharacters");
        Iterator it = mCharacters.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            long j16 = ((tg5.b) next).f364355a;
            ArrayList mCharacters2 = cVar.f364362d;
            o.f(mCharacters2, "mCharacters");
            tg5.b bVar = (tg5.b) n0.Y(mCharacters2, i18);
            long j17 = i16;
            if (j16 <= j17 && j17 < (bVar != null ? bVar.f364355a : Database.DictDefaultMatchValue)) {
                break;
            }
            i17 = i18;
        }
        Paint paint = this.f209196c;
        if (i17 < 0) {
            return paint.measureText(cVar.f364359a);
        }
        tg5.b bVar2 = (tg5.b) cVar.f364362d.get(i17);
        String mText = cVar.f364359a;
        o.f(mText, "mText");
        String strSubstring = mText.substring(0, bVar2.f364357c);
        o.f(strSubstring, "substring(...)");
        String mText2 = cVar.f364359a;
        o.f(mText2, "mText");
        String strSubstring2 = mText2.substring(bVar2.f364357c, bVar2.f364358d);
        o.f(strSubstring2, "substring(...)");
        float fMeasureText = paint.measureText(strSubstring);
        float f16 = (i16 - bVar2.f364355a) / bVar2.f364356b;
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        return fMeasureText + (paint.measureText(strSubstring2) * f16);
    }

    public final void b() {
        this.f209216w = -1;
        this.f209208o = 0.0f;
        this.f209209p = 1.5f;
        this.f209210q = 1.0f;
        this.f209214u = -1;
        this.f209212s = 0.5f;
        this.f209211r = 1.0f;
        this.f209213t = 0.0f;
        this.f209215v = this.f209217x - 1;
        m2.j("KtvLyricsDrawer", "reset", null);
    }
}
