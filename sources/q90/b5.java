package q90;

import android.content.Context;
import android.content.Intent;
import android.os.Vibrator;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.i9;
import dz0.w6;
import java.math.BigInteger;
import pp2.y9;
import wq4.l94;
import wq4.o15;
import wq4.r50;
import wq4.um2;

@cv4.b
/* loaded from: classes4.dex */
public class b5 extends bv4.w implements r90.t4 {
    public String aa() {
        SnsMethodCalculate.markStartTimeMs("checkSnsPostSessionId", "com.tencent.mm.feature.sns.SnsUtilService");
        String strL = pw3.x0.l();
        SnsMethodCalculate.markEndTimeMs("checkSnsPostSessionId", "com.tencent.mm.feature.sns.SnsUtilService");
        return strL;
    }

    public String da(String str) {
        SnsMethodCalculate.markStartTimeMs("getLocalid", "com.tencent.mm.feature.sns.SnsUtilService");
        SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", new BigInteger(str).longValue()));
        if (snsInfoA != null) {
            String localid = snsInfoA.getLocalid();
            SnsMethodCalculate.markEndTimeMs("getLocalid", "com.tencent.mm.feature.sns.SnsUtilService");
            return localid;
        }
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUtilService", "getLocalid, snsid = %s", str);
        SnsMethodCalculate.markEndTimeMs("getLocalid", "com.tencent.mm.feature.sns.SnsUtilService");
        return null;
    }

