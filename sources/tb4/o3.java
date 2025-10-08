package tb4;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class o3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f363241d;

    /* renamed from: e */
    public Object f363242e;

    /* renamed from: f */
    public int f363243f;

    /* renamed from: g */
    public final /* synthetic */ p3 f363244g;

    /* renamed from: h */
    public final /* synthetic */ int f363245h;

    /* renamed from: i */
    public final /* synthetic */ boolean f363246i;

    /* renamed from: m */
    public final /* synthetic */ GalleryItem$MediaItem f363247m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var, int i16, boolean z16, GalleryItem$MediaItem galleryItem$MediaItem, Continuation continuation) {
        super(2, continuation);
        this.f363244g = p3Var;
        this.f363245h = i16;
        this.f363246i = z16;
        this.f363247m = galleryItem$MediaItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o3(this.f363244g, this.f363245h, this.f363246i, this.f363247m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ac  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tb4.o3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
