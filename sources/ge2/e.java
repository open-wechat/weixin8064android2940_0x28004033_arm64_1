package ge2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f237732d;

    /* renamed from: e, reason: collision with root package name */
    public final View f237733e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f237734f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f237735g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f237736h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f237732d = itemView.findViewById(R.id.rnz);
        this.f237733e = itemView.findViewById(R.id.rnm);
        this.f237734f = (LinearLayout) itemView.findViewById(R.id.rno);
        this.f237735g = (TextView) itemView.findViewById(R.id.rnx);
        this.f237736h = (TextView) itemView.findViewById(R.id.rnl);
    }
}
