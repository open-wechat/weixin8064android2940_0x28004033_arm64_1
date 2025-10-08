package qk5;

/* loaded from: classes12.dex */
public final class e extends ph5.c {

    /* renamed from: f */
    public int f337789f = -1;

    /* renamed from: g */
    public final /* synthetic */ f f337790g;

    public e(f fVar) {
        this.f337790g = fVar;
    }

    @Override // ph5.c
    public void b() {
        int i16;
        Object[] objArr;
        do {
            i16 = this.f337789f + 1;
            this.f337789f = i16;
            objArr = this.f337790g.f337792d;
            if (i16 >= objArr.length) {
                break;
            }
        } while (objArr[i16] == null);
        if (i16 >= objArr.length) {
            this.f327393d = 2;
            return;
        }
        Object obj = objArr[i16];
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.f327394e = obj;
        this.f327393d = 1;
    }
}
