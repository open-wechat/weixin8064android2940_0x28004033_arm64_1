package uw0;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class d0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f376301d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f376302e;

    /* renamed from: f, reason: collision with root package name */
    public final View f376303f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f376301d = (TextView) view.findViewById(R.id.nre);
        this.f376302e = (TextView) view.findViewById(R.id.nhj);
        this.f376303f = view.findViewById(R.id.ofy);
    }
}
