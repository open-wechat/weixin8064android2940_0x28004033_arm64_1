package ke1;

import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandMultiOptionsPickerV2;

/* loaded from: classes12.dex */
public class i implements wy0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f288799a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandMultiOptionsPickerV2 f288800b;

    public i(AppBrandMultiOptionsPickerV2 appBrandMultiOptionsPickerV2, int i16) {
        this.f288800b = appBrandMultiOptionsPickerV2;
        this.f288799a = i16;
    }

    @Override // wy0.c
    public void a(int i16) {
        v vVar = this.f288800b.f86544g;
        if (vVar != null) {
            int[] iArr = {this.f288799a, i16};
            u uVar = vVar.f288824u;
            if (uVar != null) {
                uVar.a(iArr);
            }
        }
    }
}
