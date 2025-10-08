package c44;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import tw4.t4;
import tw4.u7;
import x34.e0;
import x34.m0;

/* loaded from: classes9.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f19543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19544f;

    public f(boolean z16, h hVar, int i16) {
        this.f19542d = z16;
        this.f19543e = hVar;
        this.f19544f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (!this.f19542d) {
            i16 = 1;
        }
        int i17 = this.f19544f;
        h hVar = this.f19543e;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            hVar.d(i17);
            return;
        }
        e0 e0Var = (e0) n0.c(e0.class);
        String field_id = ((MultiTaskInfo) ((ArrayList) hVar.getViewModel().f19559d).get(i17)).field_id;
        o.f(field_id, "field_id");
        int i18 = ((MultiTaskInfo) ((ArrayList) hVar.getViewModel().f19559d).get(i17)).field_type;
        e0Var.getClass();
        MultiTaskInfo multiTaskInfoDa = e0Var.da(field_id);
        if (multiTaskInfoDa != null) {
            w6.c(m0.f419880b + field_id, u0.f141695a.b(field_id));
            d93.b bVarFa = ((i1) n0.c(i1.class)).Fa();
            if (bVarFa != null) {
                if (bVarFa.M3(field_id, i18) == null) {
                    MvvmStorage.I3(bVarFa, multiTaskInfoDa, false, false, false, 14, null);
                    f93.d.f227531a.d(multiTaskInfoDa, 3L, 2L, "", "");
                } else {
                    MvvmStorage.K3(bVarFa, multiTaskInfoDa, false, false, 6, null);
                    f93.d.f227531a.d(multiTaskInfoDa, 3L, 1L, "", "");
                }
            }
        }
        u7.h(hVar.getContext(), is4.a.r(hVar.getContext(), R.string.f46281rc));
    }
}
