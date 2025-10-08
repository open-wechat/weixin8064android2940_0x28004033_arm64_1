package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f112398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(z2 z2Var) {
        super(3);
        this.f112398d = z2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        FinderObject feed = (FinderObject) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g((View) obj3, "<anonymous parameter 2>");
        z2 z2Var = this.f112398d;
        z2Var.getClass();
        z2Var.b(feed, yc2.u1.f434600w, null);
        return oh5.f0.f319900a;
    }
}
