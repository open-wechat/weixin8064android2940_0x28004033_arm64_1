package xo2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.Map;
import ph5.c1;
import wq4.al2;

/* loaded from: classes.dex */
public final class c implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f425718a;

    public c(f fVar) {
        this.f425718a = fVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        Activity context = this.f425718a.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[3];
        String str2 = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", string);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(2)) != null) {
            str2 = string2;
        }
        lVarArr[1] = new oh5.l("finder_tab_context_id", str2);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        return c1.j(lVarArr);
    }
}
