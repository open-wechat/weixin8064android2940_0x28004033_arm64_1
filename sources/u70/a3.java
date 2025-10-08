package u70;

import com.tencent.mm.storage.i8;
import nt0.g9;
import r53.i3;
import wq4.i95;
import wq4.l95;

/* loaded from: classes4.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f370424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f370425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370426f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f370427g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f370428h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f370429i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f370430m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l95 f370431n;

    public a3(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.h0 h0Var, String str, long j16, String str2, String str3, String str4, l95 l95Var) {
        this.f370424d = c0Var;
        this.f370425e = h0Var;
        this.f370426f = str;
        this.f370427g = j16;
        this.f370428h = str2;
        this.f370429i = str3;
        this.f370430m = str4;
        this.f370431n = l95Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.c0 c0Var = this.f370424d;
        boolean z16 = c0Var.f292771d;
        String str = this.f370426f;
        kotlin.jvm.internal.h0 h0Var = this.f370425e;
        if (!z16) {
            ((i8) h0Var.f292782d).p1(2);
            ((i8) h0Var.f292782d).G1(str);
            ((i8) h0Var.f292782d).C1(4);
            ((i8) h0Var.f292782d).i1(8388608);
            ((i8) h0Var.f292782d).setType(10002);
        }
        i8 i8Var = (i8) h0Var.f292782d;
        l95 l95Var = this.f370431n;
        long j16 = l95Var.getLong(2);
        i95 i95Var = (i95) l95Var.getCustom(0);
        String string = i95Var != null ? i95Var.getString(0) : null;
        i95 i95Var2 = (i95) l95Var.getCustom(1);
        String string2 = i95Var2 != null ? i95Var2.getString(1) : null;
        StringBuilder sb6 = new StringBuilder("\n            <sysmsg type=\"sysmsgtemplate\">\n              <sysmsgtemplate>\n                <content_template type=\"tmpl_type_recommend_remark_sys_tip\">\n                  <plain><![CDATA[]]></plain>\n                  <template><![CDATA[");
        sb6.append(this.f370428h);
        sb6.append(" $remark_msg_native_url$]]></template>\n                  <link_list>\n\t\t\t\t\t<link name=\"remark_msg_native_open_image_url\" type=\"link_recommend_remark_open_image\">\n                      <title>");
        sb6.append(this.f370430m);
        sb6.append("</title>\n                      <remarksend_newxml_info>\n                        <talker>");
        sb6.append(str);
        sb6.append("</talker>\n\t\t\t\t\t\t<img_msg_id>");
        sb6.append(j16);
        sb6.append("</img_msg_id>\n                      </remarksend_newxml_info>\n                    </link>\n                    <link name=\"remark_msg_native_url\" type=\"link_recommend_remark_url\">\n                      <title>");
        sb6.append(this.f370429i);
        sb6.append("</title>\n                      <remarksend_newxml_info>\n                        <msgid>");
        long j17 = this.f370427g;
        sb6.append(j17);
        sb6.append("</msgid>\n                        <talker>");
        sb6.append(str);
        sb6.append("</talker>\n                        <remark>");
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append("</remark>\n\t\t\t\t\t\t<phone>");
        if (string2 == null) {
            string2 = "";
        }
        sb6.append(string2);
        sb6.append("</phone>\n\t\t\t\t\t\t<img_msg_id>");
        sb6.append(j16);
        sb6.append("</img_msg_id>\n                      </remarksend_newxml_info>\n                    </link>\n                  </link_list>\n                </content_template>\n              </sysmsgtemplate>\n            </sysmsg>\n        ");
        i8Var.g1(wk5.b0.b(sb6.toString()));
        ((i8) h0Var.f292782d).h1(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().i3(str, j17) + 2);
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkSysTipHelper", "updateSysTip masMsgId:" + j17 + ", talker:" + str + ", svrId: null", null);
            g9.C((i8) h0Var.f292782d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkSysTipHelper", "insertSysTip masMsgId:" + j17 + ", talker:" + str + ", svrId: null", null);
        g9.x((i8) h0Var.f292782d);
    }
}
