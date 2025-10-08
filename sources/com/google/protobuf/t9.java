package com.google.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public class t9 implements b {

    /* renamed from: a */
    public b f27170a;

    /* renamed from: b */
    public a f27171b;

    /* renamed from: c */
    public c f27172c;

    /* renamed from: d */
    public boolean f27173d;

    public t9(c cVar, b bVar, boolean z16) {
        Charset charset = w6.f27264a;
        cVar.getClass();
        this.f27172c = cVar;
        this.f27170a = bVar;
        this.f27173d = z16;
    }

    @Override // com.google.protobuf.b
    public void a() {
        h();
    }

    public c b() {
        this.f27173d = true;
        return e();
    }

    public t9 c() {
        c cVar = this.f27172c;
        this.f27172c = (c) (cVar != null ? cVar.getDefaultInstanceForType() : this.f27171b.getDefaultInstanceForType());
        a aVar = this.f27171b;
        if (aVar != null) {
            aVar.dispose();
            this.f27171b = null;
        }
        h();
        return this;
    }

    public a d() {
        if (this.f27171b == null) {
            a aVar = (a) this.f27172c.newBuilderForType(this);
            this.f27171b = aVar;
            aVar.mergeFrom((k8) this.f27172c);
            this.f27171b.markClean();
        }
        return this.f27171b;
    }

    public c e() {
        if (this.f27172c == null) {
            this.f27172c = (c) this.f27171b.buildPartial();
        }
        return this.f27172c;
    }

    public r8 f() {
        a aVar = this.f27171b;
        return aVar != null ? aVar : this.f27172c;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.t9 g(com.google.protobuf.c r3) {
        /*
            r2 = this;
            com.google.protobuf.a r0 = r2.f27171b
            if (r0 != 0) goto Lf
            com.google.protobuf.c r0 = r2.f27172c
            com.google.protobuf.k8 r1 = r0.getDefaultInstanceForType()
            if (r0 != r1) goto Lf
            r2.f27172c = r3
            goto L16
        Lf:
            com.google.protobuf.a r0 = r2.d()
            r0.mergeFrom(r3)
        L16:
            r2.h()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.t9.g(com.google.protobuf.c):com.google.protobuf.t9");
    }

    public final void h() {
        b bVar;
        if (this.f27171b != null) {
            this.f27172c = null;
        }
        if (!this.f27173d || (bVar = this.f27170a) == null) {
            return;
        }
        bVar.a();
        this.f27173d = false;
    }

    public t9 i(c cVar) {
        Charset charset = w6.f27264a;
        cVar.getClass();
        this.f27172c = cVar;
        a aVar = this.f27171b;
        if (aVar != null) {
            aVar.dispose();
            this.f27171b = null;
        }
        h();
        return this;
    }
}
