package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import wq4.gl1;
import wq4.h40;

/* loaded from: classes2.dex */
public final class d3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f114699a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f114700b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f114701c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f114702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f114703e;

    public d3(String str, String str2, Context context, i3 i3Var, String str3) {
        this.f114699a = str;
        this.f114700b = str2;
        this.f114701c = context;
        this.f114702d = i3Var;
        this.f114703e = str3;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            h40 h40Var = (h40) ((gl1) fVar.f66523d).getCustom(1);
            boolean z16 = h40Var != null ? h40Var.getBoolean(6) : false;
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("NoticeOfSpecialColumnConvert", "ticket hasReceived: " + z16, null);
                ma5.g gVarJ = new g32.t1(this.f114699a, null, null, 0L, 0L, this.f114700b, 1, false, 158, null).j();
                Context context = this.f114701c;
                gVarJ.K(new c3(context, this.f114702d, this.f114703e));
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) context);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("NoticeOfSpecialColumnConvert", "Cgi getConcertTicket failed errType: " + fVar.f66520a + ", errMsg: " + fVar.f66522c + ", errCode: " + fVar.f66521b, null);
        }
        return oh5.f0.f319900a;
    }
}
