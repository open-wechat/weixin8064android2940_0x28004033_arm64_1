package vl2;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;
import y32.p0;

/* loaded from: classes2.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f384295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f384295d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f384295d.findViewById(R.id.g3x);
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.g1u);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(R.id.g1u)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        return new p0(relativeLayout, textView, relativeLayout);
    }
}
