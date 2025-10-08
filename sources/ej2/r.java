package ej2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class r implements s64.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f221781a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f221782b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f221783c;

    public r(b0 b0Var, String str, String str2) {
        this.f221781a = b0Var;
        this.f221782b = str;
        this.f221783c = str2;
    }

    @Override // s64.x
    public void a(int i16, dm.g gVar) {
        m2.j(this.f221781a.f221749g, "cancel " + this.f221782b + " preload task on Stop " + this.f221783c + ' ' + i16, null);
    }
}
