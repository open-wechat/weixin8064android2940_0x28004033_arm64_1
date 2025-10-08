package s9;

import android.animation.TypeEvaluator;

/* loaded from: classes12.dex */
public class f implements TypeEvaluator {

    /* renamed from: b, reason: collision with root package name */
    public static final TypeEvaluator f354036b = new f();

    /* renamed from: a, reason: collision with root package name */
    public final i f354037a = new i((e) null);

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f16, Object obj, Object obj2) {
        i iVar = (i) obj;
        i iVar2 = (i) obj2;
        float f17 = 1.0f - f16;
        float f18 = (iVar.f354040a * f17) + (iVar2.f354040a * f16);
        float f19 = (iVar.f354041b * f17) + (iVar2.f354041b * f16);
        float f26 = (f17 * iVar.f354042c) + (f16 * iVar2.f354042c);
        i iVar3 = this.f354037a;
        iVar3.f354040a = f18;
        iVar3.f354041b = f19;
        iVar3.f354042c = f26;
        return iVar3;
    }
}
