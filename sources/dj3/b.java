package dj3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f211935d;

    /* renamed from: e, reason: collision with root package name */
    public final View f211936e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f211937f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.e4x);
        o.f(viewFindViewById, "findViewById(...)");
        this.f211935d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.e4g);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f211936e = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.e4n);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f211937f = (TextView) viewFindViewById3;
    }
}
