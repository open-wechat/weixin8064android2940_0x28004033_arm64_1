package qt2;

import android.content.Context;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.view.recyclerview.ObservableGridLayoutManager;

/* loaded from: classes10.dex */
public class m0 extends ObservableGridLayoutManager {
    public final /* synthetic */ int E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AlbumPreviewUI albumPreviewUI, Context context, int i16, int i17) {
        super(context, i16);
        this.E = i17;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int G(androidx.recyclerview.widget.e3 e3Var) {
        int i16 = this.E;
        return i16 != 0 ? i16 : super.G(e3Var);
    }
}
