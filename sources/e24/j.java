package e24;

import ah0.v;
import android.database.Cursor;
import android.text.format.DateFormat;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.s7;
import ht4.e0;
import java.util.ArrayList;
import java.util.regex.Pattern;
import nt0.kc;
import wq4.l26;
import wq4.o16;
import wq4.r95;
import wq4.y16;

/* loaded from: classes4.dex */
public final class j extends s7 {
    public static final e0 M = s7.initAutoDBInfo(j.class);
    public static final String N = "rowid";
    public static final String P = "serverStoryNameIndex";
    public static final String Q = "serverStoryNameTimeIndex";
    public static final String R = "serverStoryUsernameCreateTimeIndex";
    public int L;

    public j() {
        new ArrayList();
        new ArrayList();
    }

    public final boolean D0() {
        return v.y(this.field_itemStoryFlag, 8);
    }

    public final y16 E0() {
        y16 y16Var = new y16();
        if (this.field_postBuf == null) {
            return y16Var;
        }
        try {
            com.tencent.mm.protobuf.f from = new y16().parseFrom(this.field_postBuf);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryMediaPostInfo");
            return (y16) from;
        } catch (Exception unused) {
            m2.e("MicroMsg.StoryInfo", "error get StoryMediaPostInfo " + this.field_storyID, null);
            return new y16();
        }
    }

    public final boolean F0() {
        return v.y(this.field_localFlag, 16);
    }

    public final l26 G0() {
        if (this.field_content == null) {
            l26 l26Var = new l26();
            o16 o16Var = new o16();
            r95 r95Var = new r95();
            r95Var.f408896e = 0.0f;
            r95Var.f408895d = 0.0f;
            l26Var.f403695g = r95Var;
            l26Var.f403696h = o16Var;
            l26Var.f403692d = "";
            l26Var.f403694f = 0;
            return l26Var;
        }
        try {
            com.tencent.mm.protobuf.f from = new l26().parseFrom(this.field_content);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryTimelineObject");
            return (l26) from;
        } catch (Exception unused) {
            m2.e("MicroMsg.StoryInfo", "error get storyinfo timeline!", null);
            l26 l26Var2 = new l26();
            o16 o16Var2 = new o16();
            r95 r95Var2 = new r95();
            r95Var2.f408896e = 0.0f;
            r95Var2.f408895d = 0.0f;
            l26Var2.f403695g = r95Var2;
            l26Var2.f403696h = o16Var2;
            l26Var2.f403692d = "";
            l26Var2.f403694f = 0;
            return l26Var2;
        }
    }

    public final boolean I0() {
        int i16 = this.field_createTime;
        int iE = kc.e();
        v14.n.f377868a.a();
        return i16 <= iE - 86400;
    }

    public final void J0(int i16) {
        int i17 = this.field_itemStoryFlag;
        Pattern pattern = v.f3296a;
        this.field_itemStoryFlag = (~i16) & i17;
    }

    public final boolean K0(l26 contentObj) {
        kotlin.jvm.internal.o.g(contentObj, "contentObj");
        try {
            this.field_content = contentObj.toByteArray();
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.StoryInfo", e16, "", new Object[0]);
            return false;
        }
    }

    public final void L0(boolean z16) {
        int i16;
        if (z16) {
            int i17 = this.field_localFlag;
            Pattern pattern = v.f3296a;
            i16 = i17 | 16;
        } else {
            int i18 = this.field_localFlag;
            Pattern pattern2 = v.f3296a;
            i16 = i18 & (-17);
        }
        this.field_localFlag = i16;
    }

    public final void O0(l26 timeline) {
        kotlin.jvm.internal.o.g(timeline, "timeline");
        try {
            this.field_content = timeline.toByteArray();
        } catch (Exception e16) {
            m2.n("MicroMsg.StoryInfo", e16, "", new Object[0]);
        }
    }

    @Override // gl.s7, ht4.f0
    public void convertFrom(Cursor cu5) {
        int i16;
        kotlin.jvm.internal.o.g(cu5, "cu");
        super.convertFrom(cu5);
        u14.a aVar = u14.b.f368961a;
        try {
            i16 = Integer.parseInt(DateFormat.format(a3.f181960a.getString(R.string.jld), this.field_createTime * 1000).toString());
        } catch (NumberFormatException e16) {
            u14.a aVar2 = u14.b.f368961a;
            m2.n("MicroMsg.StoryTimeUtil", e16, "NumberFormatException", new Object[0]);
            i16 = 0;
        }
        this.L = i16;
    }

    @Override // gl.s7, ht4.f0
    public e0 getDBInfo() {
        e0 info = M;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public final void y0(int i16) {
        int i17 = this.field_itemStoryFlag;
        Pattern pattern = v.f3296a;
        this.field_itemStoryFlag = i16 | i17;
    }
}
