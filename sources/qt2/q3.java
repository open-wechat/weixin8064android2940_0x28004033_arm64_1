package qt2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes3.dex */
public class q3 extends androidx.recyclerview.widget.m2 {
    public q3(ImagePreviewUI imagePreviewUI) {
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int dimension = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36677hf);
        int i16 = dimension / 2;
        rect.left = i16;
        rect.bottom = dimension;
        rect.top = dimension;
        rect.right = i16;
    }
}
