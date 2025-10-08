package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c0 implements com.tencent.wechat.aff.affroam.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f87154a;

    public c0(di5.p pVar) {
        this.f87154a = pVar;
    }

    @Override // com.tencent.wechat.aff.affroam.d1
    public final void a(int i16, ArrayList arrayList) {
        m2.j("MicroMsg.NewRoamBackupManager", "[+] Get all backup packages complete, error = " + i16 + ", pkgs.size= " + arrayList.size(), null);
        this.f87154a.invoke(Integer.valueOf(i16), arrayList);
    }
}
