package dh;

import java.util.Objects;

/* loaded from: classes11.dex */
public final class c0 extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f211319a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211320b;

    /* renamed from: c, reason: collision with root package name */
    public final String f211321c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String methodName, String str, String str2) {
        super(methodName, str);
        kotlin.jvm.internal.o.g(methodName, "methodName");
        this.f211319a = methodName;
        this.f211320b = str;
        this.f211321c = str2;
    }

    @Override // dh.d0
    public String a() {
        return this.f211320b;
    }

    @Override // dh.d0
    public String b() {
        return this.f211319a;
    }

    @Override // dh.d0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.batterycanary.utils.CallStackSampler.StackAnalyzer.StackElement.NativeElement");
            }
            if (kotlin.jvm.internal.o.b(this.f211321c, ((c0) obj).f211321c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f211319a, this.f211320b, this.f211321c);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "pc "
            r0.<init>(r1)
            java.lang.String r1 = r4.f211319a
            r0.append(r1)
            r1 = 32
            r0.append(r1)
            java.lang.String r1 = r4.f211320b
            r0.append(r1)
            java.lang.String r1 = r4.f211321c
            if (r1 == 0) goto L3a
            int r2 = r1.length()
            r3 = 1
            if (r2 <= 0) goto L23
            r2 = r3
            goto L24
        L23:
            r2 = 0
        L24:
            if (r2 != r3) goto L3a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " ("
            r2.<init>(r3)
            r2.append(r1)
            r1 = 41
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            goto L3c
        L3a:
            java.lang.String r1 = ""
        L3c:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.c0.toString():java.lang.String");
    }
}
