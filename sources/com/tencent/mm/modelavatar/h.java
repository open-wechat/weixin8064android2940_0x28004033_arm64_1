package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class h implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f66341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f66342e;

    public h(r rVar, String str) {
        this.f66342e = rVar;
        this.f66341d = str;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AvatarService#checkAvatarExpire";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (x8.K0(this.f66341d)) {
            return;
        }
        if (this.f66341d.equals(this.f66342e.f66424h)) {
            m2.j("MicroMsg.AvatarService", "thisUser is empty!!", null);
            return;
        }
        r0 r0VarG = this.f66342e.g();
        if (r0VarG == null) {
            m2.j("MicroMsg.AvatarService", "istg is null!!", null);
            return;
        }
        q0 q0VarQ0 = r0VarG.q0(this.f66341d);
        if (q0VarQ0 == null || !q0VarQ0.e().equals(this.f66341d)) {
            m2.j("MicroMsg.AvatarService", "imgFlag is null or username not equal", null);
            return;
        }
        if (!(x8.i1() - (((long) q0VarQ0.f66416g) * 60) > 86400)) {
            m2.j("MicroMsg.AvatarService", "imgFlag is expired!!", null);
        } else if (x8.K0(q0VarQ0.d())) {
            m2.s("MicroMsg.AvatarService", "dkhurl user has no url [%s]", this.f66341d);
        } else {
            this.f66342e.j(this.f66341d);
        }
    }

    public String toString() {
        return super.toString() + "|checkAvatarExpire";
    }
}
