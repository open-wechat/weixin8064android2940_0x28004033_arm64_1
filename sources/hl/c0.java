package hl;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class c0 {

    /* renamed from: a */
    public final View f262521a;

    /* renamed from: b */
    public TextView f262522b;

    /* renamed from: c */
    public RecyclerView f262523c;

    /* renamed from: d */
    public TextView f262524d;

    /* renamed from: e */
    public ConstraintLayout f262525e;

    /* renamed from: f */
    public TextView f262526f;

    public c0(View view) {
        this.f262521a = view;
    }

    public RecyclerView a() {
        if (this.f262523c == null) {
            this.f262523c = (RecyclerView) this.f262521a.findViewById(R.id.s39);
        }
        return this.f262523c;
    }
}
