package iq4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class b extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f272026d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f272027e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f272028f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f272029g;

    /* renamed from: h, reason: collision with root package name */
    public final CheckBox f272030h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f272031i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f272032m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.jec);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f272026d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.f42251je0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f272027e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.orq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f272028f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.ors);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f272029g = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.jdh);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f272030h = (CheckBox) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.jdn);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f272031i = (TextView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.jeb);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f272032m = (TextView) viewFindViewById7;
    }
}
