package com.tencent.mm.autogen.mmdata.rpt;

import fl.e;
import ql3.a;

/* loaded from: classes4.dex */
public final class SnsUserBehaviourInfoStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57851e;

    /* renamed from: f, reason: collision with root package name */
    public long f57852f;

    /* renamed from: g, reason: collision with root package name */
    public long f57853g;

    /* renamed from: h, reason: collision with root package name */
    public long f57854h;

    /* renamed from: i, reason: collision with root package name */
    public long f57855i;

    /* renamed from: j, reason: collision with root package name */
    public long f57856j;

    /* renamed from: k, reason: collision with root package name */
    public long f57857k;

    /* renamed from: l, reason: collision with root package name */
    public long f57858l;

    /* renamed from: m, reason: collision with root package name */
    public long f57859m;

    /* renamed from: n, reason: collision with root package name */
    public long f57860n;

    /* renamed from: o, reason: collision with root package name */
    public long f57861o;

    /* renamed from: p, reason: collision with root package name */
    public long f57862p;

    /* renamed from: q, reason: collision with root package name */
    public long f57863q;

    /* renamed from: r, reason: collision with root package name */
    public long f57864r;

    /* renamed from: s, reason: collision with root package name */
    public long f57865s;

    /* renamed from: u, reason: collision with root package name */
    public long f57867u;

    /* renamed from: v, reason: collision with root package name */
    public long f57868v;

    /* renamed from: w, reason: collision with root package name */
    public long f57869w;

    /* renamed from: x, reason: collision with root package name */
    public long f57870x;

    /* renamed from: y, reason: collision with root package name */
    public e f57871y;

    /* renamed from: d, reason: collision with root package name */
    public String f57850d = "";

    /* renamed from: t, reason: collision with root package name */
    public String f57866t = "";

    /* renamed from: z, reason: collision with root package name */
    public long f57872z = 0;
    public String A = "";
    public long B = 0;

    @Override // ql3.a
    public int g() {
        return 18840;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57850d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57851e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57852f);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f57853g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57854h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57855i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57856j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57857k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57858l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57859m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57860n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57861o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57862p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57863q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57864r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57865s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57866t);
        stringBuffer.append(",");
        stringBuffer.append(this.f57867u);
        stringBuffer.append(",");
        stringBuffer.append(this.f57868v);
        stringBuffer.append(",");
        stringBuffer.append(this.f57869w);
        stringBuffer.append(",");
        stringBuffer.append(this.f57870x);
        stringBuffer.append(",");
        e eVar = this.f57871y;
        stringBuffer.append(eVar != null ? eVar.f230798d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f57872z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OwnerUsername:");
        stringBuffer.append(this.f57850d);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f57851e);
        stringBuffer.append("\r\nIsFriend:");
        stringBuffer.append(this.f57852f);
        stringBuffer.append("\r\nOwnerSetting:0\r\nOwnerPrivacySetting:0\r\nSessionid:0\r\nAlbumEntrancePicCount:");
        stringBuffer.append(this.f57853g);
        stringBuffer.append("\r\nAlbumExplodeFeedCount:");
        stringBuffer.append(this.f57854h);
        stringBuffer.append("\r\nAlbumClickFeedCount:");
        stringBuffer.append(this.f57855i);
        stringBuffer.append("\r\nAlbumClickFeedList:0\r\nAlbumTimelineStayTime:");
        stringBuffer.append(this.f57856j);
        stringBuffer.append("\r\nAlbumTimeDragCount:");
        stringBuffer.append(this.f57857k);
        stringBuffer.append("\r\nLikeBanner:");
        stringBuffer.append(this.f57858l);
        stringBuffer.append("\r\nGalleryBrowseFeedCount:");
        stringBuffer.append(this.f57859m);
        stringBuffer.append("\r\nGalleryBrowsePictureCount:");
        stringBuffer.append(this.f57860n);
        stringBuffer.append("\r\nGalleryStayTime:");
        stringBuffer.append(this.f57861o);
        stringBuffer.append("\r\nFeedDetailPageBrowseFeedCount:");
        stringBuffer.append(this.f57862p);
        stringBuffer.append("\r\nFeedDetailPageBrowsePictureCount:");
        stringBuffer.append(this.f57863q);
        stringBuffer.append("\r\nFeedDetailPageStayTime:");
        stringBuffer.append(this.f57864r);
        stringBuffer.append("\r\nTotalStayTime:");
        stringBuffer.append(this.f57865s);
        stringBuffer.append("\r\nAlbumClickFeedListStr:");
        stringBuffer.append(this.f57866t);
        stringBuffer.append("\r\nalbumBannerFlag:");
        stringBuffer.append(this.f57867u);
        stringBuffer.append("\r\nsignatureFlag:");
        stringBuffer.append(this.f57868v);
        stringBuffer.append("\r\nwithFriendsFeedCount:");
        stringBuffer.append(this.f57869w);
        stringBuffer.append("\r\nwithFriendsStayTime:");
        stringBuffer.append(this.f57870x);
        stringBuffer.append("\r\nhasWithFriends:");
        stringBuffer.append(this.f57871y);
        stringBuffer.append("\r\nsceneType:");
        stringBuffer.append(this.f57872z);
        stringBuffer.append("\r\nalbumSessionid:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nstarCollectExpoFlag:");
        stringBuffer.append(this.B);
        return stringBuffer.toString();
    }
}
