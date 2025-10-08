package ie2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f269592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(View view) {
        super(0);
        this.f269592d = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        View view = this.f269592d;
        View viewFindViewById = view.findViewById(R.id.f40208b20);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = view.findViewById(R.id.f40209b21);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(R.id.f40210b22);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        return new ImageView[]{viewFindViewById, viewFindViewById2, viewFindViewById3};
    }
}
