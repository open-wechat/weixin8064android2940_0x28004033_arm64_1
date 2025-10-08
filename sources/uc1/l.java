package uc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class l extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f372058d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f372059e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f372060f;

    /* renamed from: g, reason: collision with root package name */
    public final View f372061g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f44173g7, parent, false));
        o.g(parent, "parent");
        this.f372058d = (TextView) this.itemView.findViewById(R.id.mal);
        this.f372059e = (TextView) this.itemView.findViewById(R.id.ky6);
        this.f372060f = (TextView) this.itemView.findViewById(R.id.f43482o81);
        this.f372061g = this.itemView.findViewById(R.id.au_);
    }
}
