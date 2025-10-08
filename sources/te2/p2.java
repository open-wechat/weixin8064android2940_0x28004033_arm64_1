package te2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class p2 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f364035d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f364036e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f364037f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f364035d = (TextView) itemView.findViewById(R.id.ir5);
        this.f364036e = (TextView) itemView.findViewById(R.id.f42121ir3);
        this.f364037f = (WeImageView) itemView.findViewById(R.id.f42122ir4);
    }
}
