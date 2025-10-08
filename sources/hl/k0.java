package hl;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262751a;

    /* renamed from: b, reason: collision with root package name */
    public WxRecyclerView f262752b;

    public k0(View view) {
        this.f262751a = view;
    }

    public WxRecyclerView a() {
        if (this.f262752b == null) {
            this.f262752b = (WxRecyclerView) this.f262751a.findViewById(R.id.rat);
        }
        return this.f262752b;
    }
}
