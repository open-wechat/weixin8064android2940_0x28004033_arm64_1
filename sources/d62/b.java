package d62;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f208356d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar) {
        super(0);
        this.f208356d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f208356d;
        b62.h hVarS1 = hVar.s1();
        b62.f[] fVarArr = b62.f.f12771d;
        hVarS1.getClass();
        Object[] objArr = {hVarS1.f12780f};
        Context context = hVarS1.f12775a;
        hVarS1.f12777c.setText(context.getString(R.string.dg9, objArr));
        hVarS1.f12778d.setText(context.getString(R.string.dg6));
        w52.g gVar = hVarS1.f12779e;
        gVar.b(4);
        gVar.f(0);
        j1.u().d().x(y2.USERINFO_FINDER_LIVE_BOX_HINT_INT_SYNC, 1);
        w52.g gVar2 = hVar.s1().f12779e;
        a aVar = new a(hVar);
        gVar2.getClass();
        gVar2.f389058s = aVar;
        return f0.f319900a;
    }
}
