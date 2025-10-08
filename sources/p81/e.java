package p81;

import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class e implements l81.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gf.a f325753a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ze.f f325754b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f325755c;

    public e(h hVar, gf.a aVar, ze.f fVar, String str) {
        this.f325753a = aVar;
        this.f325754b = fVar;
        this.f325755c = str;
    }

    @Override // l81.e
    public void a(String str) {
        gf.a aVar = this.f325753a;
        if (aVar != null) {
            String str2 = this.f325755c;
            if (str != null) {
                aVar.b(str2, w6.i(str, false));
                return;
            }
            this.f325754b.h(f51.g.f225974m);
            aVar.a(str2);
        }
    }
}
