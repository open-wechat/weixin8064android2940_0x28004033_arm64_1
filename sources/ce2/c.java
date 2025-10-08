package ce2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f23189d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f23190e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f23191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f23189d = (TextView) itemView.findViewById(R.id.ir5);
        this.f23190e = (TextView) itemView.findViewById(R.id.f42121ir3);
        this.f23191f = (WeImageView) itemView.findViewById(R.id.f42122ir4);
    }
}
