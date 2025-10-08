package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderContinueWatchEvent;

/* loaded from: classes.dex */
public final class zz extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f128530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f128531e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz(Context context, long j16) {
        super(1);
        this.f128530d = context;
        this.f128531e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this.f128530d);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.d(R.string.nrs);
            b4Var.c();
            FinderContinueWatchEvent finderContinueWatchEvent = new FinderContinueWatchEvent();
            dl.za zaVar = finderContinueWatchEvent.f51615g;
            zaVar.f214727a = 1;
            zaVar.f214728b = this.f128531e;
            finderContinueWatchEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
