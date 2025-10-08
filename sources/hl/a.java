package hl;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final View f262453a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262454b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f262455c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f262456d;

    /* renamed from: e, reason: collision with root package name */
    public NestedScrollView f262457e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerView f262458f;

    /* renamed from: g, reason: collision with root package name */
    public WxRecyclerView f262459g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f262460h;

    public a(View view) {
        this.f262453a = view;
    }

    public LinearLayout a() {
        if (this.f262460h == null) {
            this.f262460h = (LinearLayout) this.f262453a.findViewById(R.id.sdj);
        }
        return this.f262460h;
    }

    public WxRecyclerView b() {
        if (this.f262458f == null) {
            this.f262458f = (WxRecyclerView) this.f262453a.findViewById(R.id.sdk);
        }
        return this.f262458f;
    }
}
