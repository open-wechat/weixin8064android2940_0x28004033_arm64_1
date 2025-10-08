package gq0;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetContentDescView f255343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(SetContentDescView setContentDescView) {
        super(0);
        this.f255343d = setContentDescView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f255343d.findViewById(R.id.qb6);
    }
}
