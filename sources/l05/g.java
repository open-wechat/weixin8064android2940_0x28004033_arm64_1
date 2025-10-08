package l05;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g extends yp4.b {

    /* renamed from: m, reason: collision with root package name */
    public View f295076m;

    public g(Context context) {
        super(context);
        g();
    }

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.f44541t7;
    }

    @Override // yp4.b
    public void i(View view) {
        if (view != null) {
            this.f295076m = view.findViewById(R.id.kh7);
            ((TextView) view.findViewById(R.id.g_u)).setText(((Context) this.f438412g.get()).getString(R.string.b1q));
        }
    }
}
