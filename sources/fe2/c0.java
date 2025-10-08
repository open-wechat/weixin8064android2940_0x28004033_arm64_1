package fe2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(l5 l5Var) {
        super(0);
        this.f228042d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228042d.f389183c;
        View viewFindViewById = cVar != null ? cVar.findViewById(R.id.f7s) : null;
        if (viewFindViewById != null) {
            oj.o0(((TextView) viewFindViewById.findViewById(R.id.f7u)).getPaint(), 0.8f);
        }
        return viewFindViewById;
    }
}
