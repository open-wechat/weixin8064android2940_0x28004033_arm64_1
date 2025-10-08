package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class i implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f66344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f66345e;

    public i(r rVar, String str) {
        this.f66345e = rVar;
        this.f66344d = str;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AvatarService#checkAvatarUpdateExpire";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f66344d.equals(this.f66345e.f66424h)) {
            return;
        }
        o oVar = (o) ((on0.f) this.f66345e.f66422f).i(this.f66344d);
        if (oVar == null || x8.i1() - oVar.f66396a <= 21600 || w6.k(b1.da().g(this.f66344d, false))) {
            return;
        }
        Object[] objArr = new Object[3];
        String str = this.f66344d;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Long.valueOf(oVar.f66396a);
        objArr[2] = Integer.valueOf(oVar.f66397b);
        m2.j("MicroMsg.AvatarService", "checkAvatarUpdateExpire refresh username:%s, lastTime:%s, retryCount:%s", objArr);
        ((on0.f) this.f66345e.f66422f).remove(this.f66344d);
        this.f66345e.j(this.f66344d);
    }

    public String toString() {
        return super.toString() + "|checkAvatarUpdateExpire";
    }
}
