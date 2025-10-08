package uh2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f extends kh0.d {

    /* renamed from: b, reason: collision with root package name */
    public final TextView f372994b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f372995c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f372996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f372994b = (TextView) itemView.findViewById(R.id.s0j);
        this.f372995c = (ImageView) itemView.findViewById(R.id.s0i);
        this.f372996d = (TextView) itemView.findViewById(R.id.s0k);
    }
}
