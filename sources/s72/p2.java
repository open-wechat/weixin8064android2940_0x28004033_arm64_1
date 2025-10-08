package s72;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.to;
import com.tencent.mm.ui.gk;

/* loaded from: classes2.dex */
public final class p2 extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public final String f353211e;

    /* renamed from: f, reason: collision with root package name */
    public final int f353212f;

    /* renamed from: g, reason: collision with root package name */
    public final int f353213g;

    /* renamed from: h, reason: collision with root package name */
    public final char f353214h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353211e = "LiveConvertShareGuideController";
        this.f353212f = 5;
        this.f353213g = 86400;
        this.f353214h = '\u2005';
    }

    public static final void M3(p2 p2Var, int i16) throws Resources.NotFoundException {
        a1 a1Var;
        c75.s0 s0Var = p2Var.f369882d.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        if (context == null) {
            return;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        SpannableString spannableString = new SpannableString(context.getResources().getString(R.string.nit));
        Drawable drawableE = gk.e(context, R.raw.icons_outlined_share, context.getResources().getColor(R.color.aaz));
        drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        to toVar = new to(drawableE);
        int iH = wk5.n0.H(spannableString, p2Var.f353214h, 0, false, 6, null);
        spannableString.setSpan(toVar, iH, iH + 1, 34);
        v42.e eVar = (v42.e) p2Var.B3(v42.e.class);
        View viewS3 = eVar != null ? ((v32.l) eVar).S3() : null;
        StringBuilder sb6 = new StringBuilder("[showShareGuideBubble] isShareViewShown = ");
        sb6.append(viewS3 != null ? Boolean.valueOf(viewS3.isShown()) : null);
        sb6.append('}');
        com.tencent.mm.sdk.platformtools.m2.j(p2Var.f353211e, sb6.toString(), null);
        if (viewS3 != null) {
            View view = viewS3.isShown() ? viewS3 : null;
            if (view == null || (a1Var = (a1) p2Var.A3(a1.class)) == null) {
                return;
            }
            a1Var.M3(spannableString, view, 3000L, new o2(p2Var, i16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3() {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.p2.C3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.p2.D3():void");
    }
}
