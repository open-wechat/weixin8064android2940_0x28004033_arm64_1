package le1;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class d extends FrameLayout implements n, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f297947d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f297948e;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f297949f;

    /* renamed from: g, reason: collision with root package name */
    public ViewPropertyAnimator f297950g;

    /* renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f297951h;

    public d(Context context) {
        super(context);
        this.f297948e = new a(this);
        this.f297949f = new q3(Looper.getMainLooper());
        LayoutInflater.from(context).inflate(R.layout.f44188h1, (ViewGroup) this, true);
        this.f297947d = (TextView) findViewById(R.id.obc);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandNewBanAlert", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandNewBanAlert", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
