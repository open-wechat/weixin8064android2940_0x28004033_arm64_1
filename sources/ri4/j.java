package ri4;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.WxImageView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f346406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f346406d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f346406d;
        WxImageView wxImageView = (WxImageView) kVar.findViewById(R.id.sl0);
        wxImageView.setOnImageLoadEventListener(new i(kVar));
        return wxImageView;
    }
}
