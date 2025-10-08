package uz4;

import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import r53.i3;
import rg0.j1;
import v52.b2;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f377321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f377322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i iVar, long j16) {
        super(0);
        this.f377321d = iVar;
        this.f377322e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f377321d;
        TextView textView = iVar.f377234l;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = iVar.f377235m;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        HashMap map = ((b2) ((ph0.e) n0.c(ph0.e.class))).f378415h;
        long j16 = this.f377322e;
        i8 i8Var = (i8) map.get(Long.valueOf(j16));
        if (i8Var != null) {
            m2.j("FinderLiveNotifyGetMoreLiveService", "notifyUpdateByFeedId: feedId=".concat(ah0.v.t(j16)), null);
            ((u1) ((i3) j1.s(i3.class))).Ka().e0(new s53.d0(i8Var.V0(), "update", i8Var, 0));
        }
        return oh5.f0.f319900a;
    }
}
