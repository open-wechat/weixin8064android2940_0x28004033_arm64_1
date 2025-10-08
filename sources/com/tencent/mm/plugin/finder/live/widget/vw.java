package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class vw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f113473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f113475f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f113476g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ yw f113477h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw(qp2.f fVar, int i16, int i17, String str, yw ywVar) {
        super(0);
        this.f113473d = fVar;
        this.f113474e = i16;
        this.f113475f = i17;
        this.f113476g = str;
        this.f113477h = ywVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        this.f113473d.b();
        StringBuilder sb6 = new StringBuilder("switch role failed. errType ");
        sb6.append(this.f113474e);
        sb6.append(", errCode ");
        sb6.append(this.f113475f);
        sb6.append(", errMsg ");
        String str = this.f113476g;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveSwitchRoleDialog", sb6.toString(), null);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eib);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (str == null || str.length() == 0) {
            str = string;
        }
        tw4.u7.f(this.f113477h.f111732d, str, uw.f113349a);
        return oh5.f0.f319900a;
    }
}
