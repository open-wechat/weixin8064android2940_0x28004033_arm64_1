package i22;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import ph5.c1;
import wq4.al2;
import wq4.bb2;
import wq4.jb2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class s implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266337a;

    public s(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266337a = finderMusicTopicHeaderUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        String string3;
        jb2 jb2Var;
        String string4;
        jb2 jb2Var2;
        bb2 bb2Var;
        jb2 jb2Var3;
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266337a;
        AppCompatActivity context = finderMusicTopicHeaderUIC.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[10];
        String str2 = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(2)) == null) {
            string2 = "";
        }
        lVarArr[1] = new oh5.l("finder_tab_context_id", string2);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        Intent intent = finderMusicTopicHeaderUIC.getContext().getIntent();
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(intent != null ? intent.getLongExtra("key_feed_id", 0L) : 0L));
        vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC.f11289d;
        lVarArr[4] = new oh5.l("topicid", (vr2Var == null || (jb2Var3 = (jb2) vr2Var.getCustom(19)) == null) ? 0L : ah0.v.t(jb2Var3.getLong(0)));
        vr2 vr2Var2 = (vr2) finderMusicTopicHeaderUIC.f11289d;
        if (vr2Var2 == null || (jb2Var2 = (jb2) vr2Var2.getCustom(19)) == null || (bb2Var = (bb2) jb2Var2.getCustom(3)) == null || (string3 = bb2Var.getString(12)) == null) {
            string3 = "";
        }
        lVarArr[5] = new oh5.l("songid", string3);
        vr2 vr2Var3 = (vr2) finderMusicTopicHeaderUIC.f11289d;
        if (vr2Var3 != null && (jb2Var = (jb2) vr2Var3.getCustom(19)) != null && (string4 = jb2Var.getString(15)) != null) {
            str2 = string4;
        }
        lVarArr[6] = new oh5.l("audioId", str2);
        lVarArr[7] = new oh5.l("like_status", Integer.valueOf(1 ^ (finderMusicTopicHeaderUIC.f96052h ? 1 : 0)));
        lVarArr[8] = new oh5.l("docid", finderMusicTopicHeaderUIC.M3());
        Intent intent2 = finderMusicTopicHeaderUIC.getContext().getIntent();
        lVarArr[9] = new oh5.l("source_position", Integer.valueOf(intent2 != null ? intent2.getIntExtra("key_source_postion", 0) : 0));
        return c1.j(lVarArr);
    }
}