    public String fa(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAuthor", "com.tencent.mm.feature.sns.SnsUtilService");
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsAuthor", "com.tencent.mm.feature.sns.SnsUtilService");
            return "";
        }
        String str2 = snsInfoJ1.field_userName;
        SnsMethodCalculate.markEndTimeMs("getSnsAuthor", "com.tencent.mm.feature.sns.SnsUtilService");
        return str2;
    }

    public String ga(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsPublishId", "com.tencent.mm.feature.sns.SnsUtilService");
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsPublishId", "com.tencent.mm.feature.sns.SnsUtilService");
            return "";
        }
        Vibrator vibrator = pw3.x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("makeSnsPublishId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "sns_" + pw3.x0.t0(snsInfoJ1.field_snsId);
        SnsMethodCalculate.markEndTimeMs("makeSnsPublishId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        SnsMethodCalculate.markEndTimeMs("getSnsPublishId", "com.tencent.mm.feature.sns.SnsUtilService");
        return str2;
    }

    public void ma(Context context, TimeLineObject timeLineObject) {
        String str;
        String str2;
        l94 l94Var;
        um2 um2Var;
        um2 um2Var2;
        SnsMethodCalculate.markStartTimeMs("gotoFinderShareFeedPage", "com.tencent.mm.feature.sns.SnsUtilService");
        if (!i9.MomentChannels.k(context, null)) {
            SnsMethodCalculate.markEndTimeMs("gotoFinderShareFeedPage", "com.tencent.mm.feature.sns.SnsUtilService");
            return;
        }
        r50 r50Var = timeLineObject.ContentObj;
        b32.a1 a1Var = b32.a1.f11528a;
        if (r50Var == null || (um2Var2 = r50Var.f408754o) == null) {
            str = "gotoFinderShareFeedPage";
            str2 = "com.tencent.mm.feature.sns.SnsUtilService";
            if (r50Var != null && (l94Var = r50Var.f408759t) != null) {
                long jE0 = pw3.x0.E0(l94Var.getString(0));
                if (jE0 != 0) {
                    Intent intent = new Intent();
                    intent.putExtra("report_scene", 3);
                    intent.putExtra("from_user", timeLineObject.UserName);
                    intent.putExtra("feed_object_id", jE0);
                    intent.putExtra("feed_object_nonceId", timeLineObject.ContentObj.f408759t.getString(7));
                    intent.putExtra("business_type", 1);
                    intent.putExtra("key_from_user_name", timeLineObject.UserName);
                    intent.putExtra("key_ec_source", timeLineObject.ContentObj.f408754o.getString(24));
                    intent.putExtra("tab_type", 5);
                    intent.putExtra("KEY_FINDER_SNS_ID", da(timeLineObject.Id));
                    intent.putExtra("KEY_FINDER_SHARE_SUC_TIME", timeLineObject.CreateTime);
                    intent.putExtra("key_finder_teen_mode_check", ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                    intent.putExtra("key_finder_teen_mode_scene", 3);
                    intent.putExtra("key_finder_teen_mode_user_name", timeLineObject.ContentObj.f408759t.getString(2));
                    intent.putExtra("key_finder_teen_mode_user_id", timeLineObject.ContentObj.f408759t.getString(1));
                    wi2.o oVar = (wi2.o) ((y9) bv4.n0.c(y9.class));
                    if (oVar.aa() && oVar.da() && (um2Var = timeLineObject.ContentObj.f408754o) != null) {
                        intent.putExtra("KEY_OBJECT_ID", ah0.v.Y(um2Var.getString(0)));
                        intent.putExtra("KEY_OBJECT_NONCE_ID", timeLineObject.ContentObj.f408754o.getString(8));
                        intent.putExtra("FROM_SCENE_KEY", 6);
                        intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
                        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 20, intent);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        a1Var.y(context, intent);
                    } else {
                        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 53, intent);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        a1Var.w(context, intent, false);
                    }
                }
            }
        } else {
            long jE02 = pw3.x0.E0(um2Var2.getString(0));
            str = "gotoFinderShareFeedPage";
            str2 = "com.tencent.mm.feature.sns.SnsUtilService";
            long j16 = timeLineObject.ContentObj.f408754o.getLong(9);
            if (jE02 != 0 || j16 != 0) {
                Intent intent2 = new Intent();
                intent2.putExtra("report_scene", 3);
                intent2.putExtra("from_user", timeLineObject.UserName);
                intent2.putExtra("feed_object_id", jE02);
                intent2.putExtra("feed_object_nonceId", timeLineObject.ContentObj.f408754o.getString(8));
                intent2.putExtra("business_type", 0);
                intent2.putExtra("finder_user_name", timeLineObject.ContentObj.f408754o.getString(1));
                intent2.putExtra("key_from_user_name", timeLineObject.UserName);
                intent2.putExtra("key_ec_source", timeLineObject.ContentObj.f408754o.getString(24));
                intent2.putExtra("tab_type", 5);
                intent2.putExtra("feed_local_id", j16);
                intent2.putExtra("KEY_FINDER_SNS_ID", da(timeLineObject.Id));
                intent2.putExtra("KEY_FINDER_SHARE_SUC_TIME", timeLineObject.CreateTime);
                intent2.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(rw.x(timeLineObject.ContentObj.f408754o), null, null));
                intent2.putExtra("KEY_FINDER_FORWARD_SOURCE", timeLineObject.ContentObj.f408754o.getString(22));
                intent2.putExtra("key_finder_teen_mode_check", ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                intent2.putExtra("key_finder_teen_mode_scene", 3);
                intent2.putExtra("key_finder_teen_mode_user_name", pw3.x0.A(timeLineObject.ContentObj.f408754o));
                intent2.putExtra("key_finder_teen_mode_user_id", timeLineObject.ContentObj.f408754o.getString(1));
                String strLc = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).lc(timeLineObject.Id, timeLineObject.CreateTime);
                o15 o15Var = new o15();
                o15Var.set(0, Long.valueOf(jE02));
                ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zb(intent2, strLc, o15Var);
                ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zb(intent2, strLc, o15Var);
                if (jE02 == 0 && j16 != 0) {
                    intent2.putExtra("key_posting_scene", true);
                }
                if ((timeLineObject.ContentObj.f408754o.getInteger(25) & 4) > 0) {
                    intent2.putExtra("member_username", timeLineObject.ContentObj.f408754o.getString(1));
                }
                intent2.putExtra("key_source_comment_scene", timeLineObject.ContentObj.f408754o.getInteger(29));
                wi2.o oVar2 = (wi2.o) ((y9) bv4.n0.c(y9.class));
                if (oVar2.aa() && oVar2.da()) {
                    intent2.putExtra("KEY_OBJECT_ID", ah0.v.Y(timeLineObject.ContentObj.f408754o.getString(0)));
                    intent2.putExtra("KEY_OBJECT_NONCE_ID", timeLineObject.ContentObj.f408754o.getString(8));
                    intent2.putExtra("FROM_SCENE_KEY", 6);
                    intent2.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
                    ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 20, intent2);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    a1Var.y(context, intent2);
                } else {
                    ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 38, intent2);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    a1Var.w(context, intent2, true);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
