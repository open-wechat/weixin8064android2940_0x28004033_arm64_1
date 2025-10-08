package jn;

import com.tencent.mm.R;
import com.tencent.mm.chatting.widget.MaskContentMvvmView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaskContentMvvmView f281379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MaskContentMvvmView maskContentMvvmView) {
        super(0);
        this.f281379d = maskContentMvvmView;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f281379d.findViewById(R.id.tg9);
    }
}
