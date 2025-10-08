package qc2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class q extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f335508d;

    /* renamed from: e, reason: collision with root package name */
    public final MMEditText f335509e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f335510f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f335511g;

    /* renamed from: h, reason: collision with root package name */
    public final CheckBox f335512h;

    /* renamed from: i, reason: collision with root package name */
    public final View f335513i;

    /* renamed from: m, reason: collision with root package name */
    public final View f335514m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f335515n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f335508d = (ImageView) itemView.findViewById(R.id.f28);
        this.f335509e = (MMEditText) itemView.findViewById(R.id.f41208f25);
        this.f335510f = (TextView) itemView.findViewById(R.id.f26);
        this.f335511g = (TextView) itemView.findViewById(R.id.f27);
        this.f335512h = (CheckBox) itemView.findViewById(R.id.f41203f20);
        this.f335513i = itemView.findViewById(R.id.f41205f22);
        this.f335514m = itemView.findViewById(R.id.f41206f23);
        this.f335515n = (WeImageView) itemView.findViewById(R.id.f41207f24);
    }
}
