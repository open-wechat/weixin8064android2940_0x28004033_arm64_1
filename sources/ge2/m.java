package ge2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f237755d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f237756e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f237757f;

    /* renamed from: g, reason: collision with root package name */
    public final View f237758g;

    /* renamed from: h, reason: collision with root package name */
    public final View f237759h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f237755d = itemView.findViewById(R.id.f41361ro4);
        this.f237756e = (TextView) itemView.findViewById(R.id.ro8);
        this.f237757f = (TextView) itemView.findViewById(R.id.ro5);
        this.f237758g = itemView.findViewById(R.id.ro7);
        this.f237759h = itemView.findViewById(R.id.ro6);
    }
}
