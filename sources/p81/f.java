package p81;

import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class f implements l81.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gf.b f325756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f325757b;

    public f(h hVar, gf.b bVar, String str) {
        this.f325756a = bVar;
        this.f325757b = str;
    }

    @Override // l81.e
    public void a(String str) {
        gf.b bVar = this.f325756a;
        if (bVar != null) {
            bVar.b(this.f325757b, w6.i(str, false));
        }
    }
}
