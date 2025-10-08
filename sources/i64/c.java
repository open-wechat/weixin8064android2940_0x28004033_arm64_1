package i64;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCircleIconLayout;
import kotlin.jvm.internal.o;
import t54.d0;
import t54.e0;

/* loaded from: classes10.dex */
public final class c extends h3 {

    /* renamed from: d */
    public final View f267384d;

    /* renamed from: e */
    public final TextView f267385e;

    /* renamed from: f */
    public final TextStatusCircleIconLayout f267386f;

    /* renamed from: g */
    public final View f267387g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f267384d = itemView;
        this.f267385e = (TextView) itemView.findViewById(R.id.qdk);
        this.f267386f = (TextStatusCircleIconLayout) itemView.findViewById(R.id.qdj);
        View viewFindViewById = itemView.findViewById(R.id.qdl);
        this.f267387g = viewFindViewById;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        d0 d0Var = e0.f361620c;
        int i16 = e0.f361621d;
        if (i16 != 0) {
            layoutParams2.width = i16;
        }
        viewFindViewById.setLayoutParams(layoutParams2);
    }
}
