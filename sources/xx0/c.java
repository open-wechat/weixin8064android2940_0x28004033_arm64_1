package xx0;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.sdk.platformtools.m2;
import mx0.g0;
import mx0.i0;
import mx0.u;
import ox0.c1;

/* loaded from: classes7.dex */
public abstract class c implements s {

    /* renamed from: d */
    public Activity f428174d;

    /* renamed from: e */
    public ox0.m f428175e;

    /* renamed from: f */
    public int f428176f = -1;

    /* renamed from: g */
    public i0 f428177g;

    public c(Activity activity) {
        this.f428174d = activity;
    }

    @Override // xx0.s
    public void a() {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest;
        if (g0.a(this.f428176f)) {
            i0 i0Var = this.f428177g;
            Object obj = i0Var != null ? i0Var.f307452d : null;
            nx0.g0 g0Var = obj instanceof nx0.g0 ? (nx0.g0) obj : null;
            ox0.m mVar = this.f428175e;
            int i16 = -1;
            if (mVar != null && (openIMKefuStartConversationRequest = ((c1) mVar).f322838c) != null) {
                i16 = openIMKefuStartConversationRequest.f68087f;
            }
            sx0.f.c(g0Var, 22, i16, 0L, 8, null);
        }
    }

    @Override // xx0.s
    public void c(int i16, int i17, i0 confirmData) {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest;
        kotlin.jvm.internal.o.g(confirmData, "confirmData");
        this.f428176f = i16;
        this.f428177g = confirmData;
        if (g0.a(i16)) {
            u uVar = confirmData.f307452d;
            nx0.g0 g0Var = uVar instanceof nx0.g0 ? (nx0.g0) uVar : null;
            ox0.m mVar = this.f428175e;
            int i18 = -1;
            if (mVar != null && (openIMKefuStartConversationRequest = ((c1) mVar).f322838c) != null) {
                i18 = openIMKefuStartConversationRequest.f68087f;
            }
            sx0.f.c(g0Var, 21, i18, 0L, 8, null);
        }
    }

    @Override // xx0.s
    public void d() {
        g(4, "start conversation failed");
    }

    @Override // xx0.s
    public void e() {
        g(3, "user cancel");
    }

    @Override // xx0.s
    public void f(ox0.m confirmController) {
        kotlin.jvm.internal.o.g(confirmController, "confirmController");
        m2.j("MicroMsg.OpenIMKefuConfirmBaseUIModel", "OpenIMKefuConfirmUIModel onCreate: %s", this);
        this.f428175e = confirmController;
    }

    public final void g(int i16, String str) {
        ox0.m mVar = this.f428175e;
        if (mVar != null) {
            Intent intent = new Intent();
            intent.putExtra("key_result_err_code", i16);
            intent.putExtra("key_result_err_msg", str);
            ((c1) mVar).f(-1, i16, intent);
        }
    }

    @Override // xx0.s
    public void release() {
        this.f428174d = null;
    }
}
