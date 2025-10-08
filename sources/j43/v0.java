package j43;

import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import tw4.o5;

/* loaded from: classes7.dex */
public class v0 implements o5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276783d;

    public v0(MassSendHistoryUI massSendHistoryUI) {
        this.f276783d = massSendHistoryUI;
    }

    @Override // tw4.o5
    public boolean a() {
        MassSendHistoryUI massSendHistoryUI = this.f276783d;
        k0 k0Var = massSendHistoryUI.f139752g;
        int i16 = k0Var.f276710r;
        int i17 = k0Var.f276711s;
        int i18 = 0;
        if (i16 >= i17) {
            massSendHistoryUI.f139750e.setSelectionFromTop(0, massSendHistoryUI.f139753h.getTopHeight());
            return true;
        }
        if (i16 >= i17) {
            k0Var.f276710r = i17;
        } else {
            i18 = 10;
            int i19 = i16 + 10;
            k0Var.f276710r = i19;
            if (i19 > i17) {
                k0Var.f276710r = i17;
                i18 = i17 % 10;
            }
        }
        k0Var.f();
        massSendHistoryUI.f139750e.setSelectionFromTop(i18, massSendHistoryUI.f139753h.getTopHeight());
        return true;
    }
}
