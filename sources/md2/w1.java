package md2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class w1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f304265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f304266b;

    public w1(Context context, di5.a aVar) {
        this.f304265a = context;
        this.f304266b = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[CgiFinderFeedBack] errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66521b == 0 && fVar.f66520a == 0) {
            Context context = this.f304265a;
            u7.i(context, context.getResources().getString(R.string.f47693ea5), R.raw.icons_filled_done);
            ah0.v.V(new v1(this.f304266b));
        }
        return oh5.f0.f319900a;
    }
}
