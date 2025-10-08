package hl;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f263055a;

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f263056b;

    /* renamed from: c, reason: collision with root package name */
    public FrameLayout f263057c;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f263058d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f263059e;

    public y0(View view) {
        this.f263055a = view;
    }

    public FrameLayout a() {
        if (this.f263058d == null) {
            this.f263058d = (FrameLayout) this.f263055a.findViewById(R.id.b0y);
        }
        return this.f263058d;
    }

    public FrameLayout b() {
        if (this.f263059e == null) {
            this.f263059e = (FrameLayout) this.f263055a.findViewById(R.id.f40204si3);
        }
        return this.f263059e;
    }

    public FrameLayout c() {
        if (this.f263056b == null) {
            this.f263056b = (FrameLayout) this.f263055a.findViewById(R.id.f40207si5);
        }
        return this.f263056b;
    }
}
