package ia3;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import da3.h1;
import da3.j2;
import gl.b8;
import ht4.i0;
import ht4.l0;
import iv0.r;
import mn0.i;
import on0.f;
import org.json.JSONObject;
import rj.j;

/* loaded from: classes9.dex */
public class b extends l0 {

    /* renamed from: d */
    public final j f268927d;

    /* renamed from: e */
    public final i0 f268928e;

    /* renamed from: f */
    public final j f268929f;

    public b(i0 i0Var) {
        super(i0Var, a.f268919h2, "Music", null);
        this.f268928e = i0Var;
        this.f268927d = new i(20);
        this.f268929f = new i(10);
    }

    public final h1 G0(b8 b8Var, boolean z16, boolean z17) {
        h1 h1VarF = h1.f(b8Var.field_songLyric, a3.f181960a.getString(R.string.h4r), b8Var.field_songSnsShareUser, j2.h(b8Var), b8Var.field_songSinger, z16, z17);
        ((f) this.f268929f).put(b8Var.field_musicId, h1VarF);
        return h1VarF;
    }

    public void O0(String str, boolean z16) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("isBlock", Integer.valueOf(z16 ? 1 : 0));
        this.f268928e.e("Music", contentValues, "musicId=?", new String[]{str});
        a aVar = (a) ((f) this.f268927d).get(str);
        if (aVar != null) {
            aVar.field_isBlock = z16 ? 1 : 0;
        }
    }

    public a R0(r rVar) {
        boolean z16;
        String strA = pa3.c.a(rVar);
        a aVarX0 = x0(strA);
        if (aVarX0 == null) {
            aVarX0 = new a();
            z16 = false;
        } else {
            z16 = true;
        }
        aVarX0.field_musicId = strA;
        aVarX0.field_originMusicId = rVar.f272608e;
        aVarX0.field_musicType = rVar.f272607d;
        String str = rVar.f272620t;
        aVarX0.field_appId = str;
        if (x8.K0(str)) {
            aVarX0.field_appId = j2.d(rVar);
        }
        aVarX0.field_songAlbum = rVar.f272612i;
        aVarX0.field_songAlbumType = rVar.f272621u;
        aVarX0.field_songWifiUrl = rVar.f272614n;
        aVarX0.field_songName = rVar.f272610g;
        aVarX0.field_songSinger = rVar.f272611h;
        aVarX0.field_songWapLinkUrl = rVar.f272615o;
        aVarX0.field_songWebUrl = rVar.f272616p;
        aVarX0.field_songAlbumLocalPath = rVar.f272618r;
        aVarX0.field_songMediaId = rVar.f272623w;
        aVarX0.field_songSnsAlbumUser = rVar.f272625y;
        aVarX0.field_songAlbumUrl = rVar.f272613m;
        if (TextUtils.isEmpty(aVarX0.field_songLyric) && !TextUtils.isEmpty(rVar.f272617q)) {
            aVarX0.field_songLyric = rVar.f272617q;
        }
        aVarX0.field_songSnsShareUser = rVar.f272626z;
        if (TextUtils.isEmpty(aVarX0.field_songHAlbumUrl) && !x8.K0(rVar.f272624x)) {
            aVarX0.field_songHAlbumUrl = rVar.f272624x;
        }
        aVarX0.field_updateTime = System.currentTimeMillis();
        if (aVarX0.field_songId == 0) {
            String[] strArr = pa3.f.f326166a;
            int iE = pa3.f.e(rVar.f272614n);
            rVar.f272622v = iE;
            if (iE <= 0) {
                int iE2 = pa3.f.e(rVar.f272616p);
                rVar.f272622v = iE2;
                if (iE2 <= 0) {
                    rVar.f272622v = pa3.f.e(rVar.f272615o);
                }
            }
            if (pa3.f.b(rVar) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strB = pa3.f.b(rVar);
                if (strB != null) {
                    String str2 = new String(pa3.f.k(strB));
                    int iIndexOf = str2.indexOf("{");
                    if (iIndexOf != -1) {
                        str2 = str2.substring(iIndexOf);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        rVar.f272622v = jSONObject.optInt("song_ID");
                        if (x8.K0(rVar.f272610g)) {
                            rVar.f272610g = jSONObject.optString("song_Name");
                        }
                        if (x8.K0(rVar.f272615o)) {
                            rVar.f272615o = jSONObject.optString("song_WapLiveURL");
                        }
                        if (x8.K0(rVar.f272614n)) {
                            rVar.f272614n = jSONObject.optString("song_WifiURL");
                        }
                        if (x8.K0(rVar.f272612i)) {
                            rVar.f272612i = jSONObject.optString("song_Album");
                        }
                        if (x8.K0(rVar.f272611h)) {
                            rVar.f272611h = jSONObject.optString("song_Singer");
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Music.MusicUrlUtil", e16, "", new Object[0]);
                    }
                    if (rVar.f272622v == 0) {
                        rVar.f272622v = pa3.f.e(pa3.f.f326167b);
                    }
                    m2.j("MicroMsg.Music.MusicUrlUtil", "parseBCDForMusicWrapper %s: expend: %d %d", rVar.f272608e, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(rVar.f272622v));
                }
            }
            aVarX0.field_songId = rVar.f272622v;
        }
        if (aVarX0.field_songMId == null) {
            aVarX0.field_songMId = pa3.f.g(pa3.f.h(rVar));
        }
        if ((x8.K0(aVarX0.field_songWapLinkUrl) || aVarX0.field_songWapLinkUrl.equals(aVarX0.field_songWebUrl)) && !x8.K0(aVarX0.field_songWifiUrl)) {
            aVarX0.field_songWapLinkUrl = aVarX0.field_songWifiUrl;
        }
        if (aVarX0.field_songId == 0 && rVar.f272607d == 4) {
            try {
                aVarX0.field_songId = Integer.valueOf(rVar.f272608e).intValue();
            } catch (Exception unused) {
            }
        }
        aVarX0.field_hideBanner = rVar.B;
        aVarX0.field_jsWebUrlDomain = rVar.C;
        aVarX0.field_startTime = rVar.D;
        aVarX0.Z1 = rVar.E;
        aVarX0.field_protocol = rVar.F;
        aVarX0.field_barBackToWebView = rVar.G;
        aVarX0.field_musicbar_url = rVar.H;
        aVarX0.field_srcUsername = rVar.I;
        aVarX0.field_playbackRate = rVar.K;
        aVarX0.f268921b2 = rVar.R;
        aVarX0.f268922c2 = rVar.T;
        aVarX0.f268923d2 = rVar.U;
        aVarX0.f268924e2 = rVar.V;
        aVarX0.f268925f2 = rVar.M;
        aVarX0.f268926g2 = rVar.N;
        aVarX0.field_mid = rVar.P;
        if (z16) {
            m2.j("MicroMsg.Music.MusicStorage", "update music %s", strA);
            update(aVarX0, new String[0]);
        } else {
            m2.j("MicroMsg.Music.MusicStorage", "insert music %s", strA);
            insert(aVarX0);
        }
        ((f) this.f268927d).put(strA, aVarX0);
        return aVarX0;
    }

    public a S0(String str, int i16, int i17) {
        m2.j("MicroMsg.Music.MusicStorage", "updateMusicWithColor %s %d %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        a aVarX0 = x0(str);
        if (aVarX0 == null) {
            m2.e("MicroMsg.Music.MusicStorage", "updateMusicWithColor can not find music %s", str);
            return null;
        }
        aVarX0.field_songBgColor = i16;
        aVarX0.field_songLyricColor = i17;
        update(aVarX0, "songBgColor", "songLyricColor");
        ((f) this.f268927d).put(str, aVarX0);
        return aVarX0;
    }

    public a d1(String str, String str2, String str3, String str4, boolean z16, boolean z17) {
        a aVarX0 = x0(str);
        if (aVarX0 == null) {
            m2.e("MicroMsg.Music.MusicStorage", "updateMusicWithLyricResponse can not find music %s", str);
            return null;
        }
        if (!x8.K0(str2)) {
            aVarX0.field_songAlbumUrl = str2;
        }
        aVarX0.field_songHAlbumUrl = str3;
        if (!TextUtils.isEmpty(str4)) {
            aVarX0.field_songLyric = str4;
        }
        update(aVarX0, "songAlbumUrl", "songHAlbumUrl", "songLyric");
        ((f) this.f268927d).put(str, aVarX0);
        G0(aVarX0, z16, z17);
        return aVarX0;
    }

    public a x0(String str) {
        j jVar = this.f268927d;
        if (((f) jVar).get(str) != null) {
            return (a) ((f) jVar).get(str);
        }
        Cursor cursorA = this.f268928e.a(String.format("Select * From Music Where musicId=?", new Object[0]), new String[]{str}, 2);
        if (cursorA == null || !cursorA.moveToFirst()) {
            if (cursorA == null) {
                return null;
            }
            cursorA.close();
            return null;
        }
        a aVar = new a();
        aVar.convertFrom(cursorA);
        cursorA.close();
        ((f) jVar).put(str, aVar);
        return aVar;
    }
}
