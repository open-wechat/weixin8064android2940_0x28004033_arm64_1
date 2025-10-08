package c0;

import androidx.activity.i;
import androidx.lifecycle.y;
import di5.l;
import j1.a2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f18922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f18923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f18924f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, y yVar, e eVar) {
        super(1);
        this.f18922d = iVar;
        this.f18923e = yVar;
        this.f18924f = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        o.g(DisposableEffect, "$this$DisposableEffect");
        i iVar = this.f18922d;
        y yVar = this.f18923e;
        e eVar = this.f18924f;
        iVar.a(yVar, eVar);
        return new b(eVar);
    }
}
