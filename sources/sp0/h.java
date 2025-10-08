package sp0;

import com.tencent.mm.api.IEmojiInfo;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f357835d;

    /* renamed from: e, reason: collision with root package name */
    public int f357836e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f357837f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f357838g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f357839h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r rVar, IEmojiInfo iEmojiInfo, Continuation continuation) {
        super(2, continuation);
        this.f357838g = rVar;
        this.f357839h = iEmojiInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f357838g, this.f357839h, continuation);
        hVar.f357837f = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sp0.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
