package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.util.SparseArray;
import com.tencent.wxmm.IConfCallBack;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class f0 {

    /* renamed from: a */
    public IConfCallBack f140772a;

    /* renamed from: c */
    public v4 f140774c = null;

    /* renamed from: b */
    public final SparseArray f140773b = new SparseArray(5);

    public f0() {
        this.f140772a = null;
        this.f140772a = new d0(this);
    }

    public IConfCallBack a(boolean z16) {
        IConfCallBack iConfCallBack;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeCallbackMgr", "hy: trigger validate callback %b", Boolean.valueOf(z16));
        synchronized (this) {
            if (z16) {
                this.f140773b.clear();
                iConfCallBack = this.f140772a;
            } else {
                iConfCallBack = this.f140772a;
            }
        }
        return iConfCallBack;
    }

    public void b(int i16, e0 e0Var) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeCallbackMgr", "hy: registering event id: %d", Integer.valueOf(i16));
        synchronized (this) {
            HashSet hashSet = (HashSet) this.f140773b.get(i16);
            if (hashSet == null) {
                z16 = true;
                hashSet = new HashSet(1);
            } else {
                z16 = false;
            }
            hashSet.add(e0Var);
            if (z16) {
                this.f140773b.append(i16, hashSet);
            }
        }
    }

    public void c(int i16, e0 e0Var) {
        synchronized (this) {
            HashSet hashSet = (HashSet) this.f140773b.get(i16);
            if (hashSet != null) {
                hashSet.remove(e0Var);
            }
        }
    }
}
