package c44;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class i extends h {

    /* renamed from: m, reason: collision with root package name */
    public final TextView f19553m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, b callback, int i16) {
        super(context, callback, i16, null, 0);
        o.g(context, "context");
        o.g(callback, "callback");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45548cy4, (ViewGroup) getContainerView(), false);
        View viewFindViewById = viewInflate.findViewById(R.id.f40816dg0);
        o.f(viewFindViewById, "findViewById(...)");
        this.f19553m = (TextView) viewFindViewById;
        this.f19552i.addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // c44.h
    public String e() {
        return "";
    }
}
