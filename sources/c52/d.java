package c52;

import com.tencent.pigeon.finder.FinderDislikeFlutterAPI;
import com.tencent.pigeon.finder.FinderDislikeReasonFetchResult;
import oh5.f0;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f19627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(0);
        this.f19627d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderDislikeReasonFetchResult finderDislikeReasonFetchResult = new FinderDislikeReasonFetchResult(false, true, null, 4, null);
        g gVar = this.f19627d;
        gVar.f19635i = finderDislikeReasonFetchResult;
        FinderDislikeFlutterAPI finderDislikeFlutterAPI = gVar.f19634h;
        if (finderDislikeFlutterAPI != null) {
            finderDislikeFlutterAPI.updateDislikeReasonFetchResult(finderDislikeReasonFetchResult, f.f19629d);
        }
        return f0.f319900a;
    }
}
