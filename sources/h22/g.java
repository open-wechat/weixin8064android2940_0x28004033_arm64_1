package h22;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import bv4.n0;
import cl2.k;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.z;
import dl2.t;
import f12.o2;
import fk2.k2;
import j42.f0;
import js0.m0;
import js0.m7;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oa0.q;
import oh5.x;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import rj2.p;
import vj2.u;
import wk5.i0;
import wq4.bb2;
import wq4.gm6;
import wq4.jb2;
import wq4.vt2;
import wq4.wt2;
import y64.g0;
import zj0.h0;
import zj0.l0;

/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a */
    public jb2 f258442a;

    /* renamed from: b */
    public final AppCompatActivity f258443b;

    /* renamed from: c */
    public long f258444c;

    /* renamed from: d */
    public final g0 f258445d;

    /* renamed from: e */
    public final q52.h f258446e;

    /* renamed from: f */
    public String f258447f;

    /* renamed from: g */
    public String f258448g;

    /* renamed from: h */
    public y64.b f258449h;

    public g(jb2 jb2Var, AppCompatActivity activity, long j16, g0 g0Var, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 4) != 0 ? 0L : j16;
        g0Var = (i16 & 8) != 0 ? null : g0Var;
        o.g(activity, "activity");
        this.f258442a = jb2Var;
        this.f258443b = activity;
        this.f258444c = j16;
        this.f258445d = g0Var;
        this.f258447f = "";
        this.f258446e = new q52.h(activity, d(), new b(this));
    }

    public static boolean m(g gVar, bb2 bb2Var, long j16, String str, int i16, long j17, int i17, boolean z16, Intent intent, int i18, Object obj) throws JSONException {
        wt2 wt2Var;
        Intent intent2 = (i18 & 128) != 0 ? null : intent;
        gVar.getClass();
        gm6 gm6Var = (bb2Var == null || (wt2Var = (wt2) bb2Var.getCustom(17)) == null) ? null : (gm6) wt2Var.getCustom(1);
        if (gm6Var == null) {
            return false;
        }
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = gm6Var.f400051d;
        vt2Var.f412820e = gm6Var.f400052e;
        vt2Var.f412821f = gm6Var.f400053f;
        vt2Var.f412828p = j16;
        vt2Var.f412825m = str;
        if (intent2 == null) {
            intent2 = new Intent();
        }
        Intent intent3 = intent2;
        if (!(str == null || str.length() == 0)) {
            m2.j("FinderMusicTopicPostHandler", "handleClickPost: case2 post by feed music id " + str, null);
            intent3.putExtra("KEY_FINDER_POST_MUSIC_FEEDID", str);
        }
        intent3.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", bb2Var.toByteArray());
        intent3.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", bb2Var.getString(12));
        intent3.putExtra("KEY_ORIGIN_MUSIC_PLAY_DURATION", gVar.f(bb2Var));
        intent3.putExtra("key_ref_feed_id", gVar.g());
        AppCompatActivity activity = gVar.f258443b;
        o.g(activity, "activity");
        intent3.putExtra("key_ref_comment_scene", ((jz) z.f207384a.a(activity).a(jz.class)).f126830m);
        intent3.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
        if (!z16) {
            intent3.putExtra("KEY_FINDER_MJ_PUBLISHER_SHOW_MOVIE_COMPOSING_ENTRANCE", true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_feedid", v.t(j17 != 0 ? j17 : gVar.g()));
        jSONObject.put("source_songid", bb2Var.getString(12));
        String str2 = gVar.f258448g;
        if (str2 != null) {
            jSONObject.put("source_audioid", str2);
        }
        ((p) ((w00.e) n0.c(w00.e.class))).fa(gVar.f258443b, vt2Var, gVar.g(), i16, intent3, jSONObject, i17, false);
        return true;
    }

    public final String a(long j16) {
        String string;
        if (j16 == 0) {
            FinderItem finderItemD = d();
            BaseFinderFeed baseFinderFeedP = finderItemD != null ? t.f214868a.p(finderItemD) : null;
            j16 = baseFinderFeedP != null ? baseFinderFeedP.getItemId() : 0L;
        }
        if (j16 == 0) {
            m2.j("FinderMusicTopicPostHandler", "checkFeedMusicId: id is zero", null);
            return null;
        }
        jb2 jb2Var = this.f258442a;
        if (jb2Var == null || (string = jb2Var.getString(10)) == null) {
            m2.e("FinderMusicTopicPostHandler", "checkFeedMusicId: prefix is null", null);
            return null;
        }
        String str = string + ((Object) x.a(j16));
        m2.j("FinderMusicTopicPostHandler", "checkFeedMusicId: " + str, null);
        return str;
    }

    public final Intent b(int i16, bb2 bb2Var, String str) {
        String string;
        Object objM311constructorimpl;
        String postId;
        Intent intent = new Intent();
        if (i16 == 1001) {
            intent.putExtra("key_finder_post_router", 2);
            intent.putExtra("key_maas_entrance", 7);
        } else {
            intent.putExtra("key_finder_post_router", 3);
        }
        String strB = this.f258446e.b();
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH", strB);
        String str2 = "";
        if (bb2Var == null || (string = bb2Var.getString(5)) == null) {
            string = "";
        }
        intent.putExtra("KEY_FINDER_POST_ORIGIN_BGM_URL", string);
        jb2 jb2Var = this.f258442a;
        FinderItem finderItemD = d();
        AppCompatActivity activity = this.f258443b;
        String strC = f0.c(jb2Var, activity, finderItemD);
        String strA = f0.a(this.f258442a, activity);
        int iF = f(bb2Var);
        FinderItem finderItemD2 = d();
        boolean zB = o.b(finderItemD2 != null ? finderItemD2.getUserName() : null, np2.c.e(activity));
        intent.putExtra("key_finder_post_from", 18);
        k2 k2Var = k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        if (finderFeedReportObject != null && (postId = finderFeedReportObject.getPostId()) != null) {
            str2 = postId;
        }
        intent.putExtra("key_finder_post_id", str2);
        if (!(str == null || str.length() == 0)) {
            m2.j("FinderMusicTopicPostHandler", "innerPost: case3 post by feed music id " + str, null);
            intent.putExtra("KEY_FINDER_POST_MUSIC_FEEDID", str);
        }
        if (strB.length() > 0) {
            String string2 = bb2Var != null ? bb2Var.getString(5) : null;
            if ((string2 == null || string2.length() == 0) && bb2Var != null) {
                bb2Var.set(5, strB);
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", bb2Var != null ? bb2Var.toByteArray() : null));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        if (((Intent) objM311constructorimpl) == null) {
            m2.e("FinderMusicTopicPostHandler", "innerPost: to pb error", null);
        }
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", bb2Var != null ? bb2Var.getString(12) : null);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", strC);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_COVER_URL", strA);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PLAY_DURATION", iF);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_AUTHOR", this.f258447f);
        intent.putExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", zB);
        intent.putExtra("key_maas_entrance", 7);
        intent.putExtra("key_ref_feed_id", g());
        o.g(activity, "activity");
        intent.putExtra("key_ref_comment_scene", ((jz) z.f207384a.a(activity).a(jz.class)).f126830m);
        intent.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
        return intent;
    }

    public final void c(r64.a aVar) {
        k();
        q qVar = (q) n0.c(q.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ((na0.q) qVar).getClass();
        y64.v vVar = new y64.v(context);
        this.f258449h = vVar;
        g0 g0Var = this.f258445d;
        if (g0Var != null) {
            vVar.f432482y = g0Var;
        }
        vVar.B(aVar);
        y64.b bVar = this.f258449h;
        if (bVar != null) {
            ((y64.v) bVar).A(true);
        }
        y64.b bVar2 = this.f258449h;
        if (bVar2 != null) {
            ((y64.v) bVar2).f432468k = true;
        }
        if (bVar2 != null) {
            ((y64.v) bVar2).O();
        }
    }

    public final FinderItem d() {
        return k.f24702a.h(g());
    }

    public final bb2 e() {
        jb2 jb2Var = this.f258442a;
        bb2 bb2Var = jb2Var != null ? (bb2) jb2Var.getCustom(3) : null;
        String string = bb2Var != null ? bb2Var.getString(12) : null;
        if (!(string == null || string.length() == 0) && bb2Var != null) {
            bb2Var.set(0, bb2Var.getString(12));
        }
        return bb2Var;
    }

    public final int f(bb2 bb2Var) {
        FinderObject feedObject;
        FinderItem finderItemD = d();
        int iB = (finderItemD == null || (feedObject = finderItemD.getFeedObject()) == null) ? 0 : (int) cl2.z.b(feedObject);
        if (iB > 0) {
            return iB;
        }
        if (bb2Var != null) {
            return bb2Var.getInteger(9);
        }
        return 0;
    }

    public final long g() {
        if (this.f258444c == 0) {
            this.f258444c = f0.b(this.f258443b);
        }
        return this.f258444c;
    }

    public final void h(String source, Context targetContext, int i16, long j16, long j17) throws JSONException {
        int i17;
        int i18;
        String str;
        jz jzVar;
        int i19;
        String string;
        String string2;
        String string3;
        FinderFeedReportObject finderFeedReportObject;
        o.g(source, "source");
        o.g(targetContext, "targetContext");
        m2.j("FinderMusicTopicPostHandler", "handleClickPost: source=" + source + ", enterScene=" + i16 + ", feedId=" + v.t(g()) + " targetFeedId=" + v.t(j16) + ", targetContext=" + targetContext, null);
        bb2 bb2VarE = e();
        String strA = a(j16);
        StringBuilder sb6 = new StringBuilder("[handlePost] name:");
        sb6.append(bb2VarE != null ? bb2VarE.getString(2) : null);
        sb6.append(" docId:");
        sb6.append(bb2VarE != null ? bb2VarE.getString(0) : null);
        sb6.append(" song_id:");
        sb6.append(bb2VarE != null ? bb2VarE.getString(12) : null);
        sb6.append(" mediaStreamingUrl:");
        sb6.append(bb2VarE != null ? bb2VarE.getString(5) : null);
        m2.j("FinderMusicTopicPostHandler", sb6.toString(), null);
        k2 k2Var = k2.f230402a;
        AppCompatActivity context = this.f258443b;
        k2Var.V(k2Var.i(context, i16, false));
        StringBuilder sb7 = new StringBuilder();
        sb7.append(j1.b().j());
        sb7.append('_');
        boolean z16 = x8.f182599a;
        sb7.append(System.currentTimeMillis());
        String string4 = sb7.toString();
        k2Var.S(string4, null);
        k2Var.Q(string4);
        int iHashCode = source.hashCode();
        if (iHashCode == -324092691) {
            if (source.equals("HeaderPost")) {
                i17 = 3401;
                i18 = i17;
            }
            i18 = 0;
        } else if (iHashCode != 148559304) {
            if (iHashCode == 343709003 && source.equals("EffectTemplate")) {
                i17 = 3403;
                i18 = i17;
            }
            i18 = 0;
        } else {
            if (source.equals("BottomBar")) {
                i17 = 3402;
                i18 = i17;
            }
            i18 = 0;
        }
        FinderFeedReportObject finderFeedReportObject2 = k2.f230403b;
        if (finderFeedReportObject2 != null) {
            finderFeedReportObject2.setChildEnterScene(i18);
        }
        long jG = g();
        o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            str = string4;
            jzVar = (jz) z.f207384a.a(context).a(jz.class);
        } else {
            str = string4;
            jzVar = null;
        }
        k2Var.T(jG, jzVar != null ? jzVar.f126830m : 0);
        String string5 = bb2VarE != null ? bb2VarE.getString(12) : null;
        if (!(string5 == null || string5.length() == 0) && (finderFeedReportObject = k2.f230403b) != null) {
            finderFeedReportObject.setSongId(string5);
        }
        Intent intent = context.getIntent();
        int intExtra = intent != null ? intent.getIntExtra("key_source_postion", 0) : 0;
        FinderFeedReportObject finderFeedReportObject3 = k2.f230403b;
        if (finderFeedReportObject3 != null) {
            finderFeedReportObject3.setSourcePosition(intExtra);
        }
        boolean zB = o.b("EffectTemplate", source);
        if (zB) {
            Intent intent2 = new Intent();
            String str2 = this.f258448g;
            if (str2 == null) {
                jb2 jb2Var = this.f258442a;
                String string6 = jb2Var != null ? jb2Var.getString(15) : null;
                str2 = string6 == null ? "" : string6;
            }
            intent2.putExtra("KEY_FINDER_SOURCE_AUDIO_ID", str2);
            m(this, bb2VarE, j17, strA, i16, j16, i18, zB, null, 128, null);
            return;
        }
        int i26 = i18;
        if (!((m0) ((h0) n0.c(h0.class))).Ba()) {
            m mVarC = n0.c(w00.e.class);
            o.f(mVarC, "getService(...)");
            i1 i1VarN5 = w00.e.n5((w00.e) mVarC, targetContext, null, i16, 2, null);
            i1VarN5.f198461i = d.f258432d;
            i1VarN5.f198469q = new e(this, bb2VarE, j17, strA, i16, j16, i26, targetContext);
            i1VarN5.f198453d = f.f258441d;
            i1VarN5.u();
            return;
        }
        ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
        u.n(i16, false);
        if (m(this, bb2VarE, j17, strA, i16, j16, i26, zB, null, 128, null) || this.f258446e.e(targetContext)) {
            return;
        }
        ((m7) ((l0) n0.c(l0.class))).Ba("FinderMusicAggregationPageFollowShootingButton", i16, 0, str, true, "", (bb2VarE == null || (string3 = bb2VarE.getString(12)) == null) ? "" : string3, "");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_feedid", v.t(j16 != 0 ? j16 : g()));
        jSONObject.put("source_songid", bb2VarE != null ? bb2VarE.getString(12) : null);
        String str3 = this.f258448g;
        if (str3 == null) {
            jb2 jb2Var2 = this.f258442a;
            if (jb2Var2 != null) {
                i19 = 15;
                string2 = jb2Var2.getString(15);
            } else {
                i19 = 15;
                string2 = null;
            }
            str3 = string2 == null ? "" : string2;
        } else {
            i19 = 15;
        }
        jSONObject.put("source_audioid", str3);
        String string7 = jSONObject.toString();
        o.f(string7, "toString(...)");
        k2Var.U(i0.r(string7, ",", ";", false));
        Intent intentB = b(1001, bb2VarE, strA);
        intentB.putExtra("KEY_FINDER_MJ_PUBLISHER_SHOW_MOVIE_COMPOSING_ENTRANCE", true);
        String str4 = this.f258448g;
        if (str4 == null) {
            jb2 jb2Var3 = this.f258442a;
            string = jb2Var3 != null ? jb2Var3.getString(i19) : null;
            if (string == null) {
                string = "";
            }
        } else {
            string = str4;
        }
        intentB.putExtra("KEY_FINDER_SOURCE_AUDIO_ID", string);
        ((j0) n0.c(j0.class)).ae(context, intentB);
    }

    public final void j(int i16, Context context, long j16) throws JSONException {
        String string;
        long jG = j16;
        m2.j("FinderMusicTopicPostHandler", "innerPost " + i16 + " downloadFinish=" + this.f258446e.f333211d, null);
        bb2 bb2VarE = e();
        String strA = a(jG);
        k2 k2Var = k2.f230402a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_feedid", v.t(jG != 0 ? jG : g()));
        jSONObject.put("source_songid", bb2VarE != null ? bb2VarE.getString(12) : null);
        jSONObject.put("source_audioid", this.f258448g);
        String string2 = jSONObject.toString();
        o.f(string2, "toString(...)");
        k2Var.U(i0.r(string2, ",", ";", false));
        if (i16 == 1001) {
            l0 l0Var = (l0) n0.c(l0.class);
            String strKa = ((p) ((w00.e) n0.c(w00.e.class))).Ka();
            if (jG == 0) {
                jG = g();
            }
            String strT = v.t(jG);
            if (bb2VarE == null || (string = bb2VarE.getString(12)) == null) {
                string = "";
            }
            ((m7) l0Var).Ba("FinderMusicAggregationPageFollowShootingButton", 21, 0, strKa, true, strT, string, "");
        } else if (this.f258446e.e(context)) {
            return;
        }
        ((j0) n0.c(j0.class)).ae(context, b(i16, bb2VarE, strA));
    }

    public final void k() {
        q52.h hVar = this.f258446e;
        FinderVideoViewForTopic finderVideoViewForTopic = hVar.f333215h;
        if (finderVideoViewForTopic != null) {
            finderVideoViewForTopic.stop();
        }
        hVar.f333215h = null;
        v.B(hVar.f333217j);
        y64.b bVar = this.f258449h;
        if (bVar != null) {
            ((y64.v) bVar).f432482y = null;
        }
        if (bVar != null) {
            ((y64.v) bVar).P();
        }
        this.f258449h = null;
    }

    public final void l() {
        jb2 jb2Var = this.f258442a;
        this.f258446e.d(jb2Var != null ? (bb2) jb2Var.getCustom(3) : null);
    }
}
