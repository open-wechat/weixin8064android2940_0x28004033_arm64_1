package jn;

import com.tencent.mm.R;
import com.tencent.mm.chatting.widget.MaskContentMvvmView;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaskContentMvvmView f281380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MaskContentMvvmView maskContentMvvmView) {
        super(0);
        this.f281380d = maskContentMvvmView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f281380d.findViewById(R.id.jbx);
    }
}
