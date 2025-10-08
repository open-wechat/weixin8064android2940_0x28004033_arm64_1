package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLitePackageListUI;
import java.util.List;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ RoamLitePackageListUI f229246d;

    /* renamed from: e */
    public final /* synthetic */ List f229247e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f229248f;

    /* renamed from: g */
    public final /* synthetic */ int f229249g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(RoamLitePackageListUI roamLitePackageListUI, List list, di5.p pVar, int i16) {
        super(2);
        this.f229246d = roamLitePackageListUI;
        this.f229247e = list;
        this.f229248f = pVar;
        this.f229249g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f229249g | 1;
        int i17 = RoamLitePackageListUI.f87283g;
        List list = this.f229247e;
        di5.p pVar = this.f229248f;
        this.f229246d.L6(list, pVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
