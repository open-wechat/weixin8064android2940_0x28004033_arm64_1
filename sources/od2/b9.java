package od2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b9 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final CheckBox f318031d;

    /* renamed from: e */
    public final TextView f318032e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(d9 d9Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        CheckBox checkBox = (CheckBox) itemView.findViewById(R.id.plv);
        this.f318031d = checkBox;
        this.f318032e = (TextView) itemView.findViewById(R.id.pm0);
        checkBox.setClickable(false);
    }
}
