package hl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262668a;

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f262669b;

    public i0(View view) {
        this.f262668a = view;
    }

    public static i0 a(Context context) {
        return new i0(LayoutInflater.from(context).inflate(R.layout.e8s, (ViewGroup) null));
    }

    public FrameLayout b() {
        if (this.f262669b == null) {
            this.f262669b = (FrameLayout) this.f262668a.findViewById(R.id.cgz);
        }
        return this.f262669b;
    }
}
