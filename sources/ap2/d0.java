package ap2;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.UnchangeTextView;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class d0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final UnchangeTextView f8504d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f8505e;

    /* renamed from: f, reason: collision with root package name */
    public final UnchangeTextView f8506f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f8507g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        UnchangeTextView unchangeTextView = (UnchangeTextView) itemView.findViewById(R.id.btz);
        this.f8504d = unchangeTextView;
        this.f8505e = (WeImageView) itemView.findViewById(R.id.f40392bu3);
        UnchangeTextView unchangeTextView2 = (UnchangeTextView) itemView.findViewById(R.id.btx);
        this.f8506f = unchangeTextView2;
        this.f8507g = (WeImageView) itemView.findViewById(R.id.bty);
        kotlin.jvm.internal.o.d(unchangeTextView);
        sj.a(unchangeTextView);
        kotlin.jvm.internal.o.d(unchangeTextView2);
        sj.a(unchangeTextView2);
    }
}
