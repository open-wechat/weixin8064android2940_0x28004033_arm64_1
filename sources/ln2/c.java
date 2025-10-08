package ln2;

import android.view.View;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;
import wq4.dw3;

/* loaded from: classes10.dex */
public abstract class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f298837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f298837d = fVar;
        itemView.setOnClickListener(new b(this, fVar));
    }

    public void h(int i16, dw3 info) {
        o.g(info, "info");
        this.itemView.setSelected(i16 == this.f298837d.f298843e);
    }
}
