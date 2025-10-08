package j44;

import c44.k;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import g44.b;
import g44.f;
import g44.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.eg4;
import wq4.gx6;
import x34.j0;

/* loaded from: classes9.dex */
public final class a extends j {

    /* renamed from: b */
    public MultiTaskInfo f276800b;

    /* renamed from: c */
    public final String f276801c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f callback) {
        super(callback);
        o.g(callback, "callback");
        this.f276801c = "TaskBarSectionOtherViewWebViewHelper";
    }

    @Override // g44.j
    public int a(MultiTaskInfo data) {
        o.g(data, "data");
        return R.drawable.cg2;
    }

    @Override // g44.j
    public String b(MultiTaskInfo multiTaskInfo) {
        String strR = is4.a.r(a3.f181960a, R.string.ru);
        o.f(strR, "getString(...)");
        return strR;
    }

    @Override // g44.j
    public void c(b viewHolder) {
        eg4 eg4VarE0;
        o.g(viewHolder, "viewHolder");
        if (this.f276800b == null) {
            return;
        }
        gx6 gx6Var = new gx6();
        String string = null;
        try {
            MultiTaskInfo multiTaskInfo = this.f276800b;
            gx6Var.parseFrom(multiTaskInfo != null ? multiTaskInfo.field_data : null);
        } catch (Throwable unused) {
            m2.e(this.f276801c, "WebMultiTaskData parse failed", null);
        }
        String string2 = gx6Var.getString(28);
        if (string2 == null) {
            MultiTaskInfo multiTaskInfo2 = this.f276800b;
            if (multiTaskInfo2 != null && (eg4VarE0 = multiTaskInfo2.E0()) != null) {
                string = eg4VarE0.getString(5);
            }
        } else {
            string = string2;
        }
        if (string != null) {
            vu0.a.b().h(string, viewHolder.f236045e, j0.f419873a);
        }
    }

    @Override // g44.j
    public void d(int i16, b viewHolder, k viewModel) {
        o.g(viewHolder, "viewHolder");
        o.g(viewModel, "viewModel");
        List list = viewModel.f19559d;
        this.f276800b = (MultiTaskInfo) ((ArrayList) list).get(i16);
        viewHolder.f236046f.setText(((MultiTaskInfo) ((ArrayList) list).get(i16)).E0().getString(1));
        super.d(i16, viewHolder, viewModel);
    }
}
