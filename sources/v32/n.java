package v32;

import android.content.Intent;
import c75.s0;
import com.tencent.mm.plugin.finder.convert.xe;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.j5;

/* loaded from: classes2.dex */
public final class n extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe f378021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f378022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f378023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(xe xeVar, s0 s0Var, Intent intent) {
        super(0);
        this.f378021d = xeVar;
        this.f378022e = s0Var;
        this.f378023f = intent;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0Var = this.f378022e;
        Object obj = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        Intent intent = this.f378023f;
        this.f378021d.J1((j5) obj, s0Var, true, intent);
        return f0.f319900a;
    }
}
