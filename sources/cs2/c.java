package cs2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import h21.b5;
import kotlin.jvm.internal.o;
import yr2.j;
import yr2.p;

/* loaded from: classes7.dex */
public final class c implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f205720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f205721b;

    public c(j jVar, l lVar) {
        this.f205720a = jVar;
        this.f205721b = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("transformMsgItem, forcePushId:");
        j jVar = this.f205720a;
        sb6.append(jVar.field_ForcePushId);
        sb6.append(" username:");
        sb6.append(jVar.field_UserName);
        sb6.append(" nickname:");
        sb6.append(jVar.field_Description);
        sb6.append(" avatarUrl:");
        sb6.append(b5Var.field_brandIconURL);
        m2.j("ForceNotifyUtil", sb6.toString(), null);
        String str = jVar.field_ForcePushId;
        String str2 = jVar.field_UserName;
        String str3 = jVar.field_Description;
        long j16 = jVar.field_CreateTime;
        String string = a3.f181960a.getString(R.string.fev);
        String str4 = b5Var.field_brandIconURL;
        o.d(str);
        o.d(str2);
        o.d(str3);
        o.d(string);
        this.f205721b.invoke(new p(str, str2, str3, string, j16, str4));
    }
}
