package jn;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.widget.MaskContentMvvmView;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaskContentMvvmView f281381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MaskContentMvvmView maskContentMvvmView) {
        super(0);
        this.f281381d = maskContentMvvmView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f281381d.findViewById(R.id.tgc);
    }
}
