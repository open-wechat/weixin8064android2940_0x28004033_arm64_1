package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f177626a;

    /* renamed from: b, reason: collision with root package name */
    public final f f177627b;

    /* renamed from: c, reason: collision with root package name */
    public final d f177628c;

    public g(String uri, f resType, d debugType) {
        kotlin.jvm.internal.o.g(uri, "uri");
        kotlin.jvm.internal.o.g(resType, "resType");
        kotlin.jvm.internal.o.g(debugType, "debugType");
        this.f177626a = uri;
        this.f177627b = resType;
        this.f177628c = debugType;
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("[script]\n                ");
        f fVar = f.f177602d;
        f fVar2 = this.f177627b;
        if (fVar2 != fVar) {
            str = "resType: " + fVar2;
        } else {
            str = "debugType: " + this.f177628c;
        }
        sb6.append(str);
        sb6.append("\n                ");
        sb6.append(this.f177626a);
        sb6.append("\n                ");
        return wk5.b0.b(sb6.toString());
    }

    public /* synthetic */ g(String str, f fVar, d dVar, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? f.f177602d : fVar, (i16 & 4) != 0 ? d.f177583d : dVar);
    }
}
