package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;
import com.tencent.mm.ui.widget.dialog.k2;

/* loaded from: classes7.dex */
public class q4 extends k2 {

    /* renamed from: e */
    public final /* synthetic */ CleanChattingOldUI f292382e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(CleanChattingOldUI cleanChattingOldUI, String[] strArr, int i16) {
        super(strArr, i16);
        this.f292382e = cleanChattingOldUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public boolean d(int i16) {
        this.f292382e.f90362z = true;
        this.f292382e.f90359w = i16;
        rd5.u0 u0Var = rd5.t0.f344539d;
        final CleanChattingOldUI cleanChattingOldUI = this.f292382e;
        ((rd5.t0) u0Var).b(new Runnable() { // from class: ko1.q4$$a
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
