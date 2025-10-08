package hl;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262897a;

    /* renamed from: b, reason: collision with root package name */
    public Button f262898b;

    /* renamed from: c, reason: collision with root package name */
    public Button f262899c;

    /* renamed from: d, reason: collision with root package name */
    public Button f262900d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f262901e;

    public r1(View view) {
        this.f262897a = view;
    }

    public WxRecyclerView a() {
        if (this.f262901e == null) {
            this.f262901e = (WxRecyclerView) this.f262897a.findViewById(R.id.lqa);
        }
        return this.f262901e;
    }
}
