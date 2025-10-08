package hl;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public class u1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262985a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262986b;

    /* renamed from: c, reason: collision with root package name */
    public WxRecyclerView f262987c;

    public u1(View view) {
        this.f262985a = view;
    }

    public WxRecyclerView a() {
        if (this.f262987c == null) {
            this.f262987c = (WxRecyclerView) this.f262985a.findViewById(R.id.lqa);
        }
        return this.f262987c;
    }
}
