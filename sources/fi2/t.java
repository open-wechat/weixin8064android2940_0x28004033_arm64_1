package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherActiveMsgLayout;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f229584d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f229585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherActiveMsgLayout f229586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(PlayTogetherActiveMsgLayout playTogetherActiveMsgLayout, Continuation continuation) {
        super(2, continuation);
        this.f229586f = playTogetherActiveMsgLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f229586f, continuation);
        tVar.f229585e = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:25:0x00d4, B:19:0x00c1], limit reached: 43 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0034 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fi2.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
