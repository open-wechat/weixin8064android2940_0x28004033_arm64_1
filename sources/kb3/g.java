package kb3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class g extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f288200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ViewGroup parent) {
        super(new View(parent.getContext()));
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f288200d = parent;
        View view = this.itemView;
        Context context = view.getContext();
        Object obj = u3.j.f369215a;
        Drawable drawableB = u3.e.b(context, R.drawable.ary);
        kotlin.jvm.internal.o.d(drawableB);
        view.setBackground(drawableB);
    }
}
