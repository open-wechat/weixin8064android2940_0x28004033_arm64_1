package y45;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMCollapsibleTextView;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMCollapsibleTextView f429896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MMCollapsibleTextView mMCollapsibleTextView) {
        super(0);
        this.f429896d = mMCollapsibleTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f429896d.findViewById(R.id.c18);
    }
}
