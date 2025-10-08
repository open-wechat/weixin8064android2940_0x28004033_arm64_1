package com.tencent.mm.smiley;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.SmileyInfo;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f182874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f182875e;

    public r1(ArrayList arrayList, s1 s1Var) {
        this.f182874d = arrayList;
        this.f182875e = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m1 m1Var = s1.f182884m;
        StringBuilder sb6 = new StringBuilder();
        String str = s1.f182887p;
        sb6.append(str);
        String str2 = s1.f182892u;
        sb6.append(str2);
        String string = sb6.toString();
        if (w6.k(string)) {
            m2.j("MicroMsg.QQSmileyManager", "saveSmileyResFile localNewSmileyConfig exists", null);
        } else {
            if (!w6.k(str)) {
                w6.v(str);
            }
            w6.c(s1.f182889r + str2, string);
            StringBuilder sb7 = new StringBuilder("saveSmileyResFile success, localNewSmileyConfig:");
            sb7.append(string);
            m2.j("MicroMsg.QQSmileyManager", sb7.toString(), null);
        }
        for (SmileyInfo smileyInfo : this.f182874d) {
            StringBuilder sb8 = new StringBuilder();
            String str3 = s1.f182887p;
            sb8.append(str3);
            sb8.append(smileyInfo.field_fileName);
            if (!w6.k(sb8.toString())) {
                w6.c(s1.f182889r + smileyInfo.field_fileName, str3 + smileyInfo.field_fileName);
            }
        }
        s1 s1Var = this.f182875e;
        if (s1Var.f182893a.length != s1Var.f182895c.length) {
            m2.j("MicroMsg.QQSmileyManager", "saveSmileyResFile read smiley array failed.", null);
            return;
        }
        String str4 = s1.f182888q;
        if (w6.v(str4)) {
            w6.b(s1.f182890s, str4);
            m2.j("MicroMsg.QQSmileyManager", "saveSmileyResFile success, localQQSmileyDir:" + str4, null);
        }
    }
}
