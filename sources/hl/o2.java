package hl;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262841a;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f262842b;

    public o2(View view) {
        this.f262841a = view;
    }

    public RecyclerView a() {
        if (this.f262842b == null) {
            this.f262842b = (RecyclerView) this.f262841a.findViewById(R.id.m5r);
        }
        return this.f262842b;
    }
}
