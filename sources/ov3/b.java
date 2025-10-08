package ov3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f322680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f322680d = itemView instanceof TextView ? (TextView) itemView : null;
    }
}
