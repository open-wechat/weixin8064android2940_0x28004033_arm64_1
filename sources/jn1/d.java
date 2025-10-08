package jn1;

import com.tencent.mm.plugin.cast.ui.CastUIC;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CastUIC f281391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CastUIC castUIC) {
        super(0);
        this.f281391d = castUIC;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList<String> stringArrayListExtra = this.f281391d.getIntent().getStringArrayListExtra("params_image_path");
        return stringArrayListExtra == null ? new ArrayList() : stringArrayListExtra;
    }
}
