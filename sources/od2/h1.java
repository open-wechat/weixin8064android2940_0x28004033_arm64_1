package od2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class h1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final CheckBox f318213d;

    /* renamed from: e */
    public final TextView f318214e;

    /* renamed from: f */
    public final WeImageView f318215f;

    /* renamed from: g */
    public final TextView f318216g;

    /* renamed from: h */
    public final TextView f318217h;

    /* renamed from: i */
    public final TextView f318218i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(j1 j1Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318213d = (CheckBox) itemView.findViewById(R.id.mxc);
        this.f318214e = (TextView) itemView.findViewById(R.id.my0);
        this.f318215f = (WeImageView) itemView.findViewById(R.id.mxz);
        this.f318216g = (TextView) itemView.findViewById(R.id.mxs);
        this.f318217h = (TextView) itemView.findViewById(R.id.mya);
        this.f318218i = (TextView) itemView.findViewById(R.id.rb3);
    }
}
