package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.CommentItemClickStruct;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import pp2.j9;
import pp2.k9;
import wq4.al2;
import wq4.et0;

/* loaded from: classes2.dex */
public final class r extends UIComponent {

    /* renamed from: d */
    public final HashMap f230573d;

    /* renamed from: e */
    public int f230574e;

    /* renamed from: f */
    public boolean f230575f;

    /* renamed from: g */
    public boolean f230576g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f230573d = new HashMap();
        this.f230575f = true;
        ph5.c0.i(".ui.AppBrandPluginUI", ".launching.AppBrandLaunchProxyUI", ".ui.SnsAdNativeLandingPagesPreviewUI");
    }

    public final void B3(c75.s0 holder, al2 al2Var, sf2.y0 comment, int i16) {
        String string;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(comment, "comment");
        et0 advertisement_info = comment.f355659d.D0().getAdvertisement_info();
        if (advertisement_info == null || (string = advertisement_info.getString(3)) == null) {
            string = "";
        }
        j9 j9Var = (j9) bv4.n0.c(j9.class);
        String string2 = al2Var != null ? al2Var.getString(0) : null;
        String string3 = al2Var != null ? al2Var.getString(1) : null;
        String string4 = al2Var != null ? al2Var.getString(2) : null;
        int integer = al2Var != null ? al2Var.getInteger(5) : 0;
        long j16 = comment.f355659d.field_feedId;
        int i17 = this.f230574e;
        int adapterPosition = holder.getAdapterPosition();
        f3 f3Var = (f3) j9Var;
        f3Var.getClass();
        String report_json = comment.f355659d.D0().getReport_json();
        CommentItemClickStruct commentItemClickStruct = new CommentItemClickStruct();
        if (string2 == null) {
            string2 = "";
        }
        commentItemClickStruct.f52994d = commentItemClickStruct.b("SessionId", string2, true);
        if (string3 == null) {
            string3 = "";
        }
        commentItemClickStruct.f52995e = commentItemClickStruct.b("ContextId", string3, true);
        if (string4 == null) {
            string4 = "";
        }
        commentItemClickStruct.f52996f = commentItemClickStruct.b("ClickTabContextId", string4, true);
        commentItemClickStruct.f52997g = integer;
        commentItemClickStruct.f52998h = commentItemClickStruct.b("feedid", ah0.v.t(j16), true);
        commentItemClickStruct.f53001k = f3Var.Ce(i17);
        commentItemClickStruct.f53002l = commentItemClickStruct.b("reportJson", report_json != null ? wk5.i0.r(report_json, ",", ";", false) : null, true);
        long j17 = adapterPosition - 1;
        if (j17 < 0) {
            j17 = 0;
        }
        commentItemClickStruct.f53003m = j17;
        commentItemClickStruct.f53004n = i16;
        commentItemClickStruct.f53005o = commentItemClickStruct.b("ad_report_data", wk5.i0.r(string, ",", ";", false), true);
        int iH = comment.h();
        if (iH == 1 || iH == 5) {
            commentItemClickStruct.f52999i = commentItemClickStruct.b("rootCommentid", ah0.v.t(comment.f355659d.y0()), true);
            commentItemClickStruct.f53000j = commentItemClickStruct.b("subCommentid", "", true);
        } else {
            if (iH != 2) {
                return;
            }
            commentItemClickStruct.f52999i = commentItemClickStruct.b("rootCommentid", ah0.v.t(comment.f355659d.d1()), true);
            commentItemClickStruct.f53000j = commentItemClickStruct.b("subCommentid", ah0.v.t(comment.f355659d.y0()), true);
        }
        commentItemClickStruct.k();
        f3Var.Dg(commentItemClickStruct);
    }

    public final lf0.g C3(sf2.y0 y0Var) {
        FinderJumpInfo finderJumpInfo;
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        String ext_info = (advertisement_info == null || (finderJumpInfo = (FinderJumpInfo) advertisement_info.getCustom(0)) == null) ? null : finderJumpInfo.getExt_info();
        if (x8.K0(ext_info) || kotlin.jvm.internal.o.b("{}", ext_info)) {
            return new lf0.g();
        }
        kotlin.jvm.internal.o.d(ext_info);
        return new lf0.g(ext_info);
    }

    public final void D3(c75.s0 holder, sf2.y0 comment, boolean z16, int i16) {
        String string;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(comment, "comment");
        if (comment.f355659d.f1()) {
            ld0 ld0Var = comment.f355659d;
            long j16 = ld0Var.field_feedId;
            long jY0 = ld0Var.y0();
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
            int integer = al2VarJ3.getInteger(5);
            et0 advertisement_info = comment.f355659d.D0().getAdvertisement_info();
            if (advertisement_info == null || (string = advertisement_info.getString(4)) == null) {
                string = "";
            }
            String str = string;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "onClick commentId=" + jY0, null);
            bv4.m mVarC = bv4.n0.c(j9.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            j9.k1((j9) mVarC, j16, integer, jY0, false, true, i16, C3(comment), str, 0, 0, 0, 0, z16, 3840, null);
            B3(holder, al2VarJ3, comment, 3);
        }
    }

    public final void E3(long j16, sf2.y0 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        if (comment.f355659d.f1()) {
            long jY0 = comment.f355659d.y0();
            q qVarK3 = K3(j16, jY0);
            qVarK3.f230559c++;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "onReplay commentId=" + jY0 + " playCount=" + qVarK3.f230559c, null);
        }
    }

    public final void F3(Context context, sf2.y0 comment, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(comment, "comment");
        if (comment.f355659d.f1()) {
            if (this.f230576g) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "onStartExpose return because starting half screen activity", null);
                this.f230576g = false;
                return;
            }
            ld0 ld0Var = comment.f355659d;
            long j16 = ld0Var.field_feedId;
            long jY0 = ld0Var.y0();
            et0 advertisement_info = comment.f355659d.D0().getAdvertisement_info();
            if (advertisement_info == null || (string = advertisement_info.getString(4)) == null) {
                string = "";
            }
            String str = string;
            K3(j16, jY0).f230557a = System.currentTimeMillis();
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            int integer = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3().getInteger(5);
            StringBuilder sb6 = new StringBuilder("onStartExpose commentId=");
            sb6.append(jY0);
            sb6.append(", aid=");
            et0 advertisement_info2 = comment.f355659d.D0().getAdvertisement_info();
            sb6.append(advertisement_info2 != null ? Long.valueOf(advertisement_info2.getLong(1)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", sb6.toString(), null);
            bv4.m mVarC = bv4.n0.c(j9.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            j9.k1((j9) mVarC, j16, integer, jY0, false, false, 0, C3(comment), str, 0, 0, 0, 0, z16, 3840, null);
        }
    }

    public final void G3(long j16, sf2.y0 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        if (comment.f355659d.f1()) {
            long jY0 = comment.f355659d.y0();
            q qVarK3 = K3(j16, jY0);
            qVarK3.f230558b = System.currentTimeMillis();
            qVarK3.f230559c++;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "onStartPlay commentId=" + jY0 + " startPlayTimeMs=" + qVarK3.f230558b + " playCount=" + qVarK3.f230559c, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3(android.content.Context r23, sf2.y0 r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.r.I3(android.content.Context, sf2.y0, boolean):void");
    }

    public final void J3(long j16, sf2.y0 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        if (comment.f355659d.f1()) {
            long jY0 = comment.f355659d.y0();
            q qVarK3 = K3(j16, jY0);
            if (qVarK3.f230558b > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - qVarK3.f230558b;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "onStopPlay stats.historyPlayTimeMs=" + qVarK3.f230561e + " timeDiff=" + jCurrentTimeMillis, null);
                qVarK3.f230561e = qVarK3.f230561e + jCurrentTimeMillis;
                qVarK3.f230558b = 0L;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "onStopPlay commentId=" + jY0, null);
        }
    }

    public final q K3(long j16, long j17) {
        HashMap map = this.f230573d;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('#');
        sb6.append(j17);
        String string = sb6.toString();
        Object qVar = map.get(string);
        if (qVar == null) {
            qVar = new q(0L, 0L, 0, 0L, 0L, 31, null);
            map.put(string, qVar);
        }
        return (q) qVar;
    }

    public final void L3(long j16, sf2.y0 comment, long j17) {
        kotlin.jvm.internal.o.g(comment, "comment");
        if (comment.f355659d.f1()) {
            long jY0 = comment.f355659d.y0();
            K3(j16, jY0).f230560d = j17;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdReportMgr", "updateVideoDuration commentId=" + jY0 + " duration=" + j17, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f230575f = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f230575f = true;
    }
}
