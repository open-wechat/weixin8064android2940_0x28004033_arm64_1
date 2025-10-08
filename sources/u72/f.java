package u72;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final CheckBox f370731d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f370732e;

    /* renamed from: f, reason: collision with root package name */
    public final View f370733f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f370731d = (CheckBox) itemView.findViewById(R.id.qcz);
        this.f370732e = (TextView) itemView.findViewById(R.id.f42004qd1);
        this.f370733f = itemView.findViewById(R.id.f42003qd0);
    }
}
