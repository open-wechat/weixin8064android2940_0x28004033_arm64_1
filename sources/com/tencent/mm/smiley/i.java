package com.tencent.mm.smiley;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public class i implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PInt f182784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f182785b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PInt f182786c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f182787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Spannable f182788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z05.a f182789f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f182790g;

    public i(g gVar, PInt pInt, int i16, PInt pInt2, int i17, Spannable spannable, z05.a aVar) {
        this.f182790g = gVar;
        this.f182784a = pInt;
        this.f182785b = i16;
        this.f182786c = pInt2;
        this.f182787d = i17;
        this.f182788e = spannable;
        this.f182789f = aVar;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(final z0 z0Var, final int i16, final int i17) {
        Bitmap bitmapC;
        final boolean z16 = z0Var instanceof g1;
        PInt pInt = this.f182784a;
        boolean z17 = true;
        boolean z18 = pInt.value < this.f182785b;
        this.f182786c.value++;
        final int i18 = this.f182787d;
        final Spannable spannable = this.f182788e;
        final o0.a aVar = new o0.a() { // from class: com.tencent.mm.smiley.i$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                boolean z19 = z16;
                Spannable spannable2 = spannable;
                int i19 = i16;
                int i26 = i17;
                Drawable drawable = (Drawable) obj;
                i iVar = this.f182791a;
                iVar.getClass();
                int i27 = i18;
                if (i27 == 0) {
                    return null;
                }
                if (i27 == 2) {
                    if (z19) {
                        return null;
                    }
                    iVar.f182790g.d(spannable2, drawable, i19, i26, false);
                    return null;
                }
                if (i27 != 3) {
                    iVar.f182790g.d(spannable2, drawable, i19, i26, z19);
                    return null;
                }
                if (!z19) {
                    return null;
                }
                iVar.f182790g.d(spannable2, drawable, i19, i26, true);
                return null;
            }
        };
        if (z0Var instanceof a2) {
            if (z18 && (!((a2) z0Var).f182731b || this.f182789f.f440997h)) {
                pInt.value++;
            } else {
                z17 = false;
            }
        }
        if (!z17) {
            return false;
        }
        int i19 = e.f182757b;
        d.f182746a.getClass();
        BitmapDrawable bitmapDrawable = null;
        if (z0Var != null) {
            if (z0Var instanceof a2) {
                bq.q.f17332a.getClass();
                bitmapC = bq.q.f17333b.d(String.valueOf(((a2) z0Var).f182730a.f182767d));
            } else if (z0Var instanceof g1) {
                s1.f182884m.a();
                g1 g1Var = (g1) z0Var;
                int i26 = g1Var.f182776a;
                if (i26 >= 0) {
                    bq.q.f17332a.getClass();
                    bitmapC = bq.q.f17333b.c(i26 + ".wxam");
                } else {
                    bq.q.f17332a.getClass();
                    bitmapC = bq.q.f17333b.c(g1Var.f182779d);
                }
            } else {
                bitmapC = null;
            }
            if (bitmapC != null) {
                bitmapDrawable = new BitmapDrawable(a3.f181960a.getResources(), bitmapC);
            }
        }
        if (bitmapDrawable != null) {
            aVar.apply(bitmapDrawable);
        } else {
            ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.smiley.i$$b
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    z0 z0Var2 = z0Var;
                    final o0.a aVar2 = aVar;
                    int i27 = e.f182757b;
                    final Drawable drawableA = d.f182746a.a(z0Var2, true);
                    if (drawableA != null) {
                        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.smiley.i$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                aVar2.apply(drawableA);
                            }
                        });
                    }
                }
            });
        }
        return false;
    }
}
