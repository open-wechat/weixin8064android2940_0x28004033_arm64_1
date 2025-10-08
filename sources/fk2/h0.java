package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderPageEnterStatStruct;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import pp2.k9;
import wq4.al2;

/* loaded from: classes9.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f230346a = new h0();

    public final void a(Context context, String toPage) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toPage, "toPage");
        FinderPageEnterStatStruct finderPageEnterStatStruct = new FinderPageEnterStatStruct();
        finderPageEnterStatStruct.f54624h = 1L;
        finderPageEnterStatStruct.f54620d = finderPageEnterStatStruct.b("ToPage", toPage, true);
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        k9 k9Var = (k9) zVar.a((AppCompatActivity) context).d(k9.class);
        al2 al2VarJ3 = k9Var != null ? ((jz) k9Var).J3() : null;
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        finderPageEnterStatStruct.f54623g = finderPageEnterStatStruct.b("ContextId", string, true);
        finderPageEnterStatStruct.f54622f = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0;
        finderPageEnterStatStruct.f54621e = finderPageEnterStatStruct.b("FromUI", context.getClass().getSimpleName(), true);
        finderPageEnterStatStruct.k();
        String strN = finderPageEnterStatStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("FinderEnterImportantPageStat", "report29492 info:".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
    }
}
