package dv1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import wq4.dw3;

/* loaded from: classes10.dex */
public abstract class h extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f216482d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f216483e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f216482d = (ImageView) itemView.findViewById(R.id.da9);
        this.f216483e = (TextView) itemView.findViewById(R.id.da_);
        itemView.setOnClickListener(new g(this, lVar, itemView));
    }

    public abstract void h(int i16, dw3 dw3Var);
}
