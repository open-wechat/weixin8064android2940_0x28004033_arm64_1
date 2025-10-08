package jh2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f280033d;

    /* renamed from: e, reason: collision with root package name */
    public final View f280034e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f280033d = (TextView) itemView.findViewById(R.id.nqn);
        this.f280034e = itemView.findViewById(R.id.nqm);
    }
}
