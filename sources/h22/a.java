package h22;

import android.content.res.Resources;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends e22.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        b();
    }

    @Override // e22.b
    public void a(int i16, String str) throws Resources.NotFoundException {
        TextView textView = this.f218016d;
        AppCompatActivity appCompatActivity = this.f218013a;
        if (textView != null) {
            if (str == null) {
                str = appCompatActivity.getResources().getString(R.string.eqa);
            }
            textView.setText(str);
        }
        TextView textView2 = this.f218017e;
        if (textView2 != null) {
            textView2.setText(appCompatActivity.getResources().getString(R.string.eqb));
        }
        Button button = this.f218014b;
        if (button != null) {
            button.setTextColor(appCompatActivity.getResources().getColor(R.color.Brand_BG_100));
        }
    }
}
