package y45;

import com.tencent.mm.ui.widget.MMCollapsibleTextView;

/* loaded from: classes7.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMCollapsibleTextView f429936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(MMCollapsibleTextView mMCollapsibleTextView) {
        super(0);
        this.f429936d = mMCollapsibleTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f429936d.getContext().getResources();
    }
}
