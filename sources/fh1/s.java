package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLitePackageListUI;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ RoamLitePackageListUI f229296d;

    /* renamed from: e */
    public final /* synthetic */ String f229297e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f229298f;

    /* renamed from: g */
    public final /* synthetic */ int f229299g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(RoamLitePackageListUI roamLitePackageListUI, String str, di5.a aVar, int i16) {
        super(2);
        this.f229296d = roamLitePackageListUI;
        this.f229297e = str;
        this.f229298f = aVar;
        this.f229299g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f229299g | 1;
        String str = this.f229297e;
        di5.a aVar = this.f229298f;
        this.f229296d.K6(str, aVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
