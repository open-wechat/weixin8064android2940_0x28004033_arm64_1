package gh3;

import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.o5;

/* loaded from: classes7.dex */
public class s implements o5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247196d;

    public s(ReaderAppUI readerAppUI) {
        this.f247196d = readerAppUI;
    }

    @Override // tw4.o5
    public boolean a() {
        int i16;
        ReaderAppUI readerAppUI = this.f247196d;
        a aVar = readerAppUI.f145843h;
        d0 d0Var = (d0) aVar;
        if (d0Var.f247150p >= d0Var.f247151q) {
            readerAppUI.f145840e.setSelectionFromTop(0, readerAppUI.f145841f.getTopHeight());
            return true;
        }
        int count = aVar.getCount();
        a aVar2 = readerAppUI.f145843h;
        d0 d0Var2 = (d0) aVar2;
        int i17 = d0Var2.f247150p;
        int i18 = d0Var2.f247151q;
        if (i17 >= i18) {
            i16 = 0;
        } else {
            i16 = 3;
            int i19 = i17 + 3;
            d0Var2.f247150p = i19;
            if (i19 > i18) {
                d0Var2.f247150p = i18;
                i16 = i18 % 3;
            }
        }
        aVar2.f();
        if (readerAppUI.f145843h.getCount() > count) {
            int i26 = i16 + 1;
            m2.j("MicroMsg.ReaderAppUI", "pullDownView nowCount > preCount on set position %d, set pullDownView.getTopHeight() %d", Integer.valueOf(i26), Integer.valueOf(readerAppUI.f145841f.getTopHeight()));
            a7.b(readerAppUI.f145840e, i26, readerAppUI.f145841f.getTopHeight(), false, false);
        }
        return true;
    }
}
