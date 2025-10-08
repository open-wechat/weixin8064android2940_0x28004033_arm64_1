package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Base64;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oc;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tc;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.al2;
import wq4.e71;
import wq4.ei;
import wq4.fc2;
import wq4.go2;
import wq4.ir0;
import wq4.jp1;
import wq4.kw5;
import wq4.mj;
import wq4.n85;
import wq4.nm2;
import wq4.nr0;
import wq4.om2;
import wq4.po0;
import wq4.qm2;
import wq4.rm2;
import wq4.s12;
import wq4.sm2;
import wq4.u06;
import wq4.um2;
import wq4.vm2;
import wq4.vp3;
import wq4.wm2;
import wq4.yq4;
import wq4.z04;
import wq4.zc2;
import wq4.zd2;
import wq4.zj4;

/* loaded from: classes9.dex */
public final class r7 {

    /* renamed from: a */
    public static final r7 f97042a = new r7();

    /* renamed from: b */
    public static int f97043b;

    public static /* synthetic */ void D(r7 r7Var, AppCompatActivity appCompatActivity, FinderItem finderItem, Bundle bundle, int i16, di5.l lVar, int i17, Object obj) {
        Bundle bundle2 = (i17 & 4) != 0 ? null : bundle;
        if ((i17 & 8) != 0) {
            i16 = 1;
        }
        r7Var.C(appCompatActivity, finderItem, bundle2, i16, (i17 & 16) != 0 ? null : lVar);
    }

    public static /* synthetic */ void G(r7 r7Var, AppCompatActivity appCompatActivity, BaseFinderFeed baseFinderFeed, Bundle bundle, int i16, int i17, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ((i18 & 8) != 0) {
            i16 = 2;
        }
        int i19 = i16;
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        r7Var.F(appCompatActivity, baseFinderFeed, bundle2, i19, i17);
    }

