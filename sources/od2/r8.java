package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class r8 implements tw4.t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final r8 f318523a = new r8();

    @Override // tw4.t7
    public final void a(View view) {
        WeImageView weImageView;
        TextView textView;
        if (view != null && (textView = (TextView) view.findViewById(R.id.f43533oe3)) != null) {
            textView.setTextSize(1, 14.0f);
        }
        if (view == null || (weImageView = (WeImageView) view.findViewById(R.id.f43532oe2)) == null) {
            return;
        }
        weImageView.setImageResource(R.raw.icons_filled_error);
    }
}
