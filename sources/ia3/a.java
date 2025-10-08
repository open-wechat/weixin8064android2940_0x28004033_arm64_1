package ia3;

import gl.b8;
import ht4.e0;
import iv0.r;

/* loaded from: classes9.dex */
public class a extends b8 {

    /* renamed from: h2, reason: collision with root package name */
    public static final e0 f268919h2 = b8.initAutoDBInfo(a.class);
    public String Z1;

    /* renamed from: a2, reason: collision with root package name */
    public String f268920a2;

    /* renamed from: b2, reason: collision with root package name */
    public String f268921b2;

    /* renamed from: c2, reason: collision with root package name */
    public boolean f268922c2;

    /* renamed from: d2, reason: collision with root package name */
    public boolean f268923d2;

    /* renamed from: e2, reason: collision with root package name */
    public boolean f268924e2 = true;

    /* renamed from: f2, reason: collision with root package name */
    public boolean f268925f2 = false;

    /* renamed from: g2, reason: collision with root package name */
    public boolean f268926g2 = true;

    public r D0() {
        r rVar = new r();
        rVar.f272608e = this.field_originMusicId;
        rVar.f272607d = this.field_musicType;
        rVar.f272620t = this.field_appId;
        rVar.f272612i = this.field_songAlbum;
        rVar.f272621u = this.field_songAlbumType;
        rVar.f272613m = this.field_songAlbumUrl;
        rVar.f272624x = this.field_songHAlbumUrl;
        rVar.f272617q = this.field_songLyric;
        rVar.f272614n = this.field_songWifiUrl;
        rVar.f272610g = this.field_songName;
        rVar.f272611h = this.field_songSinger;
        rVar.f272615o = this.field_songWapLinkUrl;
        rVar.f272616p = this.field_songWebUrl;
        rVar.f272618r = this.field_songAlbumLocalPath;
        rVar.f272623w = this.field_songMediaId;
        rVar.f272625y = this.field_songSnsAlbumUser;
        rVar.f272626z = this.field_songSnsShareUser;
        rVar.B = this.field_hideBanner;
        rVar.C = this.field_jsWebUrlDomain;
        rVar.D = this.field_startTime;
        rVar.E = this.Z1;
        rVar.F = this.field_protocol;
        rVar.G = this.field_barBackToWebView;
        rVar.H = this.field_musicbar_url;
        rVar.Q = this.f268920a2;
        rVar.I = this.field_srcUsername;
        rVar.K = this.field_playbackRate;
        rVar.R = this.f268921b2;
        rVar.T = this.f268922c2;
        rVar.U = this.f268923d2;
        rVar.V = this.f268924e2;
        rVar.M = this.f268925f2;
        rVar.N = this.f268926g2;
        rVar.P = this.field_mid;
        return rVar;
    }

    @Override // gl.b8, ht4.f0
    public e0 getDBInfo() {
        return f268919h2;
    }

    public boolean y0() {
        return (this.field_songBgColor == 0 || this.field_songLyricColor == 0) ? false : true;
    }
}
