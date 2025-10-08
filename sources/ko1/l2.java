package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI;
import com.tencent.mm.ui.widget.dialog.k2;

/* loaded from: classes7.dex */
public class l2 extends k2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanChattingBaseUI f292204e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(CleanChattingBaseUI cleanChattingBaseUI, String[] strArr, int i16) {
        super(strArr, i16);
        this.f292204e = cleanChattingBaseUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public boolean d(int i16) {
        CleanChattingBaseUI cleanChattingBaseUI = this.f292204e;
        cleanChattingBaseUI.E = true;
        cleanChattingBaseUI.f90323y = i16;
        cleanChattingBaseUI.N6(0, i16);
        super.d(i16);
        return true;
    }
}
