package qw4;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import tw4.o4;

/* loaded from: classes8.dex */
public class o implements o4 {

    /* renamed from: d */
    public final /* synthetic */ z f340759d;

    public o(z zVar) {
        this.f340759d = zVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        y yVar = this.f340759d.f340774c;
        if (yVar == null) {
            m2.e("MicroMsg.AppBrandServiceActionSheet", "resetOnCreateMenuListener, state is null", null);
        } else {
            yVar.onCreateMMMenu(g4Var);
        }
    }
}
