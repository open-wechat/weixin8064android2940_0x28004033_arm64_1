package gn;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.g9;
import oh5.f0;
import r53.i3;
import rg0.j1;
import wk5.b0;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f254635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254636e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f254637f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i8 i8Var, String str, long j16) {
        super(0);
        this.f254635d = i8Var;
        this.f254636e = str;
        this.f254637f = j16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        i8 i8Var = this.f254635d;
        i8Var.p1(2);
        String talker = this.f254636e;
        i8Var.G1(talker);
        i8Var.C1(4);
        i8Var.i1(8388608);
        i8Var.setType(10002);
        kotlin.jvm.internal.o.f(talker, "$talker");
        String string = a3.f181960a.getResources().getString(R.string.nvv);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = a3.f181960a.getResources().getString(R.string.ncy);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        i8Var.g1(b0.b("\n            <sysmsg type=\"sysmsgtemplate\">\n              <sysmsgtemplate>\n                <content_template type=\"tmpl_type_auto_translation_sys_tip\">\n                  <plain><![CDATA[]]></plain>\n                  <template><![CDATA[" + string2 + " $go_to_enable_native_url$]]></template>\n                  <link_list>\n\t\t\t\t\t<link name=\"go_to_enable_native_url\" type=\"link_auto_translation_url\">\n                      <title>" + string + "</title>\n                      <talker>" + talker + "</talker>\n                    </link>\n                  </link_list>\n                </content_template>\n              </sysmsgtemplate>\n            </sysmsg>\n        "));
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        long j16 = this.f254637f;
        i8Var.h1(k8VarKa.i3(talker, j16) + 1);
        m2.j("MicroMsg.AutoTranslationSysTipHelper", "insertSysTipAfter() insertSysTip msgId:" + j16 + ", talker:" + talker + ", svrId: null", null);
        g9.x(i8Var);
        return f0.f319900a;
    }
}
