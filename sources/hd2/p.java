package hd2;

import android.widget.ImageView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f260666e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f260667f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(h hVar, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f260666e = hVar;
        this.f260667f = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f260666e, this.f260667f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hd2.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
