package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class gb {

    /* renamed from: a, reason: collision with root package name */
    public gc f30998a;

    /* renamed from: b, reason: collision with root package name */
    public gc[] f30999b;

    /* renamed from: c, reason: collision with root package name */
    public float f31000c;

    public gb(gc gcVar, gc[] gcVarArr, float f16) {
        this.f30998a = gcVar;
        this.f30999b = gcVarArr;
        this.f31000c = f16;
    }

    private gc b() {
        return this.f30998a;
    }

    private gc[] c() {
        return this.f30999b;
    }

    private float d() {
        return this.f31000c;
    }

    public final void a(gc gcVar, gc[] gcVarArr, float f16) {
        this.f30998a = gcVar;
        this.f30999b = gcVarArr;
        this.f31000c = f16;
    }

    public final boolean a(gb gbVar) {
        gc[] gcVarArr;
        gc gcVar;
        if (gbVar == null || Float.compare(gbVar.f31000c, this.f31000c) > 0) {
            return true;
        }
        gc gcVar2 = this.f30998a;
        if (gcVar2 != null && (gcVar = gbVar.f30998a) != null && li.a(gcVar2, gcVar) > 50.0d) {
            return true;
        }
        gc[] gcVarArr2 = this.f30999b;
        if (gcVarArr2 != null && (gcVarArr = gbVar.f30999b) != null && gcVarArr2.length == gcVarArr.length) {
            int i16 = 0;
            while (true) {
                gc[] gcVarArr3 = this.f30999b;
                if (i16 >= gcVarArr3.length) {
                    break;
                }
                if (li.a(gcVarArr3[i16], gbVar.f30999b[i16]) > 50.0d) {
                    return true;
                }
                i16++;
            }
        }
        return false;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final gb clone() {
        return new gb(this.f30998a, this.f30999b, this.f31000c);
    }
}
