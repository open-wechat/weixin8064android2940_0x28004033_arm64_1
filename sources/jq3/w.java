package jq3;

import android.content.Context;
import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import nt0.n8;
import wq4.n64;
import wq4.p64;
import wq4.yf5;

/* loaded from: classes15.dex */
public class w extends eq3.z {

    /* renamed from: g, reason: collision with root package name */
    public static w f282287g;

    /* renamed from: e, reason: collision with root package name */
    public final a f282288e;

    /* renamed from: f, reason: collision with root package name */
    public t f282289f;

    public w(Context context, eq3.x xVar) {
        super(xVar);
        this.f282288e = new a();
    }

    @Override // eq3.z
    public void a() {
        this.f282288e.b();
        this.f223185d = null;
    }

    @Override // eq3.z
    public void b() {
    }

    @Override // eq3.z
    public void c() {
    }

    @Override // eq3.z
    public void d() {
    }

    @Override // eq3.z
    public void e() {
        if (this.f223185d == null) {
            m2.s("Micromsg.ShakeMusicMgr", "shakeGetListener == null", null);
            return;
        }
        System.currentTimeMillis();
        a aVar = this.f282288e;
        aVar.f282186o = this.f282289f;
        s sVar = new s() { // from class: jq3.w$$a
            @Override // jq3.s
            public final void a(yf5 yf5Var, long j16, boolean z16) {
                w wVar = this.f282290a;
                if (wVar.f223185d == null) {
                    m2.s("Micromsg.ShakeMusicMgr", "shakeGetListener == null", null);
                    return;
                }
                if (yf5Var == null) {
                    m2.s("Micromsg.ShakeMusicMgr", "resp null & return", null);
                    ArrayList arrayList = new ArrayList();
                    eq3.x xVar = wVar.f223185d;
                    if (xVar != null) {
                        ((ShakeReportUI) xVar).R6(arrayList, 4L);
                        return;
                    }
                    return;
                }
                LinkedList linkedList = ((p64) yf5Var).f407153i;
                m2.j("Micromsg.ShakeMusicMgr", "music size: %d", Integer.valueOf(linkedList.size()));
                ArrayList arrayList2 = new ArrayList();
                if (linkedList.size() > 0) {
                    n64 n64Var = (n64) linkedList.get(0);
                    m2.j("Micromsg.ShakeMusicMgr", "shake music is success, songName: %s, singerName: %s, bgUrl: %s", n64Var.f405421g, n64Var.f405422h, n64Var.f405424m);
                    eq3.r rVar = new eq3.r();
                    String str = n64Var.f405422h;
                    rVar.field_username = str;
                    rVar.field_nickname = n64Var.f405421g;
                    rVar.field_distance = str;
                    rVar.field_sns_bgurl = n64Var.f405424m;
                    rVar.field_type = 4;
                    rVar.field_insertBatch = 1;
                    rVar.field_reserved3 = "newShake";
                    try {
                        rVar.field_lvbuffer = yf5Var.toByteArray();
                    } catch (IOException e16) {
                        m2.s("Micromsg.ShakeMusicMgr", "insertItem, to lvbuf error [%s]", e16.getLocalizedMessage());
                    }
                    eq3.h0.ma().R0(rVar, true);
                    arrayList2.add(rVar);
                }
                ((ShakeReportUI) wVar.f223185d).R6(arrayList2, j16);
            }
        };
        n8.e().a(5245, aVar);
        boolean z16 = x8.f182599a;
        aVar.f282180f = (int) System.currentTimeMillis();
        aVar.f282185n = sVar;
        wk.w wVar = new wk.w(8000, 1, 4);
        aVar.f282184m = wVar;
        wVar.f392685m = -19;
        wVar.f392697y = aVar.f282191t;
        if (!wVar.k()) {
            m2.e("MicroMsg.MusicAndSingRecorder", "start record failed clientId: %d", Integer.valueOf(aVar.f282180f));
            aVar.a();
            return;
        }
        aVar.f282181g = System.currentTimeMillis();
        aVar.f282183i = false;
        aVar.f282188q = 0;
        aVar.f282182h = 1;
        aVar.f282189r = 0;
        aVar.f282190s = false;
    }
}
