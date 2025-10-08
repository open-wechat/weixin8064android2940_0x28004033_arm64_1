package vk4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.cd;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ay6;
import wq4.s30;

/* loaded from: classes6.dex */
public final class n0 implements qo3.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cd f384074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f384075b;

    public n0(cd cdVar, String str) {
        this.f384074a = cdVar;
        this.f384075b = str;
    }

    @Override // qo3.p
    public s30 a() {
        String strJ = a3.j(R.string.o3y);
        s30 s30Var = new s30();
        cd cdVar = this.f384074a;
        String str = cdVar.f174004d;
        if (str == null) {
            str = "";
        }
        s30Var.f409556d = str;
        s30Var.f409557e = "1";
        s30Var.f409559g = strJ;
        ay6 ay6Var = new ay6();
        ay6Var.f395171d = this.f384075b;
        ay6Var.f395172e = cdVar.f174007g;
        try {
            s30Var.f409558f = com.tencent.mm.protobuf.g.b(ay6Var.toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewRestorePageHelper", "set customInfo exception:%s", e16.getMessage());
        }
        return s30Var;
    }
}
