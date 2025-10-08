package com.tencent.mm.plugin.mv.ui.uic;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class f7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f142315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f142316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f142317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f142318g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f142319h;

    public f7(q7 q7Var, boolean z16, kotlin.jvm.internal.c0 c0Var, BitmapDrawable bitmapDrawable, String str) {
        this.f142315d = q7Var;
        this.f142316e = z16;
        this.f142317f = c0Var;
        this.f142318g = bitmapDrawable;
        this.f142319h = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        BitmapDrawable bitmapDrawable;
        q7 q7Var = this.f142315d;
        String string = q7Var.getContext().getString(R.string.f46531yh);
        int color = q7Var.getContext().getResources().getColor(R.color.f35342m);
        boolean z16 = this.f142316e;
        g4Var.j(101, string, R.raw.finder_full_share, color, !z16);
        g4Var.j(102, q7Var.getContext().getString(R.string.h4v), R.raw.bottomsheet_icon_moment, 0, !z16);
        g4Var.j(103, q7Var.getContext().getString(R.string.h3u), R.raw.bottomsheet_icon_fav, 0, !z16);
        g4Var.j(104, q7Var.getContext().getString(R.string.h4w), R.raw.state_icon_main, q7Var.getContext().getResources().getColor(R.color.f35336g), !z16);
        if (!this.f142317f.f292771d || (bitmapDrawable = this.f142318g) == null) {
            return;
        }
        g4Var.n(105, this.f142319h, bitmapDrawable, 0);
    }
}