    public static /* synthetic */ void I(r7 r7Var, AppCompatActivity appCompatActivity, BaseFinderFeed baseFinderFeed, Bundle bundle, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            bundle = null;
        }
        if ((i17 & 8) != 0) {
            i16 = 2;
        }
        r7Var.H(appCompatActivity, baseFinderFeed, bundle, i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void K(r7 r7Var, MMActivity context, String str, int i16, long j16, String str2, String str3, a72 a72Var, int i17, String str4, po0 po0Var, Boolean bool, z04 z04Var, int i18, Object obj) {
        int i19;
        pp2.e eVar;
        long longExtra;
        String str5 = (i18 & 256) != 0 ? null : str4;
        po0 po0Var2 = (i18 & 512) != 0 ? null : po0Var;
        Boolean bool2 = (i18 & 1024) != 0 ? Boolean.FALSE : bool;
        z04 z04Var2 = (i18 & 2048) != 0 ? null : z04Var;
        r7Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        rn0.q qVar = new rn0.q();
        r7 r7Var2 = f97042a;
        if (i16 != 7) {
            if (i16 == 15) {
                i19 = 7;
                Intent intent = context.getIntent();
                longExtra = intent != null ? intent.getLongExtra("key_feed_id", 0L) : 0L;
                if (kotlin.jvm.internal.o.b(bool2, Boolean.TRUE)) {
                    qVar.A2 = 5;
                } else {
                    qVar.A2 = 4;
                }
                pp2.e eVar2 = new pp2.e();
                eVar2.f329422b = m(r7Var2, str, i16, str2, str3, a72Var, str5, po0Var2, Long.valueOf(longExtra), null, 256, null);
                eVar = eVar2;
            } else if (i16 != 18) {
                pp2.n nVar = new pp2.n();
                i19 = 7;
                nVar.f329516b = m(r7Var2, str, i16, str2, str3, a72Var, str5, null, null, null, 384, null);
                eVar = nVar;
            } else {
                i19 = 7;
                qVar.A2 = 6;
                Intent intent2 = context.getIntent();
                longExtra = intent2 != null ? intent2.getLongExtra("key_feed_id", 0L) : 0L;
                pp2.e eVar3 = new pp2.e();
                eVar3.f329422b = r7Var2.l(str, i16, str2, str3, a72Var, str5, null, Long.valueOf(longExtra), z04Var2);
                eVar = eVar3;
            }
        } else {
            i19 = 7;
            qVar.A2 = 3;
            pp2.e eVar4 = new pp2.e();
            eVar4.f329422b = m(r7Var2, str, i16, str2, str3, a72Var, str5, po0Var2, null, null, 384, null);
            eVar = eVar4;
        }
        qVar.f(eVar);
        qVar.f347435i = i16 != 4 ? (i16 == i19 || i16 == 15 || i16 == 18) ? 75 : 59 : 72;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        Intent intent3 = new Intent();
        intent3.putExtra("Retr_Msg_Type", i16 != 4 ? i16 != i19 ? i16 != 15 ? i16 != 18 ? 21 : 39 : 32 : 27 : 25);
        intent3.putExtra("Multi_Retr", true);
        intent3.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent3.putExtra("Retr_go_to_chattingUI", false);
        intent3.putExtra("Retr_show_success_tips", true);
        oq4.l.w(context, ".ui.transmit.MsgRetransmitUI", intent3, 1001, new h7(str, i16, j16, po0Var2, context, i17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void L(r7 r7Var, MMActivity context, String str, int i16, long j16, String str2, String str3, a72 a72Var, int i17, String str4, po0 po0Var, Boolean bool, z04 z04Var, int i18, Object obj) {
        tv0.e eVar;
        String str5 = (i18 & 256) != 0 ? null : str4;
        po0 po0Var2 = (i18 & 512) != 0 ? null : po0Var;
        Boolean bool2 = (i18 & 1024) != 0 ? Boolean.FALSE : bool;
        z04 z04Var2 = (i18 & 2048) != 0 ? null : z04Var;
        r7Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share topic " + str + " to sns", null);
        Intent intent = new Intent();
        wm2 wm2VarM = m(r7Var, str, i16, str2, str3, a72Var, str5, po0Var2, null, z04Var2, 128, null);
        Intent intent2 = context.getIntent();
        wm2VarM.set(7, ah0.v.t(intent2 != null ? intent2.getLongExtra("key_feed_id", 0L) : 0L));
        int i19 = 18;
        if (i16 == 7) {
            ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("createSnsFinderShareActivity", "com.tencent.mm.feature.sns.SnsShareObjectService");
            tv0.e eVar2 = new tv0.e();
            SnsMethodCalculate.markEndTimeMs("createSnsFinderShareActivity", "com.tencent.mm.feature.sns.SnsShareObjectService");
            eVar2.f367120a = wm2VarM;
            eVar = eVar2;
        } else if (i16 == 15) {
            r90.s4 s4Var = (r90.s4) bv4.n0.c(r90.s4.class);
            boolean zB = kotlin.jvm.internal.o.b(bool2, Boolean.TRUE);
            ((q90.z4) s4Var).getClass();
            SnsMethodCalculate.markStartTimeMs("createSnsFinderShareMusicTopic", "com.tencent.mm.feature.sns.SnsShareObjectService");
            tv0.j jVar = new tv0.j();
            jVar.f367125a = zB;
            SnsMethodCalculate.markEndTimeMs("createSnsFinderShareMusicTopic", "com.tencent.mm.feature.sns.SnsShareObjectService");
            jVar.f367126b = wm2VarM;
            eVar = jVar;
        } else if (i16 != 18) {
            ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("createSnsFinderShareTopic", "com.tencent.mm.feature.sns.SnsShareObjectService");
            tv0.n nVar = new tv0.n();
            SnsMethodCalculate.markEndTimeMs("createSnsFinderShareTopic", "com.tencent.mm.feature.sns.SnsShareObjectService");
            nVar.f367130a = wm2VarM;
            eVar = nVar;
        } else {
            ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("createSnsFinderShareTemplate", "com.tencent.mm.feature.sns.SnsShareObjectService");
            tv0.m mVar = new tv0.m();
            SnsMethodCalculate.markEndTimeMs("createSnsFinderShareTemplate", "com.tencent.mm.feature.sns.SnsShareObjectService");
            mVar.f367129a = wm2VarM;
            eVar = mVar;
        }
        intent.putExtra(i16 != 7 ? i16 != 15 ? i16 != 18 ? "ksnsupload_finder_topic_xml" : "ksnsupload_finder_template_xml" : "ksnsupload_finder_music_topic_xml" : "ksnsupload_finder_activity_xml", eVar.a());
        if (i16 == 4) {
            i19 = 22;
        } else if (i16 == 7) {
            i19 = 24;
        } else if (i16 == 15) {
            i19 = 32;
        } else if (i16 == 18) {
            i19 = 41;
        }
        intent.putExtra("Ksnsupload_type", i19);
        intent.putExtra("need_result", true);
        intent.putExtra("K_music_topic_is_audio", bool2);
        oq4.l.w(context, ".plugin.sns.ui.SnsUploadUI", intent, 1002, new i7(context, i16, j16, po0Var2, str, i17));
    }

    public static void M(r7 r7Var, Context context, long j16, int i16, Object obj) throws Resources.NotFoundException {
        if ((i16 & 2) != 0) {
            j16 = 500;
        }
        r7Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.D3;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1;
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_SHARE_EDUCATION_BOTTOMSHEET_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) objM).booleanValue();
        if (!z16 || zBooleanValue) {
            return;
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        w2Var.f(R.layout.dod);
        w2Var.a();
        ((TextView) w2Var.f125232y.findViewById(R.id.c_x)).setOnClickListener(new o7(w2Var));
        oj.o0(((TextView) w2Var.f125232y.findViewById(R.id.obc)).getPaint(), 0.8f);
        oj.o0(((TextView) w2Var.f125232y.findViewById(R.id.c_x)).getPaint(), 0.8f);
        ah0.v.T(j16, new n7(context, w2Var));
    }

    public static final void a(r7 r7Var, AppCompatActivity activity, String str, String str2, FinderItem finderItem, pp2.i iVar, int i16, di5.l lVar) {
        r7Var.getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        rn0.q qVar = new rn0.q();
        boolean zIsMemberFeed = finderItem.isMemberFeed();
        int i17 = finderItem.isNativeDramaFeed() ? 129 : zIsMemberFeed ? 106 : 51;
        if (((qm2) iVar.f329481b.getCustom(30)) == null) {
            iVar.f329481b.set(30, new qm2());
        }
        qm2 qm2Var = (qm2) iVar.f329481b.getCustom(30);
        if (qm2Var != null) {
            qm2Var.set(0, Boolean.valueOf(str.length() > 0));
        }
        qVar.f(iVar);
        qVar.f347435i = i17;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", finderItem.isNativeDramaFeed() ? 42 : zIsMemberFeed ? 36 : 18);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("Retr_NeedReport", false);
        r7Var.e(activity, finderItem, intent);
        intent.putExtra("custom_send_text", str);
        intent.putExtra("Retr_MsgQuickShare", true);
        intent.putExtra("Select_Conv_User", str2);
        intent.putExtra("Retr_finder_in_stream", true);
        intent.setClassName(activity, "com.tencent.mm.ui.transmit.MsgRetransmitUI");
        MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        oc ocVarStartActivityForResult = mMFragmentActivity != null ? mMFragmentActivity.startActivityForResult(intent) : null;
        if (ocVarStartActivityForResult != null) {
            ((tc) ocVarStartActivityForResult).f196675a = new e6(finderItem, activity, i16, al2VarJ3, lVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:439:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0690  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.um2 k(com.tencent.mm.plugin.finder.assist.r7 r21, com.tencent.mm.plugin.finder.storage.FinderItem r22, boolean r23, wq4.al2 r24, int r25, java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.k(com.tencent.mm.plugin.finder.assist.r7, com.tencent.mm.plugin.finder.storage.FinderItem, boolean, wq4.al2, int, java.lang.Object):wq4.um2");
    }

    public static /* synthetic */ wm2 m(r7 r7Var, String str, int i16, String str2, String str3, a72 a72Var, String str4, po0 po0Var, Long l16, z04 z04Var, int i17, Object obj) {
        return r7Var.l(str, i16, str2, str3, a72Var, str4, po0Var, (i17 & 128) != 0 ? null : l16, (i17 & 256) != 0 ? null : z04Var);
    }

    public static void u(r7 r7Var, AppCompatActivity activity, FinderItem finderItem, Bundle bundle, int i16, boolean z16, zj4 zj4Var, di5.l lVar, di5.l lVar2, int i17, Object obj) {
        int i18 = (i17 & 8) != 0 ? 1 : i16;
        boolean z17 = (i17 & 16) != 0 ? false : z16;
        zj4 zj4Var2 = (i17 & 32) != 0 ? null : zj4Var;
        di5.l lVar3 = (i17 & 64) != 0 ? null : lVar;
        di5.l lVar4 = (i17 & 128) != 0 ? null : lVar2;
        r7Var.getClass();
        if (!j42.i0.c(finderItem.getFeedObject())) {
            String string = activity.getString(R.string.exu);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j42.a1.x(activity, string);
            if (lVar3 != null) {
                lVar3.invoke(null);
                return;
            }
            return;
        }
        boolean zIsNativeDramaFeed = finderItem.isNativeDramaFeed();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "shareToConversation, id:" + finderItem.getId() + ", pflag:" + finderItem.getFeedObject().getPermissionFlag() + " isNativeDramaFeed:" + zIsNativeDramaFeed, null);
        if (finderItem.getFeedObject().getPrivateFlag() == 1) {
            tw4.u7.f(activity, activity.getString(R.string.exy), k6.f96838a);
            if (lVar3 != null) {
                lVar3.invoke(null);
            }
            if (lVar4 != null) {
                lVar4.invoke(null);
                return;
            }
            return;
        }
        ql3.f.INSTANCE.idkeyStat(1278L, 11L, 1L, false);
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            if (lVar3 != null) {
                lVar3.invoke(null);
            }
            if (lVar4 != null) {
                lVar4.invoke(null);
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        um2 um2VarK = k(r7Var, finderItem, false, al2VarJ3, 2, null);
        um2VarK.set(28, zj4Var2);
        boolean zIsMemberFeed = finderItem.isMemberFeed();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new m6(finderItem, um2VarK, activity, z17, lVar3, lVar4, zIsNativeDramaFeed, zIsMemberFeed, i18, al2VarJ3, null), 2, null);
    }

    public static void v(r7 r7Var, MMActivity context, b32.s1 contact, Bundle bundle, int i16, Object obj) {
        r7Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contact, "contact");
        ql3.f.INSTANCE.idkeyStat(1278L, 13L, 1L, false);
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        if ((contact.field_extFlag & 1048576) > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "shareFinderContactToConversation: forbid share contact, nickname=".concat(contact.G0()), null);
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new o6(contact, context, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0155 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0218 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object A(android.content.Context r23, wq4.vi2 r24, di5.l r25, java.lang.String r26, boolean r27, boolean r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.A(android.content.Context, wq4.vi2, di5.l, java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0170 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object B(android.content.Context r20, wq4.vi2 r21, di5.l r22, java.lang.String r23, boolean r24, boolean r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.B(android.content.Context, wq4.vi2, di5.l, java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void C(AppCompatActivity context, FinderItem feedObject, Bundle bundle, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        if (feedObject.getMediaType() != 9) {
            u(this, context, feedObject, bundle, i16, false, null, null, lVar, 16, null);
            return;
        }
        if (!((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(feedObject.getLiveInfo())) {
            if (!((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ya(feedObject.getLiveInfo())) {
                y(context, feedObject, bundle, i16, 63, 23, lVar);
                return;
            }
        }
        y(context, feedObject, bundle, i16, 88, 31, lVar);
    }

    public final void E(FinderItem feedObject) {
        String sessionBuffer;
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        LinkedList linkedList = new LinkedList();
        u06 u06Var = new u06();
        u06Var.set(0, Long.valueOf(feedObject.getId()));
        u06Var.set(4, feedObject.getObjectNonceId());
        yq4 yq4Var = new yq4();
        yq4Var.set(4, 1);
        yq4Var.set(7, 1);
        u06Var.set(3, yq4Var);
        FinderObject feedObject2 = feedObject.getFeedObject();
        if (feedObject2 == null || (sessionBuffer = feedObject2.getSessionBuffer()) == null) {
            sessionBuffer = "";
        }
        u06Var.set(8, sessionBuffer);
        u06Var.set(5, feedObject.getUserName());
        u06Var.set(10, 65);
        jp1 liveInfo = feedObject.getLiveInfo();
        u06Var.set(19, Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L));
        linkedList.add(u06Var);
        al2 al2Var = new al2();
        al2Var.set(5, 65);
        new g32.o2(linkedList, al2Var).j().H(new f6(linkedList));
    }

    public final void F(AppCompatActivity context, BaseFinderFeed feed, Bundle bundle, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed.getFeedObject().getMediaType() == 9) {
            if (!((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(feed.getFeedObject().getLiveInfo())) {
                if (!((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ya(feed.getFeedObject().getLiveInfo())) {
                    z(context, feed, bundle, i16, 21);
                    return;
                }
            }
            z(context, feed, bundle, i16, 30);
            return;
        }
        MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) context;
        FinderItem feedObject = feed.getFeedObject();
        if (!j42.i0.e(feedObject.getFeedObject())) {
            String string = mMFragmentActivity.getString(R.string.exu);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j42.a1.x(mMFragmentActivity, string);
            return;
        }
        if (feedObject.isPrivate()) {
            tw4.u7.f(mMFragmentActivity, mMFragmentActivity.getString(R.string.exy), d7.f96616a);
            return;
        }
        ql3.f.INSTANCE.idkeyStat(1278L, 12L, 1L, false);
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("share finderObject ");
        sb6.append(feedObject.getId());
        sb6.append(' ');
        FinderObject feedObject2 = feedObject.getFeedObject();
        sb6.append(feedObject2 != null ? Integer.valueOf(feedObject2.getForward_style()) : null);
        sb6.append(" to sns, pflag:");
        sb6.append(feedObject.getFeedObject().getPermissionFlag());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
        d05.z zVar = d05.z.f207384a;
        al2 al2VarJ3 = ((jz) zVar.a(mMFragmentActivity).a(jz.class)).J3();
        Intent intent = new Intent();
        ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("createSnsFinderShareObject", "com.tencent.mm.feature.sns.SnsShareObjectService");
        new um2();
        SnsMethodCalculate.markEndTimeMs("createSnsFinderShareObject", "com.tencent.mm.feature.sns.SnsShareObjectService");
        um2 um2VarK = k(this, feedObject, true, null, 4, null);
        um2VarK.set(28, null);
        um2VarK.set(29, Integer.valueOf(al2VarJ3.getInteger(5)));
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(mMFragmentActivity).c(pp2.s8.class))).D3(um2VarK);
        intent.putExtra("ksnsupload_finder_object_xml", pp2.h4.f(um2VarK));
        intent.putExtra("Ksnsupload_link", um2VarK.getString(0));
        if ((um2VarK.getInteger(25) & 4) > 0) {
            intent.putExtra("Ksnsupload_type", 38);
        } else if (um2VarK.getInteger(31) == 2) {
            intent.putExtra("Ksnsupload_type", 45);
            intent.putExtra("Ksnsupload_title", mMFragmentActivity.getString(R.string.giz));
        } else {
            intent.putExtra("Ksnsupload_type", 17);
        }
        intent.putExtra("need_result", true);
        intent.putExtra("finder_post_from_sns_type", i17);
        if (i16 == 5) {
            intent.putExtra("finder_feed_id", feedObject.getId());
            intent.putExtra("ksnsupload_finder_need_report", true);
            al2VarJ3.set(0, fk2.e4.f230298b);
        }
        if (bundle != null) {
            intent.putExtra("KSnsFrom", bundle.getBoolean("key_finder_sns_post_within_30s", false) ? 22 : 23);
        }
        boolean zB = kotlin.jvm.internal.o.b(feedObject.getUserName(), np2.c.e(mMFragmentActivity));
        intent.putExtra("sns_upload_is_show_dialog", !zB);
        oq4.l.x(mMFragmentActivity, ".plugin.sns.ui.SnsUploadUI", intent, 1002, new e7(zB, mMFragmentActivity, feedObject, null, i16, al2VarJ3));
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0226 A[EDGE_INSN: B:254:0x0226->B:195:0x0226 BREAK  A[LOOP:1: B:179:0x01f9->B:258:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:258:? A[LOOP:1: B:179:0x01f9->B:258:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(androidx.appcompat.app.AppCompatActivity r24, com.tencent.mm.plugin.finder.model.BaseFinderFeed r25, android.os.Bundle r26, int r27) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.H(androidx.appcompat.app.AppCompatActivity, com.tencent.mm.plugin.finder.model.BaseFinderFeed, android.os.Bundle, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(androidx.appcompat.app.AppCompatActivity r13, com.tencent.mm.plugin.finder.storage.FinderItem r14) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.J(androidx.appcompat.app.AppCompatActivity, com.tencent.mm.plugin.finder.storage.FinderItem):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(android.content.Context r18, wq4.vi2 r19, di5.l r20, java.lang.String r21, boolean r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.b(android.content.Context, wq4.vi2, di5.l, java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FinderObject c(um2 shareObj) {
        fc2 fc2Var;
        kotlin.jvm.internal.o.g(shareObj, "shareObj");
        FinderObject finderObject = new FinderObject();
        finderObject.setId(com.tencent.mm.sdk.platformtools.x8.p0(shareObj.getString(0), 0L));
        finderObject.setObjectNonceId(shareObj.getString(8));
        finderObject.setUsername(shareObj.getString(1));
        finderObject.setNickname(shareObj.getString(2));
        finderObject.setLikeCount(-1);
        finderObject.setFavCount(-1);
        finderObject.setForwardCount(-1);
        finderObject.setCommentCount(-1);
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        finderObjectDesc.setDescription(shareObj.getString(4));
        finderObjectDesc.setMediaType(shareObj.getInteger(5));
        LinkedList<sm2> list = shareObj.getList(7);
        kotlin.jvm.internal.o.f(list, "getMediaList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (sm2 sm2Var : list) {
            FinderMedia finderMedia = new FinderMedia();
            finderMedia.setMediaType(sm2Var.getInteger(0));
            finderMedia.setUrl(sm2Var.getString(1));
            finderMedia.setCoverUrl(sm2Var.getString(8));
            finderMedia.setThumbUrl(sm2Var.getString(2));
            finderMedia.setFull_thumb_url(sm2Var.getString(6));
            finderMedia.setWidth(sm2Var.getFloat(3));
            finderMedia.setHeight(sm2Var.getFloat(4));
            finderMedia.setVideoDuration(sm2Var.getInteger(5));
            arrayList.add(finderMedia);
        }
        finderObjectDesc.setMedia(new LinkedList<>(arrayList));
        zj4 zj4Var = (zj4) shareObj.getCustom(28);
        if (zj4Var != null) {
            fc2Var = (fc2) zj4Var.getCustom(2);
            if (fc2Var == null) {
                fc2Var = new fc2();
            }
        } else {
            fc2Var = null;
        }
        finderObjectDesc.setFinder_newlife_desc(fc2Var);
        finderObject.setObjectDesc(finderObjectDesc);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(shareObj.getString(23))) {
            zd2 zd2Var = new zd2();
            zc2 zc2Var = new zc2();
            zc2Var.set(6, j42.b0.g(shareObj.getString(23)));
            zd2Var.set(4, zc2Var);
            finderObject.setObject_extend(zd2Var);
        }
        zj4 zj4Var2 = (zj4) shareObj.getCustom(28);
        finderObject.setCreatetime(zj4Var2 != null ? zj4Var2.getInteger(0) : 0);
        FinderContact finderContact = new FinderContact();
        finderContact.setHeadUrl(shareObj.getString(3));
        finderContact.setNickname(shareObj.getString(2));
        finderContact.setUsername(shareObj.getString(1));
        FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
        finderAuthInfo.setAuthIconType(shareObj.getInteger(13));
        finderAuthInfo.setAuthIconUrl(shareObj.getString(14));
        finderContact.setAuthInfo(finderAuthInfo);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(shareObj.getString(16)) && !com.tencent.mm.sdk.platformtools.x8.K0(shareObj.getString(15))) {
            finderContact.setBind_info(new LinkedList<>());
            LinkedList<ir0> bind_info = finderContact.getBind_info();
            ir0 ir0Var = new ir0();
            ir0Var.set(0, 1);
            nr0 nr0Var = new nr0();
            nr0Var.set(0, new LinkedList());
            LinkedList list2 = nr0Var.getList(0);
            mj mjVar = new mj();
            mjVar.set(1, shareObj.getString(15));
            mjVar.set(0, shareObj.getString(12));
            mjVar.set(2, shareObj.getString(16));
            ei eiVar = new ei();
            eiVar.set(0, Integer.valueOf(shareObj.getInteger(18)));
            eiVar.set(1, shareObj.getString(19));
            mjVar.set(5, eiVar);
            list2.add(mjVar);
            ir0Var.set(1, nr0Var);
            bind_info.add(ir0Var);
        }
        finderObject.setContact(finderContact);
        return finderObject;
    }

    public final void d(Context context, qo4.w1 quickMenuHelper, BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(quickMenuHelper, "quickMenuHelper");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        com.tencent.mm.pluginsdk.forward.m mVar = (com.tencent.mm.pluginsdk.forward.m) quickMenuHelper;
        mVar.aa(context, menu, sheet);
        f97043b = mVar.f178507e;
        ArrayList arrayListYa = mVar.ya();
        if (!arrayListYa.isEmpty()) {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayListYa.iterator();
            while (it.hasNext()) {
                sb6.append(((qo4.k2) it.next()).f338532a + '|');
            }
            JSONObject jSONObject = fk2.n3.f230500c;
            if (jSONObject != null) {
                jSONObject.put("icon_recent_forward", sb6.toString());
            }
        }
    }

    public final void e(AppCompatActivity context, FinderItem feedObject, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (context.getIntent().getLongExtra("feed_object_id", 0L) == feedObject.getFeedObject().getId()) {
            intent.putExtra("msg_forward_sns_obj_id", context.getIntent().getStringExtra("KEY_FINDER_SNS_ID"));
            long longExtra = context.getIntent().getLongExtra("KEY_FINDER_MSG_ID", 0L);
            if (longExtra != 0) {
                intent.putExtra("Retr_Msg_Id", longExtra);
            }
            intent.putExtra("Retr_MsgTalker", context.getIntent().getStringExtra("KEY_FINDER_MSG_TALKER"));
        }
    }

    public final e64.j0 f(FinderObject finderObject) {
        String description;
        FinderObjectDesc objectDesc;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "5";
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        if (objectDesc2 != null && (description = objectDesc2.getDescription()) != null && (objectDesc = finderObject.getObjectDesc()) != null) {
            objectDesc.setDescription(com.tencent.mm.plugin.finder.search.k4.f118307a.d(description));
        }
        byte[] byteArray = finderObject.toByteArray();
        j0Var.f219191f = Base64.encodeToString(byteArray, 0, byteArray.length, 0);
        e64.s1 s1Var = new e64.s1();
        s1Var.f219336d = finderObject.getId();
        s1Var.f219337e = finderObject.getObjectNonceId();
        byte[] byteArray2 = s1Var.toByteArray();
        j0Var.f219192g = Base64.encodeToString(byteArray2, 0, byteArray2.length, 2);
        return j0Var;
    }

    public final nm2 g(go2 card) {
        LinkedList<FinderMedia> media;
        kotlin.jvm.internal.o.g(card, "card");
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList list = card.getList(4);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        Iterator it = list.iterator();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            FinderMedia first = null;
            if (!it.hasNext()) {
                String strT = ah0.v.t(card.getLong(14));
                String string = card.getString(1);
                String string2 = card.getString(13);
                com.tencent.mm.protobuf.g byteString = card.getByteString(6);
                nm2 nm2Var = new nm2();
                nm2Var.set(0, strT);
                nm2Var.set(1, string);
                nm2Var.set(2, string2);
                int size = linkedList.size();
                if (4 <= size) {
                    size = 4;
                }
                for (Object obj : linkedList.subList(0, size)) {
                    int i18 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    nm2Var.getList(3).add((String) obj);
                    nm2Var.getList(4).add(linkedList2.get(i16));
                    i16 = i18;
                }
                nm2Var.set(5, byteString);
                return nm2Var;
            }
            Object next = it.next();
            int i19 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            FinderObject finderObject = (FinderObject) next;
            if (i17 < 4) {
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                if (objectDesc != null && (media = objectDesc.getMedia()) != null) {
                    first = media.getFirst();
                }
                if (first != null) {
                    String thumbUrl = first.getThumbUrl();
                    if (thumbUrl != null) {
                        linkedList.add(thumbUrl);
                    }
                    String thumb_url_token = first.getThumb_url_token();
                    if (thumb_url_token != null) {
                        linkedList2.add(thumb_url_token);
                    }
                }
            }
            i17 = i19;
        }
    }

    public final vm2 h(kw5 location, String poiCategories, String str, String str2, int i16) {
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(poiCategories, "poiCategories");
        vm2 vm2Var = new vm2();
        vm2Var.set(1, String.valueOf(location.getFloat(0)));
        vm2Var.set(0, String.valueOf(location.getFloat(1)));
        vm2Var.set(6, location.getString(5));
        vm2Var.set(3, String.valueOf(location.getInteger(8)));
        vm2Var.set(5, str);
        vm2Var.set(4, location.getString(4));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(location.getString(3))) {
            str2 = location.getString(3);
        }
        vm2Var.set(2, str2);
        StringBuilder sb6 = new StringBuilder();
        String strH = w2.h(i16);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(poiCategories)) {
            sb6.append(poiCategories);
            if (i16 > 0) {
                sb6.append(APLogFileUtil.SEPARATOR_LOG);
                sb6.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.eug, strH));
            }
        } else if (i16 > 0) {
            sb6.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.eug, strH));
        }
        vm2Var.set(7, sb6.toString());
        return vm2Var;
    }

    public final rn0.q i(um2 finderShareObject) {
        kotlin.jvm.internal.o.g(finderShareObject, "finderShareObject");
        rn0.q qVar = new rn0.q();
        pp2.i iVar = new pp2.i();
        iVar.f329481b = finderShareObject;
        qVar.f(iVar);
        if (finderShareObject.getInteger(31) == 2) {
            qVar.f347435i = 129;
        } else if ((finderShareObject.getInteger(25) & 4) > 0) {
            qVar.f347435i = 106;
        } else {
            qVar.f347435i = 51;
        }
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        return qVar;
    }

    public final s44.d1 j(String str, String str2, long j16, FinderObject finderObject, e71 e71Var) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        ArrayList arrayList = new ArrayList();
        arrayList.add(f(finderObject));
        int i16 = s44.e.f351816a;
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "3";
        j0Var.f219191f = "https://support.weixin.qq.com/security/readtemplate?t=w_security_center_website/upgrade&scene=1#wechat_redirect";
        arrayList.add(j0Var);
        s44.c1 c1Var = new s44.c1();
        String string = e71Var != null ? e71Var.getString(0) : null;
        if (string == null || string.length() == 0) {
            String wx_status_icon_id = finderObject.getWx_status_icon_id();
            if (wx_status_icon_id == null || wx_status_icon_id.length() == 0) {
                c1Var.b("1024");
            } else {
                c1Var.b(finderObject.getWx_status_icon_id());
            }
        } else {
            c1Var.b(e71Var != null ? e71Var.getString(0) : null);
        }
        c1Var.g(str);
        c1Var.e(str2);
        String string2 = e71Var != null ? e71Var.getString(2) : null;
        if (string2 == null || string2.length() == 0) {
            c1Var.f("finder@inner");
        } else {
            c1Var.f(e71Var != null ? e71Var.getString(2) : null);
        }
        String string3 = e71Var != null ? e71Var.getString(1) : null;
        if (!(string3 == null || string3.length() == 0)) {
            c1Var.a(e71Var != null ? e71Var.getString(1) : null);
        }
        c1Var.d(ah0.v.t(j16));
        c1Var.h(finderObject.getVerify_info_buf());
        c1Var.e("http://wxapp.tc.qq.com/258/20304/stodownload?m=9823aa7c1879309ff7588e09c22144dd&filekey=30340201010420301e020201020402534804109823aa7c1879309ff7588e09c22144dd020207b8040d00000004627466730000000131&hy=SH&storeid=32303231303331383139353930393030306236313937303030303030303037636638353130393030303030313032&bizid=1023");
        c1Var.c(arrayList);
        s44.d1 d1Var = c1Var.f351811a;
        kotlin.jvm.internal.o.f(d1Var, "build(...)");
        return d1Var;
    }

    public final wm2 l(String str, int i16, String str2, String str3, a72 a72Var, String str4, po0 po0Var, Long l16, z04 z04Var) {
        wm2 wm2Var = new wm2();
        if (l16 != null) {
            wm2Var.set(7, ah0.v.t(l16.longValue()));
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        wm2Var.set(0, str);
        wm2Var.set(1, Integer.valueOf(i16));
        if (str2 == null) {
            str2 = "";
        }
        wm2Var.set(2, str2);
        if (str3 == null) {
            str3 = "";
        }
        wm2Var.set(3, str3);
        if (str4 == null) {
            str4 = "";
        }
        wm2Var.set(5, str4);
        rm2 rm2Var = new rm2();
        rm2Var.set(0, a72Var != null ? a72Var.getString(5) : null);
        rm2Var.set(1, Float.valueOf(a72Var != null ? a72Var.getFloat(0) : 0.0f));
        rm2Var.set(2, Float.valueOf(a72Var != null ? a72Var.getFloat(1) : 0.0f));
        wm2Var.set(4, rm2Var);
        if (po0Var != null) {
            wm2Var.set(6, po0Var);
        }
        if (z04Var != null) {
            wm2Var.set(8, z04Var);
        }
        return wm2Var;
    }

    public final Object n(String str, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).ga(str, new d6(rVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final void o(AppCompatActivity context, BaseFinderFeed baseFinderFeed, e71 wxStatusPatams) {
        String nickName;
        String avatarUrl;
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wxStatusPatams, "wxStatusPatams");
        if (baseFinderFeed == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "[shareAdFeedToStatusInternal] feedid=" + ah0.v.t(baseFinderFeed.getItemId()) + " desc=" + baseFinderFeed.getFeedObject().getDescription(), null);
        FinderContact contact = baseFinderFeed.getFeedObject().getFeedObject().getContact();
        mj mjVarB = contact != null ? b32.d.b(contact, true) : null;
        if (mjVarB == null || (nickName = mjVarB.getString(1)) == null) {
            nickName = baseFinderFeed.getFeedObject().getNickName();
        }
        String str = nickName;
        if (mjVarB == null || (string = mjVarB.getString(2)) == null) {
            b32.s1 contact2 = baseFinderFeed.getContact();
            avatarUrl = contact2 != null ? contact2.getAvatarUrl() : null;
        } else {
            avatarUrl = string;
        }
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ga(context, j(str, avatarUrl, baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject().getFeedObject(), wxStatusPatams));
    }

    public final void p(MMActivity context, pp2.f objectContent, al2 al2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(objectContent, "objectContent");
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        rn0.q qVar = new rn0.q();
        qVar.f(objectContent);
        qVar.f347435i = 73;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 22);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        oq4.l.w(context, ".ui.transmit.MsgRetransmitUI", intent, 1001, new g6(objectContent, al2Var));
    }

    public final void q(MMActivity context, tv0.a snsShare, al2 al2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(snsShare, "snsShare");
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("[shareAlbumToSnsTimeLine] share album to sns. ");
        tv0.f fVar = (tv0.f) snsShare;
        sb6.append(fVar.f367121a.getString(1));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
        Intent intent = new Intent();
        intent.putExtra("ksnsupload_finder_album_xml", fVar.a());
        intent.putExtra("Ksnsupload_type", 20);
        intent.putExtra("need_result", true);
        oq4.l.w(context, ".plugin.sns.ui.SnsUploadUI", intent, 1002, new h6(context, snsShare, al2Var));
    }

    public final void r(Context context, om2 collection, boolean z16, boolean z17, String str, String str2) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(collection, "collection");
        if (!(context instanceof MMActivity)) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderShareManager", "context must be MMActivity, context = " + context, null);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        rn0.q qVar = new rn0.q();
        pp2.g gVar = new pp2.g();
        gVar.f329451b = collection;
        qVar.f(gVar);
        qVar.f347435i = z16 ? 119 : 120;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 40);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        if (z17) {
            intent.putExtra("Retr_MsgQuickShare", z17);
            intent.putExtra("Select_Conv_User", str);
            intent.putExtra("custom_send_text", str2);
        }
        oq4.l.w((MMActivity) context, ".ui.transmit.MsgRetransmitUI", intent, TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER, new i6(gVar, context, collection));
    }

    public final void t(Context context, om2 collection, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(collection, "collection");
        if (!(context instanceof MMActivity)) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderShareManager", "context must be MMActivity", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("createSnsFinderShareCollection", "com.tencent.mm.feature.sns.SnsShareObjectService");
        new om2();
        SnsMethodCalculate.markEndTimeMs("createSnsFinderShareCollection", "com.tencent.mm.feature.sns.SnsShareObjectService");
        SnsMethodCalculate.markStartTimeMs("setCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        SnsMethodCalculate.markEndTimeMs("setCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        Intent intent = new Intent();
        int i16 = z16 ? 42 : 43;
        SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        SnsMethodCalculate.markStartTimeMs("getCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        SnsMethodCalculate.markEndTimeMs("getCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        String strE = pp2.h4.e(collection);
        kotlin.jvm.internal.o.f(strE, "makeContent(...)");
        SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        intent.putExtra("ksnsupload_finder_collection_xml", strE);
        intent.putExtra("Ksnsupload_type", i16);
        intent.putExtra("need_result", true);
        oq4.l.w((MMActivity) context, ".plugin.sns.ui.SnsUploadUI", intent, TXLiveConstants.PUSH_EVT_ROOM_USERLIST, new j6(context, collection));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object w(android.content.Context r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.w(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(android.content.Context r19, wq4.d24 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.r7.x(android.content.Context, wq4.d24, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void y(AppCompatActivity activity, FinderItem finderItem, Bundle bundle, int i16, int i17, int i18, di5.l lVar) {
        if (!j42.i0.c(finderItem.getFeedObject())) {
            String string = activity.getString(R.string.exu);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j42.a1.x(activity, string);
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("share live\uff08msgType:");
        sb6.append(i17);
        sb6.append(",msgRetrType:");
        sb6.append(i18);
        sb6.append('\uff09');
        sb6.append(finderItem.getId());
        sb6.append(' ');
        FinderObject feedObject = finderItem.getFeedObject();
        sb6.append(feedObject != null ? Integer.valueOf(feedObject.getForward_style()) : null);
        sb6.append(" to conversation,liveId:");
        jp1 liveInfo = finderItem.getLiveInfo();
        sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        sb6.append(",desc:");
        sb6.append(finderItem.getDescription());
        sb6.append(",liveStatus ");
        jp1 liveInfo2 = finderItem.getLiveInfo();
        sb6.append(liveInfo2 != null ? Integer.valueOf(liveInfo2.getInteger(2)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
        rn0.q qVar = new rn0.q();
        pp2.c cVar = new pp2.c();
        s12 finderLive = finderItem.getFinderLive();
        kotlin.jvm.internal.o.g(finderLive, "<set-?>");
        cVar.f329411b = finderLive;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "shareLiveToConversationImpl coverUrl:" + cVar.f329411b.getString(5), null);
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).D3(cVar.f329411b);
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).C3(cVar.f329411b);
        String string2 = bundle != null ? bundle.getString("instantDiscountActivityKey", "") : null;
        String string3 = bundle != null ? bundle.getString("instantDiscountMaskUrl", "") : null;
        s12 s12Var = cVar.f329411b;
        vp3 vp3Var = new vp3();
        vp3Var.set(0, string2);
        vp3Var.set(1, string3);
        s12Var.set(43, vp3Var);
        qVar.f(cVar);
        qVar.f347435i = i17;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        np2.b bVar = np2.b.f313277b;
        String string4 = cVar.f329411b.getString(1);
        ah0.z.a(bVar, "shareLiveToConversationImpl_username_check", !(string4 == null || string4.length() == 0), null, null, true, false, null, 108, null);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", i18);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", bundle != null ? bundle.getBoolean("Retr_show_success_tips", true) : true);
        intent.putExtra("Select_Conv_Type", bundle != null ? Integer.valueOf(bundle.getInt("Select_Conv_Type")) : null);
        intent.putExtra("search_range", bundle != null ? bundle.getIntArray("search_range") : null);
        intent.putExtra("Retr_finder_in_stream", true);
        intent.putExtra("content_type_forward_to_wework", 12);
        n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(activity, 14, n85.class);
        if (n85Var != null) {
            n85Var.f405505i = 8;
            n85Var.f405500d = 2;
            n85Var.f405508o = (int) (SystemClock.elapsedRealtime() - n85Var.f405511r);
            n85Var.f405506m = "0";
            n85Var.f405507n = "0";
            n85Var.f405510q = "";
            n85Var.f405504h = bundle != null ? bundle.getInt("quick_share_item_count", 0) : 0;
        }
        rp4.a.f347724a.a(activity);
        oq4.l.x((MMFragmentActivity) activity, ".ui.transmit.MsgRetransmitUI", intent, 1005, new x6(finderItem, lVar));
    }

    public final void z(AppCompatActivity activity, BaseFinderFeed baseFinderFeed, Bundle bundle, int i16, int i17) {
        if (!j42.i0.e(baseFinderFeed.getFeedObject().getFeedObject())) {
            String string = activity.getString(R.string.exu);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j42.a1.x(activity, string);
            return;
        }
        StringBuilder sb6 = new StringBuilder("share finderObject snsType:");
        sb6.append(i17);
        sb6.append(", ");
        sb6.append(baseFinderFeed.getFeedObject().getId());
        sb6.append(' ');
        FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
        sb6.append(feedObject != null ? Integer.valueOf(feedObject.getForward_style()) : null);
        sb6.append(" to sns,liveId:");
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        sb6.append(",desc:");
        sb6.append(baseFinderFeed.getFeedObject().getDescription());
        sb6.append(",liveStatus:");
        jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
        sb6.append(liveInfo2 != null ? Integer.valueOf(liveInfo2.getInteger(2)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
        Intent intent = new Intent();
        ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("createSnsFinderShareLive", "com.tencent.mm.feature.sns.SnsShareObjectService");
        tv0.h hVar = new tv0.h();
        SnsMethodCalculate.markEndTimeMs("createSnsFinderShareLive", "com.tencent.mm.feature.sns.SnsShareObjectService");
        hVar.e(baseFinderFeed.getFeedObject().getFinderLive());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "shareLiveToSnsTimeLineInternal coverUrl:" + hVar.b().getString(5), null);
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).C3(hVar.b());
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).D3(hVar.b());
        intent.putExtra("ksnsupload_finder_live_xml", hVar.a());
        intent.putExtra("Ksnsupload_type", i17);
        intent.putExtra("need_result", true);
        if ((bundle != null ? bundle.getInt("FinderLiveShareExtraScene") : 0) == 1) {
            intent.putExtra("KSnsPostManu", true);
            intent.putExtra("KTouchCameraTime", com.tencent.mm.sdk.platformtools.x8.i1());
            intent.putExtra("sns_comment_type", 1);
            intent.putExtra("Ksnsupload_type", 0);
            intent.putExtra("is_spring", true);
            intent.putExtra("is_from_spring_live", true);
        }
        oq4.l.x((MMFragmentActivity) activity, ".plugin.sns.ui.SnsUploadUI", intent, 1006, new y6(bundle, activity, baseFinderFeed));
    }
}
