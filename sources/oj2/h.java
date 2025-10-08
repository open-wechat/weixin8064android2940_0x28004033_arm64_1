package oj2;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes2.dex */
public final class h extends e {

    /* renamed from: d, reason: collision with root package name */
    public final List f320252d;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(AppCompatActivity activity, Fragment fragment, List weImageDatas, String str, int i16, i iVar) {
        String name = (i16 & 8) != 0 ? "" : str;
        o.g(activity, "activity");
        o.g(weImageDatas, "weImageDatas");
        o.g(name, "name");
        super(activity, fragment, null, null, name, 8, null);
        this.f320252d = weImageDatas;
    }

    @Override // oj2.b
    public void a() {
        KeyEvent.Callback callbackFindViewById;
        for (l lVar : this.f320252d) {
            int iIntValue = ((Number) lVar.f319907d).intValue();
            Fragment fragment = this.f320248b;
            if (fragment != null) {
                View view = fragment.getView();
                callbackFindViewById = view != null ? view.findViewById(iIntValue) : null;
            } else {
                callbackFindViewById = this.f320247a.findViewById(iIntValue);
            }
            WeImageView weImageView = callbackFindViewById instanceof WeImageView ? (WeImageView) callbackFindViewById : null;
            if (weImageView != null) {
                weImageView.setImageResource(((Number) lVar.f319908e).intValue());
            }
        }
    }
}
