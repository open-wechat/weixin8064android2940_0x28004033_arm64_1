package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;
import com.tencent.mm.ui.widget.dialog.k2;

/* loaded from: classes7.dex */
public class p4 extends k2 {

    /* renamed from: e */
    public final /* synthetic */ CleanChattingOldUI f292366e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(CleanChattingOldUI cleanChattingOldUI, String[] strArr, int i16) {
        super(strArr, i16);
        this.f292366e = cleanChattingOldUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public boolean d(int i16) {
        this.f292366e.f90360x = true;
        this.f292366e.f90356t = CleanChattingOldUI.D[i16];
        rd5.u0 u0Var = rd5.t0.f344539d;
        final CleanChattingOldUI cleanChattingOldUI = this.f292366e;
        ((rd5.t0) u0Var).b(new Runnable() { // from class: ko1.p4$$a
            @Override // java.lang.Runnable
            public final void run() {
                long[] jArr = CleanChattingOldUI.C;
                cleanChattingOldUI.N6();
            }
        }, "CleanChattingLoad");
        super.d(i16);
        return true;
    }
}
