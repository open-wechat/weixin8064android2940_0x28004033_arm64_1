package bn3;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f17145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f17146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f17147f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(HashMap map, gj4.j jVar, y2 y2Var) {
        super(0);
        this.f17145d = map;
        this.f17146e = jVar;
        this.f17147f = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f17145d.put("retCode", 1);
        m2.j("MicroMsg.JsApiShowAddressPickerView", "showAddressPickerView user cancel", null);
        this.f17146e.f247399d.c(this.f17147f.f247558c, "showAddressPickerView:cancel", null);
        return f0.f319900a;
    }
}
