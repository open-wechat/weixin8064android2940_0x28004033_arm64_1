package i22;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.music.fragment.FinderMusicTopicFragment;
import com.tencent.mm.plugin.finder.activity.music.ui.FinderMusicTopicUI;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bb2;
import wq4.jb2;
import wq4.kb2;
import wq4.sh4;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class k0 extends FinderActivityTabUIC {
    public long F;
    public int G;
    public String H;
    public FinderMusicTopicFragment I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        kc.c();
        this.H = "";
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public c22.b C4() {
        long longExtra = getIntent().getLongExtra("key_activity_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_encrypted_topic_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        long longExtra2 = getIntent().getLongExtra("key_feed_id", 0L);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_topic_info_pass_buff");
        return new c22.b(longExtra, str, Long.valueOf(longExtra2), byteArrayExtra != null ? com.tencent.mm.protobuf.g.b(byteArrayExtra) : null, Integer.valueOf(longExtra == 0 ? 1 : 0), null, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public boolean K4(vr2 topicInfo) {
        String string;
        String string2;
        jb2 jb2Var;
        bb2 bb2Var;
        jb2 jb2Var2;
        jb2 jb2Var3;
        bb2 bb2Var2;
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        jb2 jb2Var4 = (jb2) topicInfo.getCustom(19);
        if (jb2Var4 == null) {
            return false;
        }
        a3();
        kb2 kb2Var = (kb2) jb2Var4.getCustom(6);
        if (kb2Var == null) {
            return false;
        }
        long j16 = jb2Var4.getLong(0);
        LinkedList list = kb2Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getList(...)");
        int i16 = 1;
        boolean z16 = !x8.K0("");
        vr2 vr2Var = (vr2) this.f11280w;
        int i17 = 3;
        String string3 = (vr2Var == null || (jb2Var3 = (jb2) vr2Var.getCustom(19)) == null || (bb2Var2 = (bb2) jb2Var3.getCustom(3)) == null) ? null : bb2Var2.getString(12);
        if (string3 == null) {
            string3 = "";
        }
        this.H = string3;
        getIntent().putExtra("key_song_id", this.H);
        Intent intent = getIntent();
        vr2 vr2Var2 = (vr2) this.f11280w;
        if (vr2Var2 == null || (jb2Var2 = (jb2) vr2Var2.getCustom(19)) == null || (string = jb2Var2.getString(15)) == null) {
            string = "";
        }
        intent.putExtra("key_audio_id", string);
        Intent intent2 = getIntent();
        vr2 vr2Var3 = (vr2) this.f11280w;
        if (vr2Var3 == null || (jb2Var = (jb2) vr2Var3.getCustom(19)) == null || (bb2Var = (bb2) jb2Var.getCustom(3)) == null || (string2 = bb2Var.getString(0)) == null) {
            string2 = "";
        }
        intent2.putExtra("key_doc_id", string2);
        Intent intent3 = getContext().getIntent();
        long longExtra = intent3 != null ? intent3.getLongExtra("key_feed_id", 0L) : 0L;
        L4();
        int i18 = 0;
        for (Object obj : list) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            sh4 sh4Var = (sh4) obj;
            FinderMusicTopicFragment finderMusicTopicFragment = new FinderMusicTopicFragment();
            finderMusicTopicFragment.f121580p = sh4Var.getInteger(i16) - i16;
            finderMusicTopicFragment.f121581q = sh4Var.getString(0);
            finderMusicTopicFragment.f96045u = j16;
            String string4 = sh4Var.getString(0);
            if (string4 == null) {
                string4 = "";
            }
            finderMusicTopicFragment.f96046v = string4;
            getIntent().putExtra("key_ref_object_id", longExtra);
            getIntent().putExtra("key_feed_ref_id", longExtra);
            int integer = sh4Var.getInteger(i16);
            if (integer == i16) {
                getIntent().putExtra("key_latest_index", i18);
            } else if (integer == i17) {
                this.I = finderMusicTopicFragment;
            }
            String string5 = sh4Var.getString(0);
            long j17 = longExtra;
            int i26 = i17;
            FinderTabUIC.E3(this, new a22.a(-1, string5 == null ? "" : string5, z16, 15, 0, 16, null), finderMusicTopicFragment, false, 4, null);
            String string6 = sh4Var.getString(0);
            b22.l.u4(this, string6 == null ? "" : string6, sh4Var.getInteger(1), 0, 4, null);
            i17 = i26;
            i16 = 1;
            longExtra = j17;
            i18 = i19;
        }
        boolean z17 = i16;
        f4();
        return z17;
    }

    public final void L4() {
        String string;
        jb2 jb2Var;
        bb2 bb2Var;
        String string2;
        jb2 jb2Var2;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        gu guVar = (gu) zVar.a((AppCompatActivity) context).a(gu.class);
        guVar.C3("activityid", ah0.v.t(this.F));
        guVar.B3("src_type", this.G);
        guVar.C3("songid", this.H);
        vr2 vr2Var = (vr2) this.f11280w;
        String str = "";
        if (vr2Var == null || (jb2Var2 = (jb2) vr2Var.getCustom(19)) == null || (string = jb2Var2.getString(15)) == null) {
            string = "";
        }
        guVar.C3("audioId", string);
        vr2 vr2Var2 = (vr2) this.f11280w;
        if (vr2Var2 != null && (jb2Var = (jb2) vr2Var2.getCustom(19)) != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null && (string2 = bb2Var.getString(0)) != null) {
            str = string2;
        }
        guVar.C3("docid", str);
        Intent intent = guVar.getContext().getIntent();
        guVar.C3("source_feedid", ah0.v.t(intent != null ? intent.getLongExtra("key_feed_id", 0L) : 0L));
        Intent intent2 = guVar.getContext().getIntent();
        guVar.B3("source_position", intent2 != null ? intent2.getIntExtra("key_source_postion", 0) : 0);
        AppCompatActivity activity = guVar.getActivity();
        FinderMusicTopicUI finderMusicTopicUI = activity instanceof FinderMusicTopicUI ? (FinderMusicTopicUI) activity : null;
        guVar.B3("expose_count", finderMusicTopicUI != null ? finderMusicTopicUI.f96049t : 0);
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l
    public int k4() {
        return R.layout.b4e;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l
    public boolean o4(int i16) {
        return i16 == -4081 || i16 == -4080;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l, com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        this.F = getIntent().getLongExtra("key_activity_id", 0L);
        this.G = getIntent().getIntExtra("key_source_type", 0);
        L4();
    }

    @Override // b22.l, b22.p
    public String r1() {
        return "";
    }

    @Override // b22.l
    public void t4(String tabName, int i16, int i17) throws JSONException {
        String string;
        jb2 jb2Var;
        kotlin.jvm.internal.o.g(tabName, "tabName");
        j22.a aVar = j22.a.f276204a;
        Activity context = getContext();
        vr2 vr2Var = (vr2) this.f11280w;
        jb2 jb2Var2 = vr2Var != null ? (jb2) vr2Var.getCustom(19) : null;
        JSONObject jSONObject = new JSONObject();
        byte[] bytes = tabName.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        jSONObject.put("tab_name", Base64.encodeToString(bytes, 2));
        vr2 vr2Var2 = (vr2) this.f11280w;
        if (vr2Var2 == null || (jb2Var = (jb2) vr2Var2.getCustom(19)) == null || (string = jb2Var.getString(15)) == null) {
            string = "";
        }
        jSONObject.put("audioId", string);
        j22.a.a(aVar, context, "music_profile_video_tab", i17, 0, jb2Var2, jSONObject, 8, null);
    }
}
