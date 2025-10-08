package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Looper;
import android.os.Process;
import com.tencent.mars.xlog.Xlog;
import com.tencent.wxmm.IConfCallBack;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class d0 implements IConfCallBack {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f90453a;

    public d0(f0 f0Var) {
        this.f90453a = f0Var;
    }

    @Override // com.tencent.wxmm.IConfCallBack
    public byte[] callBackFromConf(int i16, int i17, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeCallbackMgr", "hy: triggered native callback: %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
        HashSet hashSet = (HashSet) this.f90453a.f90460b.get(i16);
        if (hashSet == null || hashSet.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceNativeCallbackMgr", "hy: nobody's listening to event %d, what a pity!", Integer.valueOf(i16));
            return new byte[1];
        }
        ArrayList arrayList = new ArrayList(1);
        byte[] bArrC = new byte[1];
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            if (e0Var != null) {
                Object objA = e0Var.a(i17, e0Var.b(bArr));
                if (objA != null) {
                    bArrC = e0Var.c(objA);
                }
                if (!e0Var.d()) {
                    arrayList.add(e0Var);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceNativeCallbackMgr", "hy: item is null! weired", null);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            hashSet.remove((e0) it5.next());
        }
        return bArrC;
    }

    @Override // com.tencent.wxmm.IConfCallBack
    public void callbackVideoFrame(int i16, ByteBuffer byteBuffer, int i17, int i18, int i19) {
        j jVar = this.f90453a.f90461c;
        if (jVar != null) {
            jVar.a(i16, byteBuffer, i17, i18, i19);
        }
    }

    @Override // com.tencent.wxmm.IConfCallBack
    public void callbackWriteLog(int i16, String str, String str2, int i17, String str3, String str4, int i18) {
        com.tencent.mm.sdk.platformtools.o2 o2Var = com.tencent.mm.sdk.platformtools.m2.f182329b;
        if (i16 >= (o2Var != null ? o2Var.getLogLevel(0L) : 0)) {
            Xlog.logWrite2(i16, "CloudVoIPNative:" + str, str2, str3, Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str4);
        }
    }
}
