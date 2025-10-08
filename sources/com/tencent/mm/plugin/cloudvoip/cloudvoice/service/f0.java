package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.util.SparseArray;
import com.tencent.wxmm.IConfCallBack;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class f0 {

    /* renamed from: a */
    public IConfCallBack f90459a = null;

    /* renamed from: c */
    public j f90461c = null;

    /* renamed from: b */
    public final SparseArray f90460b = new SparseArray(5);

    public IConfCallBack a(boolean z16) {
        IConfCallBack iConfCallBack;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeCallbackMgr", "hy: trigger validate callback %b", Boolean.valueOf(z16));
        synchronized (this) {
            if (z16) {
                this.f90459a = new d0(this);
            } else {
                this.f90459a = null;
            }
            this.f90460b.clear();
            iConfCallBack = this.f90459a;
        }
        return iConfCallBack;
    }

    public void b(int i16, e0 e0Var) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeCallbackMgr", "hy: registering event id: %d", Integer.valueOf(i16));
        synchronized (this) {
            HashSet hashSet = (HashSet) this.f90460b.get(i16);
            if (hashSet == null) {
                z16 = true;
                hashSet = new HashSet(1);
            } else {
                z16 = false;
            }
            hashSet.add(e0Var);
            if (z16) {
                this.f90460b.append(i16, hashSet);
            }
        }
    }

    public void c(int i16, e0 e0Var) {
        synchronized (this) {
            HashSet hashSet = (HashSet) this.f90460b.get(i16);
            if (hashSet != null) {
                hashSet.remove(e0Var);
            }
        }
    }
}
