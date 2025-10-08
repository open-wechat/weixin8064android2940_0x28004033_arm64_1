package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f308314d;

    /* renamed from: e */
    public int f308315e;

    /* renamed from: f */
    public final /* synthetic */ FinderFlutterPOIActivity f308316f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderFlutterPOIActivity finderFlutterPOIActivity, Continuation continuation) {
        super(2, continuation);
        this.f308316f = finderFlutterPOIActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f308316f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0068  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n22.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
