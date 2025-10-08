package kc;

import com.tencent.liteapp.framework.dynamic_module.impl.JumpRemindImpl$LiteAppOnCloseListener;
import com.tencent.mm.wallet_core.model.p0;

/* loaded from: classes10.dex */
public final class e implements com.tencent.mm.wallet_core.model.r {

    /* renamed from: a */
    public final /* synthetic */ h f288292a;

    /* renamed from: b */
    public final /* synthetic */ di5.p f288293b;

    /* renamed from: c */
    public final /* synthetic */ di5.p f288294c;

    public e(h hVar, di5.p pVar, di5.p pVar2) {
        this.f288292a = hVar;
        this.f288293b = pVar;
        this.f288294c = pVar2;
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onCancel() {
        h hVar = this.f288292a;
        p0 p0Var = hVar.f288297a;
        boolean z16 = false;
        if (p0Var != null && p0Var.b()) {
            z16 = true;
        }
        if (z16) {
            this.f288293b.invoke(Boolean.FALSE, null);
        } else {
            this.f288294c.invoke(Boolean.FALSE, null);
        }
        JumpRemindImpl$LiteAppOnCloseListener jumpRemindImpl$LiteAppOnCloseListener = hVar.f288298b;
        if (jumpRemindImpl$LiteAppOnCloseListener != null) {
            jumpRemindImpl$LiteAppOnCloseListener.dead();
        }
        p0 p0Var2 = hVar.f288297a;
        if (p0Var2 != null) {
            p0Var2.f();
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onEnter() {
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlCancel() {
        h hVar = this.f288292a;
        p0 p0Var = hVar.f288297a;
        boolean z16 = false;
        if (p0Var != null && p0Var.b()) {
            z16 = true;
        }
        if (z16) {
            this.f288293b.invoke(Boolean.FALSE, null);
        } else {
            this.f288294c.invoke(Boolean.FALSE, null);
        }
        JumpRemindImpl$LiteAppOnCloseListener jumpRemindImpl$LiteAppOnCloseListener = hVar.f288298b;
        if (jumpRemindImpl$LiteAppOnCloseListener != null) {
            jumpRemindImpl$LiteAppOnCloseListener.dead();
        }
        p0 p0Var2 = hVar.f288297a;
        if (p0Var2 != null) {
            p0Var2.f();
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlOk() {
        h hVar = this.f288292a;
        p0 p0Var = hVar.f288297a;
        boolean z16 = false;
        if (p0Var != null && p0Var.b()) {
            z16 = true;
        }
        if (z16) {
            this.f288293b.invoke(Boolean.TRUE, null);
        } else {
            this.f288294c.invoke(Boolean.TRUE, null);
        }
        JumpRemindImpl$LiteAppOnCloseListener jumpRemindImpl$LiteAppOnCloseListener = hVar.f288298b;
        if (jumpRemindImpl$LiteAppOnCloseListener != null) {
            jumpRemindImpl$LiteAppOnCloseListener.dead();
        }
        p0 p0Var2 = hVar.f288297a;
        if (p0Var2 != null) {
            p0Var2.f();
        }
    }
}
