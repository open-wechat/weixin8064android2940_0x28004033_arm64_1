package vz4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.lan_cs.SmartServer$Java2C;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes7.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f387643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f387644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ju0.h f387645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f387646g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rn0.q f387647h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387648i;

    public e0(i8 i8Var, com.tencent.mm.pluginsdk.model.app.d dVar, ju0.h hVar, kotlin.jvm.internal.f0 f0Var, rn0.q qVar, nx4.c cVar) {
        this.f387643d = i8Var;
        this.f387644e = dVar;
        this.f387645f = hVar;
        this.f387646g = f0Var;
        this.f387647h = qVar;
        this.f387648i = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvmKt$createFileViewModel$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFileMvvm", "progressPB(msgId:" + this.f387643d.getMsgId() + ") click, status:" + this.f387644e.field_status + ", progressPB:" + this.f387645f.f284190n, null);
        if (!this.f387645f.f284190n) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvmKt$createFileViewModel$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f387646g.f292775d = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Fa(this.f387643d, this.f387644e);
        int i16 = this.f387646g.f292775d;
        if (i16 != 100) {
            if (i16 != 101) {
                long j16 = this.f387644e.field_status;
                if (j16 == 105) {
                    if (kc.a() - this.f387644e.field_createTime < 432000000) {
                        com.tencent.mm.pluginsdk.model.app.t0.A(this.f387643d, this.f387647h.f347423f);
                        ep4.i iVar = ep4.i.f223020a;
                        i8 i8Var = this.f387643d;
                        rn0.q qVar = this.f387647h;
                        if (i8Var != null) {
                            ((rd5.t0) rd5.t0.f344539d).g(new x(qVar, i8Var, 4));
                        }
                    } else {
                        com.tencent.mm.pluginsdk.model.app.t0.P(this.f387648i, this.f387643d, R.string.f46458wg, this.f387647h);
                    }
                } else if (j16 == 102) {
                    f0.a(this.f387643d, this.f387647h.f347459o);
                } else if (dy4.b.f217022a.a(this.f387643d)) {
                    f0.b(this.f387643d, this.f387647h);
                } else {
                    com.tencent.mm.pluginsdk.model.app.t0.x(this.f387643d.getMsgId(), this.f387643d.V0(), this.f387647h.f347423f);
                    ep4.i iVar2 = ep4.i.f223020a;
                    i8 i8Var2 = this.f387643d;
                    if (i8Var2 != null) {
                        String strB = iVar2.b(i8Var2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSmartServerMgr", "removeFileInfo cgi:" + strB + ' ' + SmartServer$Java2C.removeFileInfo(strB), null);
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSmartServerMgr", "removeFileInfo msgInfo is null", null);
                    }
                    rn0.q qVar2 = this.f387647h;
                    i8 i8Var3 = this.f387643d;
                    if (i8Var3 != null) {
                        ((rd5.t0) rd5.t0.f344539d).g(new x(qVar2, i8Var3, 2));
                    }
                }
            }
            str = "onClick";
        } else {
            if (kc.a() - this.f387644e.field_createTime < 432000000) {
                sn0.f0 f0Var2 = sn0.g0.U0;
                i8 i8VarK = f0Var2.k(this.f387643d.V0(), this.f387643d.getMsgId());
                if (i8VarK != null) {
                    bv4.m mVarC = bv4.n0.c(hs.y.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    hs.y.sf((hs.y) mVarC, i8VarK, null, 0, false, 8, null);
                    f0Var2.s(i8VarK.V0(), i8VarK.getMsgId(), i8VarK);
                    String str2 = this.f387647h.f347423f;
                    com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(i8VarK.getMsgId(), i8VarK.V0());
                    if (dVarR0 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str2, null);
                    } else if (dVarR0.field_status != 198) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " get status failed: " + str2 + " status:" + dVarR0.field_status, null);
                    } else {
                        com.tencent.mm.pluginsdk.model.app.t0.m(true);
                        dVarR0.field_status = 101;
                        dVarR0.field_lastModifyTime = kc.e();
                        l5.aa().update(dVarR0, new String[0]);
                        if (((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
                            b45.z.f12482a.b(i8VarK, "file_resend_attach_from_fail");
                        } else {
                            l5.ma().d();
                        }
                    }
                    ep4.i iVar3 = ep4.i.f223020a;
                    ((rd5.t0) rd5.t0.f344539d).g(new x(this.f387647h, i8VarK, 4));
                }
            } else {
                com.tencent.mm.pluginsdk.model.app.t0.P(this.f387648i, this.f387643d, R.string.f46457wf, this.f387647h);
            }
            str = "onClick";
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvmKt$createFileViewModel$2$2", "android/view/View$OnClickListener", str, "(Landroid/view/View;)V");
    }
}
