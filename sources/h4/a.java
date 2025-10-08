package h4;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes12.dex */
public final class a extends ClickableSpan {

    /* renamed from: d */
    public final int f258856d;

    /* renamed from: e */
    public final l f258857e;

    /* renamed from: f */
    public final int f258858f;

    public a(int i16, l lVar, int i17) {
        this.f258856d = i16;
        this.f258857e = lVar;
        this.f258858f = i17;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f258856d);
        this.f258857e.f258879a.performAction(this.f258858f, bundle);
    }
}
