package th1;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class a0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final CheckBox f364403d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f364404e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f364405f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f364406g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f364407h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(View v16) {
        super(v16);
        kotlin.jvm.internal.o.g(v16, "v");
        View viewFindViewById = v16.findViewById(R.id.f40540so0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f364403d = (CheckBox) viewFindViewById;
        View viewFindViewById2 = v16.findViewById(R.id.snz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f364404e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = v16.findViewById(R.id.f40543so3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f364405f = (TextView) viewFindViewById3;
        View viewFindViewById4 = v16.findViewById(R.id.f40541so1);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f364406g = (TextView) viewFindViewById4;
        View viewFindViewById5 = v16.findViewById(R.id.f40542so2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f364407h = (WeImageView) viewFindViewById5;
    }
}
