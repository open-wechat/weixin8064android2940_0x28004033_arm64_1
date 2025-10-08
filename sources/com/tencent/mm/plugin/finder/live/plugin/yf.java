package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.R;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class yf extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f109132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f109133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f109134f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f109135g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f109136h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f109137i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c75.r0 f109138m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf(vf vfVar, String str, boolean z16, boolean z17, View view, qb2.fd fdVar, c75.r0 r0Var) {
        super(2);
        this.f109132d = vfVar;
        this.f109133e = str;
        this.f109134f = z16;
        this.f109135g = z17;
        this.f109136h = view;
        this.f109137i = fdVar;
        this.f109138m = r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            vf vfVar = this.f109132d;
            ConcurrentHashMap concurrentHashMap = ((zd2.v0) vfVar.P0(zd2.v0.class)).R1;
            String str = this.f109133e;
            if ((!kotlin.jvm.internal.o.b(concurrentHashMap.get(str), Boolean.valueOf(this.f109134f)) || !kotlin.jvm.internal.o.b(Boolean.valueOf(this.f109135g), ((zd2.v0) vfVar.P0(zd2.v0.class)).S1.get(str))) && com.tencent.mm.plugin.finder.view.nb.f124668a.b()) {
                Boolean bool = Boolean.TRUE;
                View view = this.f109136h;
                view.setTag(R.id.f41163ev3, bool);
                di5.q qVar = vfVar.F.f318258n;
                if (qVar != null) {
                    qVar.invoke(this.f109137i, view, this.f109138m);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
