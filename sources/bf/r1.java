package bf;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class r1 extends h3 {

    /* renamed from: d */
    public final TextView f14976d;

    /* renamed from: e */
    public final FrameLayout f14977e;

    /* renamed from: f */
    public final ProgressBar f14978f;

    /* renamed from: g */
    public final ImageView f14979g;

    /* renamed from: h */
    public final TextView f14980h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(v1 v1Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.omb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f14976d = textView;
        View viewFindViewById2 = itemView.findViewById(R.id.g7o);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f14977e = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.kt1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f14978f = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.hkz);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f14979g = imageView;
        View viewFindViewById5 = itemView.findViewById(R.id.olh);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.f14980h = textView2;
        imageView.setImageResource(R.raw.cast_successful);
        qd1.m.f335553l.a(itemView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.s(textView, 1);
        g4.x0.s(textView2, 1);
    }
}
