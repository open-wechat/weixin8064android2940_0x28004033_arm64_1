package xx2;

import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f428219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, String str) {
        super(0);
        this.f428219d = jVar;
        this.f428220e = str;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f428219d;
        String str = this.f428220e;
        if (j.M3(jVar, str) == null) {
            b bVar = new b();
            bVar.field_UserName = str;
            bVar.field_HashUserName = jVar.L3(str, jVar.O3());
            bVar.field_CommHashUserName = jVar.L3(str, jVar.N3());
            bVar.field_HardCodeHashUserName = jVar.L3(str, jVar.P3());
            MvvmStorage.J3(this.f428219d, bVar, false, false, 6, null);
        }
        return f0.f319900a;
    }
}
