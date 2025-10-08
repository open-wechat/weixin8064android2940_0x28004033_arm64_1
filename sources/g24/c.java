package g24;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f235239d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f235240e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235239d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f235240e = textView;
        ah0.v.c(textView);
    }
}
