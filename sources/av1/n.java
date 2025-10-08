package av1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import oh5.f0;
import tw4.u7;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f9575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9576e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f9577f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v vVar, boolean z16, String str) {
        super(0);
        this.f9575d = vVar;
        this.f9576e = z16;
        this.f9577f = str;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f9575d;
        x3.l(vVar.f9606p);
        cv1.h hVar = vVar.f9593c;
        ((cv1.m) hVar).b();
        if (this.f9576e) {
            ((cv1.m) hVar).c(true, this.f9577f);
        } else {
            u7.makeText(vVar.f9591a, R.string.bwb, 0).show();
            vVar.h();
        }
        return f0.f319900a;
    }
}
