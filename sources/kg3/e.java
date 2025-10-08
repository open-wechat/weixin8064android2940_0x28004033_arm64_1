package kg3;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class e extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ig3.j f289222d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f289223e;

    /* renamed from: f, reason: collision with root package name */
    public final View f289224f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View itemView, ig3.j outAdapter, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        this.f289222d = outAdapter;
        this.f289223e = itemView.getContext();
        this.f289224f = itemView.findViewById(R.id.tle);
    }
}
