package vi2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(PostMainUIC postMainUIC) {
        super(1);
        this.f382182d = postMainUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        if (((Boolean) obj).booleanValue()) {
            PostMainUIC postMainUIC = this.f382182d;
            postMainUIC.I3("", false, new z2(postMainUIC));
        }
        return oh5.f0.f319900a;
    }
}
