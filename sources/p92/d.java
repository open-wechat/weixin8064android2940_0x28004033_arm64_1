package p92;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f325826d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f325827e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f325826d = (TextView) itemView.findViewById(R.id.f_l);
        this.f325827e = (WeImageView) itemView.findViewById(R.id.f_k);
    }
}
