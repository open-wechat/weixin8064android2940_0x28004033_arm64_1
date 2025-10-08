package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.o4;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes8.dex */
public class b extends f8 {

    /* renamed from: h */
    public final /* synthetic */ p5 f302620h;

    /* renamed from: i */
    public final /* synthetic */ c f302621i;

    public b(c cVar, p5 p5Var) {
        this.f302621i = cVar;
        this.f302620h = p5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        this.f302621i.getClass();
        o4 o4VarB = q1.b(this.f302620h);
        if (o4VarB == null) {
            return null;
        }
        return new int[]{o4VarB.h().getSelectionStart(), o4VarB.h().getSelectionEnd()};
    }
}
