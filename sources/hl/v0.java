package hl;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f263014a;

    /* renamed from: b, reason: collision with root package name */
    public WxRecyclerView f263015b;

    public v0(View view) {
        this.f263014a = view;
    }

    public WxRecyclerView a() {
        if (this.f263015b == null) {
            this.f263015b = (WxRecyclerView) this.f263014a.findViewById(R.id.rgy);
        }
        return this.f263015b;
    }
}
