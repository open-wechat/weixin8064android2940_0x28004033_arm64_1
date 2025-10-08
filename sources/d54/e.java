package d54;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import tw4.t7;

/* loaded from: classes.dex */
public final class e implements t7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f208212a;

    public e(Context context) {
        this.f208212a = context;
    }

    @Override // tw4.t7
    public final void a(View view) {
        TextView textView;
        WeImageView weImageView = view != null ? (WeImageView) view.findViewById(R.id.f43532oe2) : null;
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.icons_outlined_done);
        }
        if (view == null || (textView = (TextView) view.findViewById(R.id.f43533oe3)) == null) {
            return;
        }
        textView.setTextSize(0, is4.a.f(this.f208212a, R.dimen.f36443b3));
    }
}
