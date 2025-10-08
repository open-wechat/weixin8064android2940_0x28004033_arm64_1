package rt2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public final class h extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        AlbumPreviewUI albumPreviewUI = activity instanceof AlbumPreviewUI ? (AlbumPreviewUI) activity : null;
        if (albumPreviewUI != null) {
            qt2.a aVar = albumPreviewUI.f130129m;
            RecyclerView recyclerView = albumPreviewUI.f130124f;
            aVar.A = true;
            recyclerView.P(aVar.C);
        }
    }
}
