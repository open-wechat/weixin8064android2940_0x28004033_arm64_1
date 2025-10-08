package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public class e6 extends ym.d implements ym.k {

    /* renamed from: d */
    public final CopyOnWriteArraySet f187314d = new CopyOnWriteArraySet();

    @Override // ym.d
    public boolean J() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ym.d dVar = (ym.d) it.next();
            if (dVar.J()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingResponseObserver", "canInterceptClick consumed by %s", dVar);
                return true;
            }
        }
        return false;
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).K(i16, i17, intent);
        }
    }

    @Override // ym.d
    public void L() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).L();
        }
    }

    @Override // ym.d
    public void M() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).M();
        }
    }

    @Override // ym.d
    public void N() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).N();
        }
    }

    @Override // ym.d
    public void O(Configuration configuration) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).O(configuration);
        }
    }

    @Override // ym.d
    public void P(pb3.o0 o0Var) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).P(o0Var);
        }
    }

    @Override // ym.d
    public void Q() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).Q();
        }
    }

    @Override // ym.d
    public void R(long j16, String str) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).R(j16, str);
        }
    }

    @Override // ym.d
    public void S() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).S();
        }
    }

    @Override // ym.d
    public void T() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).T();
        }
    }

    @Override // ym.d
    public void U() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).U();
        }
    }

    @Override // ym.d
    public void V(RecyclerView recyclerView, c75.w0 w0Var) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).V(recyclerView, w0Var);
        }
    }

    @Override // ym.d
    public void X() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).X();
        }
    }

    @Override // ym.d
    public void Y() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).Y();
        }
    }

    @Override // ym.d
    public boolean Z() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ym.d dVar = (ym.d) it.next();
            if (dVar.Z()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingResponseObserver", "interceptClick consumed by %s", dVar);
                return true;
            }
        }
        return false;
    }

    @Override // ym.d
    public boolean a0(int i16, KeyEvent keyEvent) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ym.d dVar = (ym.d) it.next();
            if (dVar.a0(i16, keyEvent)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingResponseObserver", "keyCode(%s) consumed by %s", Integer.valueOf(i16), dVar);
                return true;
            }
        }
        return false;
    }

    @Override // ym.d
    public void b0() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).b0();
        }
    }

    @Override // ym.d
    public void c0(String str, String str2) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).c0(str, str2);
        }
    }

    @Override // ym.d
    public void d0() {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).d0();
        }
    }

    @Override // ym.d
    public void e0(int i16, String[] strArr, int[] iArr) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).e0(i16, strArr, iArr);
        }
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).f0(view, i16, i17, i18, i19);
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).g0(view, i16);
        }
    }

    @Override // ym.d
    public void h0(String str, long j16, CharSequence charSequence) {
        Iterator it = this.f187314d.iterator();
        while (it.hasNext()) {
            ((ym.d) it.next()).h0(str, j16, charSequence);
        }
    }
}
