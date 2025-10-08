package wk2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f392962a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f392963b;

    /* renamed from: c, reason: collision with root package name */
    public q0 f392964c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f392965d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f392966e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f392967f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f392968g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f392969h;

    public m0(View root, boolean z16) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f392962a = root;
        this.f392963b = z16;
        TextView textView = (TextView) root.findViewById(R.id.obc);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(textView);
        fVar.k(textView, 14.0f, false);
        this.f392965d = textView;
        this.f392966e = (WeImageView) root.findViewById(R.id.jqq);
        this.f392967f = (LinearLayout) root.findViewById(R.id.f39432lf);
        this.f392968g = (LinearLayout) root.findViewById(R.id.f42235jb3);
        this.f392969h = (LinearLayout) root.findViewById(R.id.qfn);
    }
}
