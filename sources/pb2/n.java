package pb2;

import kotlin.jvm.internal.q;
import oh5.f0;
import y62.fl;

/* loaded from: classes3.dex */
public final class n extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f326377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f326378e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, String str) {
        super(0);
        this.f326377d = oVar;
        this.f326378e = str;
    }

    @Override // di5.a
    public Object invoke() {
        fl flVar = (fl) this.f326377d.controller(fl.class);
        if (flVar != null) {
            flVar.R3(this.f326378e);
        }
        return f0.f319900a;
    }
}
