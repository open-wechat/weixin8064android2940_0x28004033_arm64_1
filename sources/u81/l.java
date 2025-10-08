package u81;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class l extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f371379d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressBar f371380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.opp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f371379d = textView;
        View viewFindViewById2 = itemView.findViewById(R.id.f42623kt2);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f371380e = (ProgressBar) viewFindViewById2;
        qd1.m.f335553l.a(itemView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        WeakHashMap weakHashMap = o1.f235921a;
        g4.x0.s(textView, 1);
    }
}
