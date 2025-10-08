package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import android.view.View;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@ym.c(exportInterface = hx4.g1.class)
/* loaded from: classes7.dex */
public class qf extends a implements hx4.g1, rn0.i1 {

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f188011o = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public boolean f188012e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f188013f = true;

    /* renamed from: g, reason: collision with root package name */
    public long f188014g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f188015h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f188016i = "";

    /* renamed from: m, reason: collision with root package name */
    public boolean f188017m = false;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f188018n = new HashMap();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (this.f188012e) {
            ig1.f.f().c();
        }
    }

    @Override // rn0.i1
    public boolean C3() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        if (this.f188012e) {
            this.f186947d.o().setOnScrollListener(null);
            this.f188013f = true;
            this.f188012e = false;
            this.f188017m = false;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f188012e = this.f186947d.f315264l.getBooleanExtra("key_record_msg_select", false).booleanValue();
        this.f188014g = this.f186947d.f315264l.getLongExtra("key_record_select_min_msg_id", -1L);
        this.f188015h = this.f186947d.f315264l.getIntExtra("key_record_select_msg_num", 0);
        this.f188016i = this.f186947d.f315264l.getStringExtra("Chat_User");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "isRecordSelect:%s lastSelectMinMsgId:%s lastSelectMsgNum:%s ", Boolean.valueOf(this.f188012e), Long.valueOf(this.f188014g), Integer.valueOf(this.f188015h));
    }

    @Override // rn0.i1
    public void d2(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "doInBackground %s", h1Var);
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (this.f188012e) {
            if (!this.f188017m && !j0()) {
                cp3.a.a().f205209a.f57443h = i0();
            }
            this.f188017m = true;
        }
    }

    public int i0() {
        CopyOnWriteArraySet copyOnWriteArraySet = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).U;
        if (copyOnWriteArraySet == null) {
            return 0;
        }
        return copyOnWriteArraySet.size();
    }

    public boolean j0() {
        return (this.f188014g == -1 || this.f188015h == 0) ? false : true;
    }

    @Override // rn0.i1
    public void o6(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "failDoJob %s", h1Var);
    }

    @Override // rn0.i1
    public boolean w1() {
        return false;
    }

    @Override // rn0.i1
    public boolean x6() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (this.f188012e) {
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class));
            kVar.V = new of(this);
            kVar.R = true;
            kVar.h(null);
            kVar.f186784s1 = null;
            kVar.f186786u1 = null;
            kVar.f186788w1 = null;
            kVar.f186792y1 = null;
            kVar.A1 = null;
            kVar.S = true;
            kVar.U.clear();
            if (j0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "onChattingEnterAnimEnd isEnterLastPosition:%s", Boolean.valueOf(j0()));
                ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).O0(this.f188016i, this.f188014g, true, false, false, 0, false, hy4.m.ACTION_POSITION);
            }
        }
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
        Object[] objArr = new Object[1];
        objArr[0] = bundle != null ? bundle.toString() : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "doOnlySelectRecordMsg %s", objArr);
        this.f188013f = false;
        this.f186947d.d();
    }

    @Override // rn0.i1
    public void z6(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "requestExitSelectedMode %s", h1Var);
    }
}
