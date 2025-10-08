package y45;

import androidx.constraintlayout.widget.Placeholder;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMCollapsibleTextView;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMCollapsibleTextView f429952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(MMCollapsibleTextView mMCollapsibleTextView) {
        super(0);
        this.f429952d = mMCollapsibleTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return (Placeholder) this.f429952d.findViewById(R.id.kwa);
    }
}
