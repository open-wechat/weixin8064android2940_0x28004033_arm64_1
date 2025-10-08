package hl;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public class a2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262476a;

    /* renamed from: b, reason: collision with root package name */
    public WxRecyclerView f262477b;

    public a2(View view) {
        this.f262476a = view;
    }

    public WxRecyclerView a() {
        if (this.f262477b == null) {
            this.f262477b = (WxRecyclerView) this.f262476a.findViewById(R.id.lqa);
        }
        return this.f262477b;
    }
}
