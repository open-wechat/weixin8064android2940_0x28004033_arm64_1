package qz2;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.t6;

/* loaded from: classes.dex */
public final class a implements t6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f341188d;

    public a(c cVar) {
        this.f341188d = cVar;
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
    }

    @Override // tw4.t6
    public void f(String str) {
        c cVar = this.f341188d;
        m2.j(cVar.D3(), "unselected label: " + str, null);
        k kVarC3 = cVar.C3();
        if (str == null) {
            kVarC3.getClass();
            return;
        }
        kVarC3.f341204d.remove(str);
        Integer num = (Integer) kVarC3.f341207g.get(str);
        if (num != null) {
            kVarC3.f341205e.remove(num);
        } else {
            m2.e(d05.o.TAG, "labelId of " + str + " is null", null);
        }
        kVarC3.C3();
    }

    @Override // tw4.t6
    public void g(String str) {
    }

    @Override // tw4.t6
    public void h(String str) {
        c cVar = this.f341188d;
        m2.j(cVar.D3(), "selected label: " + str, null);
        k kVarC3 = cVar.C3();
        if (str == null) {
            kVarC3.getClass();
            return;
        }
        kVarC3.f341204d.add(str);
        Integer num = (Integer) kVarC3.f341207g.get(str);
        if (num != null) {
            kVarC3.f341205e.add(num);
        } else {
            m2.e(d05.o.TAG, "labelId of " + str + " is null", null);
        }
        kVarC3.C3();
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
