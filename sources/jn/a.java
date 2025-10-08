package jn;

import com.tencent.mm.R;
import com.tencent.mm.chatting.widget.MaskContentMvvmView;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaskContentMvvmView f281378d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MaskContentMvvmView maskContentMvvmView) {
        super(0);
        this.f281378d = maskContentMvvmView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f281378d.findViewById(R.id.chj);
    }
}
