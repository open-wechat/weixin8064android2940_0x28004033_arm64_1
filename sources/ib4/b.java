package ib4;

import di5.l;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f269215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, h0 h0Var) {
        super(1);
        this.f269214d = i16;
        this.f269215e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        o.g(it, "it");
        c cVar = c.f269216a;
        if (it.optInt("key", -1) == this.f269214d) {
            this.f269215e.f292782d = it;
        }
        return f0.f319900a;
    }
}
