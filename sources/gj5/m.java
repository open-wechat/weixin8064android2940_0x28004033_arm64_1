package gj5;

import java.util.List;
import ti5.c2;

/* loaded from: classes14.dex */
public final class m extends kk5.b {

    /* renamed from: c */
    public final jk5.x f247654c;

    /* renamed from: d */
    public final /* synthetic */ r f247655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar) {
        super(rVar.f247676q.f229900a.f229866a);
        this.f247655d = rVar;
        this.f247654c = ((jk5.u) rVar.f247676q.f229900a.f229866a).b(new l(rVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02c5  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Collection] */
    @Override // kk5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection c() {
        /*
            Method dump skipped, instructions count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.m.c():java.util.Collection");
    }

    @Override // kk5.l
    public c2 e() {
        return this.f247655d.f247676q.f229900a.f229878m;
    }

    @Override // kk5.c2
    public List getParameters() {
        return (List) ((jk5.o) this.f247654c).invoke();
    }

    @Override // kk5.b, kk5.c2
    public ti5.j i() {
        return this.f247655d;
    }

    @Override // kk5.c2
    public boolean j() {
        return true;
    }

    @Override // kk5.b
    /* renamed from: l */
    public ti5.g i() {
        return this.f247655d;
    }

    public String toString() {
        String strH = this.f247655d.getName().h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        return strH;
    }
}
