package f44;

import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.f0;
import rd5.t0;
import wq4.kh4;
import wq4.rh4;
import x34.j0;

/* loaded from: classes9.dex */
public final class n extends g44.j {

    /* renamed from: b, reason: collision with root package name */
    public final String f225895b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g44.f callback) {
        super(callback);
        o.g(callback, "callback");
        this.f225895b = "TaskBarSectionOtherViewMusicHelper";
    }

    @Override // g44.j
    public int a(MultiTaskInfo data) {
        o.g(data, "data");
        return R.drawable.cfz;
    }

    @Override // g44.j
    public String b(MultiTaskInfo multiTaskInfo) {
        String strR = is4.a.r(a3.f181960a, R.string.f46294rq);
        o.f(strR, "getString(...)");
        return strR;
    }

    @Override // g44.j
    public void d(int i16, g44.b viewHolder, c44.k viewModel) {
        String string;
        o.g(viewHolder, "viewHolder");
        o.g(viewModel, "viewModel");
        super.d(i16, viewHolder, viewModel);
        kh4 kh4Var = new kh4();
        Object objA = null;
        objA = null;
        try {
            kh4Var.parseFrom(((MultiTaskInfo) ((ArrayList) viewModel.f19559d).get(i16)).field_data);
            viewHolder.f236044d.setVisibility(0);
            viewHolder.f236045e.setImageDrawable(null);
            rh4 rh4Var = (rh4) kh4Var.getCustom(0);
            if (rh4Var != null && (string = rh4Var.getString(13)) != null) {
                rh4 rh4Var2 = (rh4) kh4Var.getCustom(0);
                String string2 = rh4Var2 != null ? rh4Var2.getString(2) : null;
                if ((string2 == null || string2.length() == 0) && w6.k(string)) {
                    objA = ((t0) t0.f344539d).a(new m(string, this, viewHolder, kh4Var));
                } else {
                    e(viewHolder, kh4Var);
                    objA = f0.f319900a;
                }
            }
            if (objA == null) {
                e(viewHolder, kh4Var);
            }
            viewHolder.f236046f.setText(((MultiTaskInfo) ((ArrayList) viewModel.f19559d).get(i16)).E0().getString(1));
        } catch (Throwable unused) {
            m2.e(this.f225895b, "MusicMultiTaskData parse failed", null);
        }
    }

    public final void e(g44.b bVar, kh4 kh4Var) {
        bVar.f236045e.setImageDrawable(null);
        rh4 rh4Var = (rh4) kh4Var.getCustom(0);
        String string = rh4Var != null ? rh4Var.getString(2) : null;
        if (string == null || string.length() == 0) {
            string = kh4Var.getString(13);
        }
        if (string != null) {
            m2.j(this.f225895b, "use url: ".concat(string), null);
            vu0.a.b().h(string, bVar.f236045e, j0.f419873a);
        }
    }
}
