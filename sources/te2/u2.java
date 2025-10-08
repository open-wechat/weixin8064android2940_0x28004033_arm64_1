package te2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class u2 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f364078d;

    /* renamed from: e, reason: collision with root package name */
    public final MMEditText f364079e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f364080f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f364081g;

    /* renamed from: h, reason: collision with root package name */
    public final CheckBox f364082h;

    /* renamed from: i, reason: collision with root package name */
    public final View f364083i;

    /* renamed from: m, reason: collision with root package name */
    public final View f364084m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f364085n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f364078d = (ImageView) itemView.findViewById(R.id.f28);
        this.f364079e = (MMEditText) itemView.findViewById(R.id.f41208f25);
        this.f364080f = (TextView) itemView.findViewById(R.id.f26);
        this.f364081g = (TextView) itemView.findViewById(R.id.f27);
        this.f364082h = (CheckBox) itemView.findViewById(R.id.f41203f20);
        this.f364083i = itemView.findViewById(R.id.f41205f22);
        this.f364084m = itemView.findViewById(R.id.f41206f23);
        this.f364085n = (WeImageView) itemView.findViewById(R.id.f41207f24);
    }
}
