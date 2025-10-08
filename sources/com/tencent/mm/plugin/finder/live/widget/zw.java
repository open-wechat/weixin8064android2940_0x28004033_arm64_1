package com.tencent.mm.plugin.finder.live.widget;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zw implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gx f113837d;

    public zw(gx gxVar) {
        this.f113837d = gxVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        LinkedList linkedList = (LinkedList) obj;
        gx gxVar = this.f113837d;
        if (gxVar.f111937n == null) {
            LinearLayout linearLayout = (LinearLayout) gxVar.F3(R.id.fmw);
            gxVar.f111937n = linearLayout;
            gxVar.f111936m = linearLayout != null ? (TextView) linearLayout.findViewById(R.id.fmx) : null;
        }
        gx.N3(gxVar, linkedList, null);
        LinearLayout linearLayout2 = gxVar.f111937n;
        if (linearLayout2 != null) {
            linearLayout2.setClickable(true);
        }
        return oh5.f0.f319900a;
    }
}
