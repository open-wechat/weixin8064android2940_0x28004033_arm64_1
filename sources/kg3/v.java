package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class v extends h3 {

    /* renamed from: d */
    public final ig3.j f289371d;

    /* renamed from: e */
    public final Context f289372e;

    /* renamed from: f */
    public final View f289373f;

    /* renamed from: g */
    public final TextView f289374g;

    /* renamed from: h */
    public final ImageView f289375h;

    /* renamed from: i */
    public final RecyclerView f289376i;

    /* renamed from: m */
    public final View f289377m;

    /* renamed from: n */
    public final View f289378n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ig3.j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f289371d = adapter;
        this.f289372e = adapter.f269964d;
        this.f289373f = itemView.findViewById(R.id.snu);
        this.f289374g = (TextView) itemView.findViewById(R.id.cb9);
        this.f289375h = (ImageView) itemView.findViewById(R.id.snt);
        this.f289376i = (RecyclerView) itemView.findViewById(R.id.cb3);
        this.f289377m = itemView.findViewById(R.id.cb1);
        this.f289378n = itemView.findViewById(R.id.cbi);
    }
}
