package com.tencent.mm.pluginsdk.ui.tools;

import gf5.fz;
import java.util.Map;
import wq4.rh4;

/* loaded from: classes7.dex */
public class i0 extends rn0.h {

    /* renamed from: b */
    public String f181228b = "";

    /* renamed from: c */
    public String f181229c = "";

    /* renamed from: d */
    public String f181230d = "";

    /* renamed from: e */
    public String f181231e = "";

    /* renamed from: f */
    public String f181232f = "";

    /* renamed from: g */
    public String f181233g = "";

    /* renamed from: h */
    public String f181234h = "";

    /* renamed from: i */
    public String f181235i = "";

    /* renamed from: j */
    public String f181236j = "";

    /* renamed from: k */
    public String f181237k = "";

    /* renamed from: l */
    public String f181238l = "";

    /* renamed from: m */
    public String f181239m = "";

    /* renamed from: n */
    public int f181240n = 0;

    /* renamed from: o */
    public String f181241o = "";

    /* renamed from: p */
    public String f181242p = "";

    /* renamed from: q */
    public String f181243q = "";

    /* renamed from: r */
    public int f181244r;

    /* renamed from: s */
    public String f181245s;

    /* renamed from: t */
    public String f181246t;

    public static rh4 f(i0 i0Var) {
        rh4 rh4Var = new rh4();
        if (i0Var == null) {
            return rh4Var;
        }
        rh4Var.set(0, i0Var.f181230d);
        rh4Var.set(1, i0Var.f181231e);
        rh4Var.set(2, i0Var.f181232f);
        rh4Var.set(3, i0Var.f181233g);
        rh4Var.set(4, i0Var.f181234h);
        rh4Var.set(5, i0Var.f181235i);
        rh4Var.set(7, i0Var.f181236j);
        rh4Var.set(8, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.E1(i0Var.f181237k)));
        rh4Var.set(9, i0Var.f181238l);
        rh4Var.set(10, Integer.valueOf(i0Var.f181240n));
        rh4Var.set(6, i0Var.f181239m);
        rh4Var.set(12, i0Var.f181241o);
        rh4Var.set(11, i0Var.f181242p);
        rh4Var.set(16, i0Var.f181228b);
        rh4Var.set(18, Integer.valueOf(i0Var.f181244r));
        rh4Var.set(19, i0Var.f181245s);
        rh4Var.set(20, i0Var.f181246t);
        return rh4Var;
    }

    @Override // rn0.h
    public rn0.h a() {
        i0 i0Var = new i0();
        i0Var.f181228b = this.f181228b;
        i0Var.f181229c = this.f181229c;
        i0Var.f181230d = this.f181230d;
        i0Var.f181231e = this.f181231e;
        i0Var.f181232f = this.f181232f;
        i0Var.f181233g = this.f181233g;
        i0Var.f181234h = this.f181234h;
        i0Var.f181235i = this.f181235i;
        i0Var.f181236j = this.f181236j;
        i0Var.f181237k = this.f181237k;
        i0Var.f181238l = this.f181238l;
        i0Var.f181239m = this.f181239m;
        i0Var.f181240n = this.f181240n;
        i0Var.f181242p = this.f181242p;
        i0Var.f181243q = this.f181243q;
        i0Var.f181245s = this.f181245s;
        i0Var.f181244r = this.f181244r;
        i0Var.f181246t = this.f181246t;
        return i0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181228b)) {
            sb6.append("<songalbumurl>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181228b));
            sb6.append("</songalbumurl>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181229c)) {
            sb6.append("<songlyric>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181229c));
            sb6.append("</songlyric>");
        }
        if (this.f181244r > 0) {
            sb6.append("<tingListenItem>");
            sb6.append("<type>");
            sb6.append(this.f181244r);
            sb6.append("</type>");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181245s)) {
                sb6.append("<listenItem>");
                sb6.append(this.f181245s);
                sb6.append("</listenItem>");
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181246t)) {
                sb6.append("<listenId>");
                sb6.append(this.f181246t);
                sb6.append("</listenId>");
            }
            sb6.append("</tingListenItem>");
        }
        sb6.append("<musicShareItem>");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181230d)) {
            sb6.append("<mvObjectId>");
            sb6.append(this.f181230d);
            sb6.append("</mvObjectId>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181231e)) {
            sb6.append("<mvNonceId>");
            sb6.append(this.f181231e);
            sb6.append("</mvNonceId>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181232f)) {
            sb6.append("<mvCoverUrl>");
            sb6.append(rn0.q.g(this.f181232f));
            sb6.append("</mvCoverUrl>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181233g)) {
            sb6.append("<mvMakerFinderNickname>");
            sb6.append(rn0.q.g(this.f181233g));
            sb6.append("</mvMakerFinderNickname>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181234h)) {
            sb6.append("<mvSingerName>");
            sb6.append(rn0.q.g(this.f181234h));
            sb6.append("</mvSingerName>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181235i)) {
            sb6.append("<mvAlbumName>");
            sb6.append(rn0.q.g(this.f181235i));
            sb6.append("</mvAlbumName>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181236j)) {
            sb6.append("<mvMusicGenre>");
            sb6.append(rn0.q.g(this.f181236j));
            sb6.append("</mvMusicGenre>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181237k)) {
            sb6.append("<mvIssueDate>");
            sb6.append(rn0.q.g(this.f181237k));
            sb6.append("</mvIssueDate>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181238l)) {
            sb6.append("<mvIdentification>");
            sb6.append(rn0.q.g(this.f181238l));
            sb6.append("</mvIdentification>");
        }
        sb6.append("<musicDuration>");
        sb6.append(this.f181240n);
        sb6.append("</musicDuration>");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181239m)) {
            sb6.append("<mvExtInfo>");
            sb6.append(rn0.q.g(this.f181239m));
            sb6.append("</mvExtInfo>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181241o)) {
            sb6.append("<mvOperationUrl>");
            sb6.append(rn0.q.g(this.f181241o));
            sb6.append("</mvOperationUrl>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181242p)) {
            sb6.append("<mid>");
            sb6.append(rn0.q.g(this.f181242p));
            sb6.append("</mid>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181243q)) {
            sb6.append("<appIdForSourceDisplay>");
            sb6.append(rn0.q.g(this.f181243q));
            sb6.append("</appIdForSourceDisplay>");
        }
        sb6.append("</musicShareItem>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f181228b = (String) map.get(".msg.appmsg.songalbumurl");
        this.f181229c = (String) map.get(".msg.appmsg.songlyric");
        this.f181230d = (String) map.get(".msg.appmsg.musicShareItem.mvObjectId");
        this.f181231e = (String) map.get(".msg.appmsg.musicShareItem.mvNonceId");
        this.f181232f = (String) map.get(".msg.appmsg.musicShareItem.mvCoverUrl");
        this.f181233g = (String) map.get(".msg.appmsg.musicShareItem.mvMakerFinderNickname");
        this.f181234h = (String) map.get(".msg.appmsg.musicShareItem.mvSingerName");
        this.f181235i = (String) map.get(".msg.appmsg.musicShareItem.mvAlbumName");
        this.f181236j = (String) map.get(".msg.appmsg.musicShareItem.mvMusicGenre");
        this.f181237k = (String) map.get(".msg.appmsg.musicShareItem.mvIssueDate");
        this.f181238l = (String) map.get(".msg.appmsg.musicShareItem.mvIdentification");
        this.f181239m = (String) map.get(".msg.appmsg.musicShareItem.mvExtInfo");
        this.f181240n = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msg.appmsg.musicShareItem.musicDuration"), 0);
        this.f181241o = (String) map.get(".msg.appmsg.musicShareItem.mvOperationUrl");
        this.f181242p = (String) map.get(".msg.appmsg.musicShareItem.mid");
        this.f181243q = (String) map.get(".msg.appmsg.musicShareItem.appIdForSourceDisplay");
        this.f181245s = (String) map.get(".msg.appmsg.tingListenItem.listenItem");
        this.f181244r = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msg.appmsg.tingListenItem.type"), 0);
        this.f181246t = (String) map.get(".msg.appmsg.tingListenItem.listenId");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181228b) || this.f181244r <= 0 || com.tencent.mm.sdk.platformtools.x8.K0(this.f181245s)) {
            return;
        }
        fz fzVarB = f74.w4.b(this.f181245s);
        String strF = fzVarB != null ? fzVarB.f() : null;
        if (strF == null) {
            strF = "";
        }
        this.f181228b = strF;
    }
}
