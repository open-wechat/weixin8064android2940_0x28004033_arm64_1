package du1;

/* loaded from: classes7.dex */
public class x implements kq.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f216159a;

    public x(y yVar) {
        this.f216159a = yVar;
    }

    @Override // kq.i
    public void onResult(int i16, String str) {
        y yVar = this.f216159a;
        if (i16 != 0) {
            yVar.f216161e.onSceneEnd(4, -2, "", yVar);
            return;
        }
        yVar.f216164h = true;
        yVar.f216163g = true;
        if (yVar.doScene(yVar.dispatcher(), yVar.f216161e) < 0) {
            yVar.f216161e.onSceneEnd(3, -1, "", yVar);
        }
    }
}
