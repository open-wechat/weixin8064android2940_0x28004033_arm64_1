package se2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f354995d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f354996e;

    /* renamed from: f, reason: collision with root package name */
    public final View f354997f;

    /* renamed from: g, reason: collision with root package name */
    public final View f354998g;

    /* renamed from: h, reason: collision with root package name */
    public final View f354999h;

    /* renamed from: i, reason: collision with root package name */
    public final a0 f355000i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f354995d = (ImageView) itemView.findViewById(R.id.a9m);
        this.f354996e = (TextView) itemView.findViewById(R.id.kbf);
        this.f354997f = itemView.findViewById(R.id.q6w);
        this.f354998g = itemView.findViewById(R.id.q39);
        View viewFindViewById = itemView.findViewById(R.id.q6y);
        this.f354999h = viewFindViewById;
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f355000i = new a0(viewFindViewById);
    }
}
