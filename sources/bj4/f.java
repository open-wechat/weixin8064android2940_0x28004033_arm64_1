package bj4;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.t0;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;

/* loaded from: classes10.dex */
public final class f extends t0 {

    /* renamed from: b */
    public final /* synthetic */ SosSimilarUI f16539b;

    /* renamed from: c */
    public final /* synthetic */ GridLayoutManager f16540c;

    public f(SosSimilarUI sosSimilarUI, GridLayoutManager gridLayoutManager) {
        this.f16539b = sosSimilarUI;
        this.f16540c = gridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        int itemViewType = ((vt4.a) this.f16539b.f172015f).getItemViewType(i16);
        if (itemViewType != 100) {
            switch (itemViewType) {
                case 104:
                case 105:
                case 106:
                case 107:
                    break;
                default:
                    return 1;
            }
        }
        return this.f16540c.f7537w;
    }
}
