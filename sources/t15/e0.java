package t15;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.matrix.MatrixSettingHeaderPreference;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ MatrixSettingHeaderPreference f360255d;

    public e0(MatrixSettingHeaderPreference matrixSettingHeaderPreference, ImageView imageView) {
        this.f360255d = matrixSettingHeaderPreference;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/matrix/MatrixSettingHeaderPreference$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        this.f360255d.getClass();
        a.i(true, this, "com/tencent/mm/ui/matrix/MatrixSettingHeaderPreference$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
