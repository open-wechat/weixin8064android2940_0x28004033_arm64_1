package com.tencent.mm.mj_template.album_template.multi_template;

import androidx.lifecycle.f;
import androidx.lifecycle.y;
import bs0.b;
import bs0.c;
import bs0.d;
import bs0.e;
import bs0.g;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.sdk.platformtools.m2;
import es0.b1;
import j1.p4;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.p0;
import rs0.h;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/mj_template/album_template/multi_template/MMMusicManager;", "Landroidx/lifecycle/f;", "Lkotlinx/coroutines/x0;", "scope", "", "", "imageList", "<init>", "(Lkotlinx/coroutines/x0;Ljava/util/List;)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MMMusicManager implements f {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f65636d;

    /* renamed from: e, reason: collision with root package name */
    public final List f65637e;

    /* renamed from: f, reason: collision with root package name */
    public final u2 f65638f;

    /* renamed from: g, reason: collision with root package name */
    public final u2 f65639g;

    /* renamed from: h, reason: collision with root package name */
    public final u2 f65640h;

    /* renamed from: i, reason: collision with root package name */
    public final List f65641i;

    /* renamed from: m, reason: collision with root package name */
    public h f65642m;

    /* renamed from: n, reason: collision with root package name */
    public long f65643n;

    /* renamed from: o, reason: collision with root package name */
    public q2 f65644o;

    /* renamed from: p, reason: collision with root package name */
    public q2 f65645p;

    /* renamed from: q, reason: collision with root package name */
    public final b1 f65646q;

    public MMMusicManager(x0 scope, List<String> imageList) {
        o.g(scope, "scope");
        o.g(imageList, "imageList");
        this.f65636d = scope;
        this.f65637e = imageList;
        u2 u2VarC = r4.c(p0.f327427d, null, 2, null);
        this.f65638f = u2VarC;
        u2 u2VarC2 = r4.c(new MJMusicInfo("", "", "", null, null), null, 2, null);
        this.f65639g = u2VarC2;
        Boolean bool = Boolean.FALSE;
        u2 u2VarC3 = r4.c(bool, null, 2, null);
        this.f65640h = u2VarC3;
        u2 u2VarC4 = r4.c(bool, null, 2, null);
        this.f65641i = new ArrayList();
        b1 b1Var = new b1(u2VarC, u2VarC2, new c(this), u2VarC3, u2VarC4, new d(this), new e(this), new bs0.f(this), false, null, 512, null);
        b1Var.f223361l = new g(this);
        this.f65646q = b1Var;
    }

    public final void a(String str) {
        Object next;
        m2.j("MicroMsg.MMMusicManager", "innerRealSelectMusic() called with: musicId = " + str, null);
        Iterator it = ((Iterable) ((p4) this.f65638f).getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((MJMusicInfo) next).getMusicID(), str)) {
                    break;
                }
            }
        }
        MJMusicInfo mJMusicInfo = (MJMusicInfo) next;
        if (mJMusicInfo != null) {
            m2.j("MicroMsg.MMMusicManager", "switch music: switch to " + mJMusicInfo.getMusicID(), null);
            q2 q2Var = this.f65645p;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f65645p = l.d(this.f65636d, null, null, new b(this, mJMusicInfo, str, null), 3, null);
        }
    }

    public final void b() {
        f0 f0Var;
        h hVar = this.f65642m;
        if (hVar != null) {
            hVar.b();
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String musicID = ((MJMusicInfo) ((p4) this.f65639g).getValue()).getMusicID();
            o.f(musicID, "getMusicID(...)");
            a(musicID);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.MMMusicManager"
            java.lang.String r1 = "startRecommend: "
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.util.List r1 = r9.f65641i
            boolean r1 = r1.isEmpty()
            r3 = 1
            r1 = r1 ^ r3
            if (r1 != 0) goto L22
            kotlinx.coroutines.q2 r1 = r9.f65644o
            r4 = 0
            if (r1 == 0) goto L1f
            boolean r1 = r1.a()
            if (r1 != r3) goto L1f
            goto L20
        L1f:
            r3 = r4
        L20:
            if (r3 == 0) goto L28
        L22:
            java.lang.String r1 = "startRecommend: skip recommend"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
        L28:
            kotlinx.coroutines.x0 r3 = r9.f65636d
            r4 = 0
            r5 = 0
            bs0.i r6 = new bs0.i
            r6.<init>(r9, r2)
            r7 = 3
            r8 = 0
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
            r9.f65644o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager.c():void");
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onDestroy(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.MMMusicManager", "onDestroy: ", null);
        m2.j("MicroMsg.MMMusicManager", "release: ", null);
        l.d(this.f65636d, null, null, new bs0.h(this, null), 3, null);
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onPause(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.MMMusicManager", "onPause: ", null);
        m2.j("MicroMsg.MMMusicManager", "pausePlay: ", null);
        h hVar = this.f65642m;
        if (hVar != null) {
            hVar.a();
        }
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onResume(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.MMMusicManager", "onResume: ", null);
        b();
    }
}
