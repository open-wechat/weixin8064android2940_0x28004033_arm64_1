package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;

/* loaded from: classes10.dex */
public class h4 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CleanChattingDetailUI f292034b;

    public h4(CleanChattingDetailUI cleanChattingDetailUI) {
        this.f292034b = cleanChattingDetailUI;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        return this.f292034b.W.getItemViewType(i16) == 1 ? 4 : 1;
    }
}
