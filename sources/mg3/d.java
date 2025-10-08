package mg3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class d extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f304882d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f304883e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f304884f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f304882d = (TextView) itemView.findViewById(R.id.f40020a74);
        this.f304883e = (ImageView) itemView.findViewById(R.id.a6z);
        this.f304884f = (TextView) itemView.findViewById(R.id.a6y);
    }
}
