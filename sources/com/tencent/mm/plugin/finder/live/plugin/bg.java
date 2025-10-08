package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.R;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class bg extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f106098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f106099e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f106100f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f106101g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f106102h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f106103i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c75.r0 f106104m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(vf vfVar, String str, boolean z16, boolean z17, View view, qb2.fd fdVar, c75.r0 r0Var) {
        super(2);
        this.f106098d = vfVar;
        this.f106099e = str;
        this.f106100f = z16;
        this.f106101g = z17;
        this.f106102h = view;
        this.f106103i = fdVar;
        this.f106104m = r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            vf vfVar = this.f106098d;
            ConcurrentHashMap concurrentHashMap = ((zd2.v0) vfVar.P0(zd2.v0.class)).R1;
            String str = this.f106099e;
            if ((!kotlin.jvm.internal.o.b(concurrentHashMap.get(str), Boolean.valueOf(this.f106100f)) || !kotlin.jvm.internal.o.b(Boolean.valueOf(this.f106101g), ((zd2.v0) vfVar.P0(zd2.v0.class)).S1.get(str))) && com.tencent.mm.plugin.finder.view.nb.f124668a.b()) {
                Boolean bool = Boolean.TRUE;
                View view = this.f106102h;
                view.setTag(R.id.f41163ev3, bool);
                di5.q qVar = vfVar.F.f318258n;
                if (qVar != null) {
                    qVar.invoke(this.f106103i, view, this.f106104m);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
