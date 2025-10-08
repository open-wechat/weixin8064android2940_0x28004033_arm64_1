package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.a50;

/* loaded from: classes2.dex */
public final class yd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.c1 f99315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f99316f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(c75.s0 s0Var, sf2.c1 c1Var, FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(1);
        this.f99314d = s0Var;
        this.f99315e = c1Var;
        this.f99316f = finderFullSeekBarLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Context context = this.f99314d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        a50 a50Var = (a50) zVar.a((AppCompatActivity) context).a(a50.class);
        long j16 = this.f99315e.getFeedObject().field_id;
        boolean z16 = !zBooleanValue;
        FinderFullSeekBarLayout fullSeekBarLayout = this.f99316f;
        kotlin.jvm.internal.o.f(fullSeekBarLayout, "$fullSeekBarLayout");
        a50Var.getClass();
        a50Var.D3("playImage." + z16 + " feedId=" + ah0.v.t(j16));
        if (a50Var.f125700i > 0) {
            com.tencent.mm.sdk.platformtools.e4 e4Var = a50Var.f125707s;
            if (z16) {
                if (!a50Var.f125705q) {
                    a50Var.C3(0, true, j16, 0, 0, true);
                    a50Var.f125703o = -1L;
                    a50Var.f125708t = null;
                    e4Var.d();
                }
                a50Var.f125706r = true;
            } else {
                a50Var.f125704p = j16;
                a50Var.f125695d = 1;
                e4Var.c(1000L, 1000L);
                a50Var.f125708t = fullSeekBarLayout;
                a50Var.f125705q = false;
                if (a50Var.f125706r) {
                    a50Var.C3(a50Var.f125703o == j16 ? 1 : 0, true, j16, 0, 0, false);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
