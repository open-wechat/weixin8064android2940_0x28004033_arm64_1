package y45;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMCollapsibleTextView;

/* loaded from: classes7.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMCollapsibleTextView f429907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(MMCollapsibleTextView mMCollapsibleTextView) {
        super(0);
        this.f429907d = mMCollapsibleTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f429907d.findViewById(R.id.cgu);
    }
}
