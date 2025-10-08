package oj2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class g extends e {

    /* renamed from: d, reason: collision with root package name */
    public Integer f320251d;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(AppCompatActivity activity, Fragment fragment, Integer num, List list, String str, int i16, i iVar) {
        Integer num2 = (i16 & 4) != 0 ? null : num;
        List list2 = (i16 & 8) != 0 ? null : list;
        String name = (i16 & 16) != 0 ? "" : str;
        o.g(activity, "activity");
        o.g(name, "name");
        super(activity, fragment, list2, null, name, 8, null);
        this.f320251d = num2;
    }

    @Override // oj2.b
    public void a() {
        WeImageView weImageView;
        for (View view : this.f320249c) {
            Integer num = this.f320251d;
            if (num != null) {
                int iIntValue = num.intValue();
                weImageView = view instanceof WeImageView ? (WeImageView) view : null;
                if (weImageView != null) {
                    weImageView.setIconColor(iIntValue);
                }
            } else {
                boolean z16 = view instanceof WeImageView;
                WeImageView weImageView2 = z16 ? (WeImageView) view : null;
                if (weImageView2 != null) {
                    weImageView2.setIconColor(0);
                }
                weImageView = z16 ? (WeImageView) view : null;
                if (weImageView != null) {
                    weImageView.clearColorFilter();
                }
            }
        }
    }
}
