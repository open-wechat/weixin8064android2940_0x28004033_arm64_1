package hl;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;

/* loaded from: classes3.dex */
public class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262502a;

    /* renamed from: b, reason: collision with root package name */
    public MultiCodeMaskView f262503b;

    public b1(View view) {
        this.f262502a = view;
    }

    public MultiCodeMaskView a() {
        if (this.f262503b == null) {
            this.f262503b = (MultiCodeMaskView) this.f262502a.findViewById(R.id.jun);
        }
        return this.f262503b;
    }
}
