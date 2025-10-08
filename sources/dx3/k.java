package dx3;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.format.DateFormat;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.storage.z1;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.ws;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import cw3.q0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import n04.a0;
import nt0.x1;
import p53.u0;
import rt.c0;
import t64.p;
import vr.v1;
import wq4.fy5;
import wq4.q84;

/* loaded from: classes4.dex */
public final class k implements iu4.g {

    /* renamed from: a */
    public static final k f216975a = new k();

    /* renamed from: b */
    public static final ArrayList f216976b = new ArrayList();

    /* renamed from: c */
    public static String f216977c = "";

    /* renamed from: d */
    public static String f216978d = "";

    @Override // iu4.g
    public void a(Context context, String snsId) {
        SnsMethodCalculate.markStartTimeMs("showDetailUI", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(context, "context");
        o.g(snsId, "snsId");
        SnsInfo snsInfoG1 = l4.ic().g1(snsId);
        if (snsInfoG1 == null) {
            m2.e("WithTaComposeOp", "showDetailUI snsInfo is null :snsId:%s", snsId);
            SnsMethodCalculate.markEndTimeMs("showDetailUI", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
            return;
        }
        m2.j("WithTaComposeOp", "showDetailUI snsId:%s localId:%d", snsId, Integer.valueOf(snsInfoG1.localid));
        Intent intent = new Intent(context, (Class<?>) SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", f216978d);
        intent.putExtra("INTENT_NEED_RPT_FEED", true);
        intent.putExtra("INTENT_SNS_LOCAL_ID", r2.i("sns_table_", snsInfoG1.localid));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/withta/WithTaComposeOp", "showDetailUI", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/model/withta/WithTaComposeOp", "showDetailUI", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("showDetailUI", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
    }

    @Override // iu4.g
    public p b(int i16, q84 media, int i17) {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoTask", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(media, "media");
        a0 a0Var = new a0(media, i17, "sns_table_" + i16, new c74.c(System.currentTimeMillis()), new i());
        SnsMethodCalculate.markEndTimeMs("getSnsVideoTask", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return a0Var;
    }

    @Override // iu4.g
    public void c(Context context, int i16, boolean z16, iu4.e data) {
        SnsMethodCalculate.markStartTimeMs("imagePreview", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(context, "context");
        o.g(data, "data");
        Intent intent = new Intent(context, (Class<?>) SnsGalleryUI.class);
        intent.putExtra("sns_gallery_userName", f216978d);
        intent.putExtra("sns_gallery_is_self", z16);
        intent.putExtra("sns_gallery_localId", i16);
        intent.putExtra("key_from_scene", 4);
        intent.putExtra("sns_gallery_position", data.f272564b);
        l4.Jc().s(f216978d, data.f272563a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/withta/WithTaComposeOp", "imagePreview", "(Landroid/content/Context;IZLcom/tencent/mm/sns_compose/api/GalleryData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/model/withta/WithTaComposeOp", "imagePreview", "(Landroid/content/Context;IZLcom/tencent/mm/sns_compose/api/GalleryData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("imagePreview", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
    }

    @Override // iu4.g
    public boolean d() {
        SnsMethodCalculate.markStartTimeMs("isSelf", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        boolean zEquals = l4.lb().equals(f216978d);
        SnsMethodCalculate.markEndTimeMs("isSelf", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return zEquals;
    }

    @Override // iu4.g
    public String e() {
        SnsMethodCalculate.markStartTimeMs("getWithFriends", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        String str = f216977c;
        SnsMethodCalculate.markEndTimeMs("getWithFriends", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return str;
    }

    @Override // iu4.g
    public Object f(String str, String str2, boolean z16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("getImagePath", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        SnsMethodCalculate.markStartTimeMs("getImagePath", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion");
        Object objG = kotlinx.coroutines.l.g(p1.f293216c, new b(str, str2, z16, null), continuation);
        SnsMethodCalculate.markEndTimeMs("getImagePath", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion");
        SnsMethodCalculate.markEndTimeMs("getImagePath", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return objG;
    }

    @Override // iu4.g
    public String g(Context context, int i16) throws Resources.NotFoundException {
        String string;
        SnsMethodCalculate.markStartTimeMs("getDisplayTime", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(context, "context");
        long j16 = i16 * 1000;
        Map map = ws.f161476a;
        SnsMethodCalculate.markStartTimeMs("fromatSnsWithTa", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j16);
        boolean z16 = calendar.get(1) == calendar2.get(1);
        boolean z17 = z16 && calendar.get(2) == calendar2.get(2);
        boolean z18 = z16 && z17 && calendar.get(5) == calendar2.get(5);
        boolean z19 = z16 && z17 && calendar.get(5) - 1 == calendar2.get(5);
        if (!z19) {
            if ((z16 && calendar.get(2) - 1 == calendar2.get(2)) || calendar.get(1) - calendar2.get(1) == 1) {
                calendar.add(5, -1);
                z19 = calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
            }
        }
        if (z18) {
            string = context.getString(R.string.fd_);
            SnsMethodCalculate.markEndTimeMs("fromatSnsWithTa", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
        } else if (z19) {
            string = context.getString(R.string.fdi);
            SnsMethodCalculate.markEndTimeMs("fromatSnsWithTa", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
        } else {
            String str = z16 ? (String) DateFormat.format(context.getString(R.string.fc2), j16) : (String) DateFormat.format(context.getString(R.string.fcl), j16);
            if (str.indexOf("-") > 0) {
                int i17 = calendar2.get(2) + 1;
                str = calendar2.get(5) + " " + ws.e(context, i17);
                if (!z16) {
                    str = str + " " + calendar2.get(1);
                }
            }
            string = str + " " + ((String) ws.b(context, j16));
            SnsMethodCalculate.markEndTimeMs("fromatSnsWithTa", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
        }
        if (string == null) {
            string = "";
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayTime", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return string;
    }

    @Override // iu4.g
    public String getDisplayName(String userName) {
        SnsMethodCalculate.markStartTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(userName, "userName");
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strE = x1.e(userName);
        o.f(strE, "getDisplayRemark(...)");
        SnsMethodCalculate.markEndTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return strE;
    }

    @Override // iu4.g
    public String getUsername() {
        SnsMethodCalculate.markStartTimeMs("getUsername", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        String str = f216978d;
        SnsMethodCalculate.markEndTimeMs("getUsername", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return str;
    }

    @Override // iu4.g
    public void h(Context context, String username, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("startProfile", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(context, "context");
        o.g(username, "username");
        SnsMethodCalculate.markStartTimeMs("startProfile", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", username);
        intent.putExtra("Contact_Scene", i16);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", i17);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.i(intent, context);
        SnsMethodCalculate.markEndTimeMs("startProfile", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("startProfile", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
    }

    @Override // iu4.g
    public void i(Context context, x0 scope, String seq, int i16, int i17, di5.l cb6) {
        SnsMethodCalculate.markStartTimeMs("showAlertListDialog", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(context, "context");
        o.g(scope, "scope");
        o.g(seq, "seq");
        o.g(cb6, "cb");
        SnsMethodCalculate.markStartTimeMs("showAlertListDialog", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion");
        LinkedList linkedList = new LinkedList();
        String string = context.getString(R.string.jhw);
        o.f(string, "getString(...)");
        linkedList.add(new oh5.l(1, string));
        i1 i1Var = new i1(context, 1, true);
        i1Var.f198461i = new l(linkedList);
        i1Var.q(context.getString(i17), 17, is4.a.b(context, 12));
        i1Var.f198469q = new n(scope, seq, i16, cb6);
        i1Var.u();
        SnsMethodCalculate.markEndTimeMs("showAlertListDialog", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion");
        SnsMethodCalculate.markEndTimeMs("showAlertListDialog", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
    }

    @Override // iu4.g
    public Object j(q84 q84Var, boolean z16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("getSnsMediaBitmap", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        SnsMethodCalculate.markStartTimeMs("getImageFromMedia", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion");
        Object objG = kotlinx.coroutines.l.g(p1.f293216c, new a(q84Var, z16, null), continuation);
        SnsMethodCalculate.markEndTimeMs("getImageFromMedia", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion");
        SnsMethodCalculate.markEndTimeMs("getSnsMediaBitmap", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return objG;
    }

    @Override // iu4.g
    public Object k(long j16, int i16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("getPage", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        Object objA = h.f216971a.a(j16, i16, f216978d, continuation);
        SnsMethodCalculate.markEndTimeMs("getPage", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return objA;
    }

    @Override // iu4.g
    public String l() {
        SnsMethodCalculate.markStartTimeMs("getSelfName", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        String strLb = l4.lb();
        o.f(strLb, "getSelfName(...)");
        SnsMethodCalculate.markEndTimeMs("getSelfName", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return strLb;
    }

    @Override // iu4.g
    public String m(int i16, q84 media) {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(media, "media");
        String strI = d7.i("sns_table_" + i16, media);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return strI;
    }

    @Override // iu4.g
    public long n(String snsId) {
        SnsMethodCalculate.markStartTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        o.g(snsId, "snsId");
        long jN = r2.n(snsId);
        SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return jN;
    }

    @Override // iu4.g
    public Object o(String str, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("getAvatarBitmap", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        ((w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        SnsMethodCalculate.markEndTimeMs("getAvatarBitmap", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return bitmapA;
    }

    @Override // iu4.g
    public boolean p() {
        SnsMethodCalculate.markStartTimeMs("isTogetherVideoEnabled", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        SnsMethodCalculate.markStartTimeMs("isTogetherVideoEnabled", "com.tencent.mm.plugin.sns.model.SnsConfig");
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_together_video_enabled, false);
        SnsMethodCalculate.markEndTimeMs("isTogetherVideoEnabled", "com.tencent.mm.plugin.sns.model.SnsConfig");
        SnsMethodCalculate.markEndTimeMs("isTogetherVideoEnabled", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return zNa;
    }

    @Override // iu4.g
    public String q() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRemark", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        u0 u0Var = (u0) n0.c(u0.class);
        String str = f216978d;
        ((o53.a) u0Var).getClass();
        String strE = x1.e(str);
        o.f(strE, "getDisplayRemark(...)");
        SnsMethodCalculate.markEndTimeMs("getDisplayRemark", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return strE;
    }

    @Override // iu4.g
    public int r() {
        SnsMethodCalculate.markStartTimeMs("ownerSetting", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        int i16 = 0;
        if (q0.c() != null) {
            fy5 fy5VarG1 = ((z1) q0.c()).g1(f216978d);
            if (fy5VarG1 != null) {
                int i17 = fy5VarG1.f399503g;
                int i18 = fy5VarG1.f399504h;
                if (i18 == 4320 && (i17 & 4096) > 0) {
                    i16 = 1;
                } else if (i18 == 72 && (i17 & 4096) > 0) {
                    i16 = 2;
                } else if (i18 == 720 && (i17 & 4096) > 0) {
                    i16 = 3;
                }
                SnsMethodCalculate.markEndTimeMs("ownerSetting", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
                return i16;
            }
        }
        SnsMethodCalculate.markEndTimeMs("ownerSetting", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return 0;
    }

    public final ArrayList s() {
        SnsMethodCalculate.markStartTimeMs("getWithFriendsNameList", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        ArrayList arrayList = f216976b;
        SnsMethodCalculate.markEndTimeMs("getWithFriendsNameList", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object t(java.lang.String r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            java.lang.String r0 = "snsWithTaOpRequest"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r11 instanceof dx3.j
            if (r2 == 0) goto L1b
            r2 = r11
            dx3.j r2 = (dx3.j) r2
            int r3 = r2.f216974f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f216974f = r3
            goto L20
        L1b:
            dx3.j r2 = new dx3.j
            r2.<init>(r8, r11)
        L20:
            java.lang.Object r11 = r2.f216972d
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f216974f
            r5 = 1
            if (r4 == 0) goto L3a
            if (r4 != r5) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)
            goto L76
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r11)
            com.tencent.mm.modelbase.l r11 = new com.tencent.mm.modelbase.l
            r11.<init>()
            r4 = 5213(0x145d, float:7.305E-42)
            r11.f66577d = r4
            java.lang.String r4 = "/cgi-bin/micromsg-bin/mmsnswithtaop"
            r11.f66576c = r4
            wq4.my5 r4 = new wq4.my5
            r4.<init>()
            long r6 = pw3.x0.E0(r9)
            r4.f405259d = r6
            r4.f405260e = r10
            r11.f66574a = r4
            wq4.ny5 r9 = new wq4.ny5
            r9.<init>()
            r11.f66575b = r9
            com.tencent.mm.modelbase.o r9 = r11.a()
            zt0.c r10 = zt0.d.f447376a
            kotlinx.coroutines.flow.j r9 = r10.a(r9)
            r2.f216974f = r5
            java.lang.Object r11 = kotlinx.coroutines.flow.l.n(r9, r2)
            if (r11 != r3) goto L76
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L76:
            r9 = r11
            zt0.a r9 = (zt0.a) r9
            au0.f r9 = r9.f9202a
            au0.f r10 = au0.f.f9194e
            r2 = 0
            if (r9 != r10) goto L82
            r9 = r5
            goto L83
        L82:
            r9 = r2
        L83:
            if (r9 == 0) goto L86
            goto L87
        L86:
            r11 = 0
        L87:
            zt0.a r11 = (zt0.a) r11
            if (r11 == 0) goto L92
            wq4.mo3 r9 = r11.f9207f
            wq4.ny5 r9 = (wq4.ny5) r9
            if (r9 == 0) goto L92
            goto L93
        L92:
            r5 = r2
        L93:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: dx3.k.t(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
