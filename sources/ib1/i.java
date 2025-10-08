package ib1;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class i implements kb1.r {

    /* renamed from: a */
    public final /* synthetic */ k f269116a;

    public i(g gVar, k kVar) {
        this.f269116a = kVar;
    }

    @Override // kb1.r
    public void a() {
        k kVar = this.f269116a;
        if (kVar != null) {
            kVar.a(j.f269121g);
        }
    }

    @Override // kb1.r
    public void c(int i16, String str) {
        k kVar = this.f269116a;
        if (kVar != null) {
            if (TextUtils.isEmpty(str)) {
                kVar.a(new j(-1, "fail:auth denied", new f51.d(i16, null)));
                return;
            }
            kVar.a(new j(-1, "fail " + str, new f51.d(i16, null)));
        }
    }

    @Override // kb1.r
    public void onCancel() {
        k kVar = this.f269116a;
        if (kVar != null) {
            kVar.a(j.f269118d);
        }
    }
}
