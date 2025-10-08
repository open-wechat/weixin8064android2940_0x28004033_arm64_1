package kg3;

import android.view.View;
import androidx.recyclerview.widget.h3;
import wq4.b5;

/* loaded from: classes13.dex */
public abstract class a extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ig3.j f289164d;

    /* renamed from: e, reason: collision with root package name */
    public final b5 f289165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289164d = outAdapter;
        this.f289165e = baseInfo;
        setIsRecyclable(false);
    }

    public abstract void h(c cVar, int i16, ig3.f fVar, boolean z16);
}
