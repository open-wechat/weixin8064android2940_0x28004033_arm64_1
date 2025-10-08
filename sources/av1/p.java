package av1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import tw4.u7;

/* loaded from: classes10.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f9579d;

    /* renamed from: e */
    public final /* synthetic */ String f9580e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v vVar, String str) {
        super(1);
        this.f9579d = vVar;
        this.f9580e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.EditorPresenter", "voice text block " + zBooleanValue, null);
        v vVar = this.f9579d;
        vVar.f9598h = true;
        if (zBooleanValue) {
            u7.makeText(vVar.f9591a, R.string.c0_, 0).show();
        } else {
            vVar.f9596f = this.f9580e;
        }
        ah0.v.V(new q(vVar));
        return f0.f319900a;
    }
}
