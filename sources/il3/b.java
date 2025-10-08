package il3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends h3 {

    /* renamed from: d */
    public final TextView f270823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.oko);
        o.f(viewFindViewById, "findViewById(...)");
        this.f270823d = (TextView) viewFindViewById;
    }
}
