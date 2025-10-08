package ii1;

import android.content.Context;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f270233d;

    /* renamed from: e */
    public final /* synthetic */ z f270234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, z zVar) {
        super(0);
        this.f270233d = context;
        this.f270234e = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(this.f270233d, 0, false);
        wxLinearLayoutManager.S(!this.f270234e.f270249o);
        wxLinearLayoutManager.f7557u = 5;
        return wxLinearLayoutManager;
    }
}
