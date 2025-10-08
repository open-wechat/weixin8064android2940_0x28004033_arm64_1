package m92;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends a {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f303623d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f303624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f303623d = (TextView) itemView.findViewById(R.id.gzd);
        this.f303624e = (TextView) itemView.findViewById(R.id.r1h);
    }
}
