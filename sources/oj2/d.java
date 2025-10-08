package oj2;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d extends e {

    /* renamed from: d, reason: collision with root package name */
    public int f320246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity, Fragment fragment, int i16, List list) {
        super(activity, fragment, list, null, null, 24, null);
        o.g(activity, "activity");
        this.f320246d = i16;
    }

    @Override // oj2.b
    public void a() {
        for (View view : this.f320249c) {
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(this.f320246d);
            } else if (view instanceof NeatTextView) {
                ((NeatTextView) view).setTextColor(this.f320246d);
            }
        }
    }
}
