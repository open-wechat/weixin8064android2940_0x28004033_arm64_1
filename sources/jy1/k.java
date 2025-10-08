package jy1;

import android.view.ViewGroup;

/* loaded from: classes14.dex */
public class k implements ie0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f284643a;

    public k(m mVar) {
        this.f284643a = mVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        f fVar;
        px1.f fVar2;
        px1.k kVar;
        px1.k kVar2;
        boolean zEquals = "onScrollStateChanged".equals(str2);
        m mVar = this.f284643a;
        if (zEquals && "(Landroid/widget/AbsListView;I)V".equals(str3)) {
            mVar.getClass();
            if (Boolean.valueOf(str.contains("com/tencent/mm/plugin/sns/ui/SnsUIAction$") || str.contains("com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI$")).booleanValue()) {
                if (objArr.length < 2 || (kVar2 = mVar.f284645a) == null) {
                    return;
                }
                kVar2.a((ViewGroup) objArr[0], ((Integer) objArr[1]).intValue());
                return;
            }
        }
        if ("onScroll".equals(str2) && "(Landroid/widget/AbsListView;III)V".equals(str3)) {
            mVar.getClass();
            if (Boolean.valueOf(str.contains("com/tencent/mm/plugin/sns/ui/SnsUIAction$") || str.contains("com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI$")).booleanValue()) {
                if (objArr.length < 4 || (kVar = mVar.f284645a) == null) {
                    return;
                }
                kVar.b((ViewGroup) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), 0, 0);
                return;
            }
        }
        if ("resetStoryHeader".equals(str2) && "()V".equals(str3) && (fVar = mVar.f284647c) != null) {
            q qVar = ((p) fVar).f284675a;
            j jVarB = qVar.b(qVar.f284677d);
            if (jVarB == null || (fVar2 = jVarB.f284639d) == null) {
                return;
            }
            fVar2.o(false);
        }
    }
}
