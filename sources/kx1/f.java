package kx1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class f implements ie0.b {

    /* renamed from: a */
    public final /* synthetic */ h f294461a;

    public f(h hVar) {
        this.f294461a = hVar;
    }

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        if (obj == null || objArr == null || objArr.length <= 0 || !(obj instanceof Context) || (obj instanceof Activity)) {
            return;
        }
        boolean zEquals = "startActivity".equals(str4);
        h hVar = this.f294461a;
        if (zEquals) {
            if (objArr[0] instanceof Intent) {
                m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, startActivity: %s, %s, %s, %d, %s", str, str2, obj.getClass().getName(), Integer.valueOf(obj.hashCode()), "from: mContextListener");
                i iVar = hVar.f294463a;
                if (iVar != null) {
                    ((b) iVar).a(null, (Intent) objArr[0]);
                }
                h.a(hVar, null, (Intent) objArr[0]);
                return;
            }
            return;
        }
        if ("startActivities".equals(str4)) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Intent[]) {
                Intent[] intentArr = (Intent[]) obj2;
                if (intentArr.length > 0) {
                    m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, startActivities: %s, %s, %s, %d, %s", str, str2, obj.getClass().getName(), Integer.valueOf(obj.hashCode()), "from: mContextListener");
                    i iVar2 = hVar.f294463a;
                    if (iVar2 != null) {
                        ((b) iVar2).a(null, intentArr[0]);
                    }
                    h.a(hVar, null, intentArr[0]);
                }
            }
        }
    }
}
