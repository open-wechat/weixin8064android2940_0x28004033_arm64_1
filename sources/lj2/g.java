package lj2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g extends h3 {

    /* renamed from: d */
    public final TextView f298346d;

    /* renamed from: e */
    public final TextView f298347e;

    /* renamed from: f */
    public final View f298348f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f298346d = (TextView) itemView.findViewById(R.id.obc);
        this.f298347e = (TextView) itemView.findViewById(R.id.cgi);
        this.f298348f = itemView.findViewById(R.id.a4f);
    }
}
