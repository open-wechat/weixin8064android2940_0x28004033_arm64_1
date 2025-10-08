package as0;

import android.content.Intent;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f8848d;

    /* renamed from: e */
    public final /* synthetic */ String f8849e;

    /* renamed from: f */
    public final /* synthetic */ String f8850f;

    /* renamed from: g */
    public final /* synthetic */ Intent f8851g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f8849e = str;
        this.f8850f = str2;
        this.f8851g = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f8849e, this.f8850f, this.f8851g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0129  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: as0.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
