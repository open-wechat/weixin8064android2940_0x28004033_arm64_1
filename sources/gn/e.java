package gn;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nt0.g9;
import nt0.kc;
import oh5.f0;
import wk5.b0;

/* loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f254633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254634e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i8 i8Var, String str) {
        super(0);
        this.f254633d = i8Var;
        this.f254634e = str;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        i8 i8Var = this.f254633d;
        i8Var.p1(2);
        String str = this.f254634e;
        i8Var.G1(str);
        i8Var.C1(4);
        i8Var.i1(8388608);
        i8Var.setType(10002);
        String string = a3.f181960a.getResources().getString(R.string.ncz);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        i8Var.g1(b0.b("\n            <sysmsg type=\"sysmsgtemplate\">\n              <sysmsgtemplate>\n                <content_template type=\"tmpl_type_auto_translation_sys_tip\">\n                  <plain><![CDATA[]]></plain>\n                  <template><![CDATA[" + string + "]]></template>\n                </content_template>\n              </sysmsgtemplate>\n            </sysmsg>\n        "));
        i8Var.h1(kc.c());
        m2.j("MicroMsg.AutoTranslationSysTipHelper", "insertEnabledSysTip() insertSysTip talker:" + str, null);
        g9.x(i8Var);
        return f0.f319900a;
    }
}
