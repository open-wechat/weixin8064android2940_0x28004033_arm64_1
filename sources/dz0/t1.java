package dz0;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f217383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f217385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d2 f217386g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(long j16, long j17, Context context, d2 d2Var) {
        super(1);
        this.f217383d = j16;
        this.f217384e = j17;
        this.f217385f = context;
        this.f217386g = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String nickname = (String) obj;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "jumpAtProfileUIOfAtContact nickname:".concat(nickname), null);
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            String strT = ah0.v.t(this.f217383d);
            String strT2 = ah0.v.t(this.f217384e);
            Context context = this.f217385f;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            jz jzVar = (jz) zVar.a((AppCompatActivity) context).e(jz.class);
            d2 d2Var = this.f217386g;
            Context context2 = this.f217385f;
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("view_id", "remind_finder_comment");
            lVarArr[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
            lVarArr[2] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
            lVarArr[3] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
            lVarArr[4] = new oh5.l("comment_id", strT2);
            lVarArr[5] = new oh5.l("feed_id", strT);
            Map mapK = ph5.c1.k(lVarArr);
            lf0.g gVar = new lf0.g();
            gVar.o("entry_mode", 2);
            gVar.h("remind_comment_feedid", strT);
            gVar.h("remind_commentid", strT2);
            d2Var.sb(context2, nickname, null, true, mapK, gVar);
        }
        return oh5.f0.f319900a;
    }
}
