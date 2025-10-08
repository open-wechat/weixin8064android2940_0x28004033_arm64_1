package sc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class p extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f354722d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f354723e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f354724f;

    /* renamed from: g, reason: collision with root package name */
    public final View f354725g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f44167g1, parent, false));
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f354722d = (ImageView) this.itemView.findViewById(R.id.a18);
        this.f354723e = (TextView) this.itemView.findViewById(R.id.a1q);
        this.f354724f = (TextView) this.itemView.findViewById(R.id.f39816w1);
        this.f354725g = this.itemView.findViewById(R.id.d1y);
    }
}
