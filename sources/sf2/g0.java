package sf2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ft0;

/* loaded from: classes2.dex */
public abstract class g0 {
    public static final void a(fm2.i iVar, Context context, String bizUsername, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        if (i16 == 120) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommentInfoEx", "jumpBizProfile: hit SOURCE_PROFILE_TIMELINE, avatar can't click.", null);
            ((Activity) context).finish();
            return;
        }
        Intent intent = new Intent();
        fz.e(jz.f126821y1, context, intent, iVar.f231789d.field_feedId, null, 0, 5, false, 0, 192, null);
        intent.putExtra("Contact_User", bizUsername);
        intent.putExtra("Contact_Scene", com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX);
        intent.putExtra("biz_profile_enter_from_finder", true);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("biz_profile_tab_type", 1);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public static final void b(y0 y0Var, Context context, String bizUsername, int i16, FinderItem currentFeed, String bypassData) throws JSONException {
        Bundle bundle;
        kotlin.jvm.internal.o.g(y0Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(currentFeed, "currentFeed");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        if (i16 == 120) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommentInfoEx", "jumpBizProfile: hit SOURCE_PROFILE_TIMELINE, avatar can't click.", null);
            ((Activity) context).finish();
            return;
        }
        Intent intent = new Intent();
        fz.e(jz.f126821y1, context, intent, y0Var.f355659d.field_feedId, null, 0, 5, false, 0, 192, null);
        intent.putExtra("Contact_User", bizUsername);
        intent.putExtra("Contact_Scene", com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX);
        boolean z16 = true;
        intent.putExtra("biz_profile_enter_from_finder", true);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("biz_profile_tab_type", 1);
        String sessionBuffer = currentFeed.getFeedObject().getSessionBuffer();
        if (sessionBuffer != null && sessionBuffer.length() != 0) {
            z16 = false;
        }
        String strMd = z16 ? ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(y0Var.getItemId(), i16) : currentFeed.getFeedObject().getSessionBuffer();
        try {
            if (!x8.K0(bypassData)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("commentAdInfo", bypassData);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                intent.putExtra("Contact_Finder_Buffer", wk5.i0.r(string, ",", ";", false));
            }
            bundle = null;
        } catch (Exception e16) {
            bundle = null;
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentInfoEx", "jumpBizProfile build finder buffer failed, error=" + e16, null);
        }
        intent.putExtra("Contact_Scene_Note", strMd);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, bundle);
    }

    public static final void c(fm2.i iVar, String username, Context context) throws JSONException {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(context, "context");
        if (!x8.K0(username)) {
            rj.l lVar = f0.f355334a;
            if (x8.D0(f0.f355335b, username) && (context instanceof FinderProfileTimeLineUI)) {
                ((FinderProfileTimeLineUI) context).finish();
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        intent.putExtra("KEY_FROM_TIMELINE", true);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        fz.e(jz.f126821y1, context, intent, iVar.f231789d.field_feedId, null, 0, 5, false, 0, 192, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ya(5, iVar.f231789d.field_feedId, np2.c.d(context), 1, username);
    }

    public static final void d(y0 y0Var, String username, Context context, String bypassData) throws JSONException {
        kotlin.jvm.internal.o.g(y0Var, "<this>");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        if (!x8.K0(username)) {
            rj.l lVar = f0.f355334a;
            if (x8.D0(f0.f355335b, username) && (context instanceof FinderProfileTimeLineUI)) {
                ((FinderProfileTimeLineUI) context).finish();
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        intent.putExtra("KEY_FROM_TIMELINE", true);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        fz.e(jz.f126821y1, context, intent, y0Var.f355659d.field_feedId, null, 0, 5, false, 0, 192, null);
        try {
            if (!x8.K0(bypassData)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("commentAdInfo", bypassData);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                intent.putExtra("key_extra_info", wk5.i0.r(string, ",", ";", false));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentInfoEx", "jumpProfile build finder buffer failed, error=" + e16, null);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ya(5, y0Var.f355659d.field_feedId, np2.c.d(context), 1, username);
    }

    public static final void e(ft0 ft0Var) {
        kotlin.jvm.internal.o.g(ft0Var, "<this>");
        String string = ft0Var.getString(1);
        String string2 = ft0Var.getString(4);
        if (string == null || string2 == null) {
            return;
        }
        y42.t2 t2Var = y42.t2.f429717a;
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        mh4.l2.o();
    }

    public static final void f(y0 y0Var, boolean z16) {
        kotlin.jvm.internal.o.g(y0Var, "<this>");
        if (z16) {
            FinderCommentInfo finderCommentInfoD0 = y0Var.f355659d.D0();
            int extFlag = y0Var.f355659d.D0().getExtFlag();
            Pattern pattern = ah0.v.f3296a;
            finderCommentInfoD0.setExtFlag(extFlag | 2);
            return;
        }
        FinderCommentInfo finderCommentInfoD02 = y0Var.f355659d.D0();
        int extFlag2 = y0Var.f355659d.D0().getExtFlag();
        Pattern pattern2 = ah0.v.f3296a;
        finderCommentInfoD02.setExtFlag(extFlag2 & (-3));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean g(sf2.y0 r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.f119294xa
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_RECOMMEND_SWITCH_INT_SYNC
            r3 = 0
            int r1 = r1.r(r2, r3)
            r2 = -1
            if (r0 == r2) goto L2e
            goto L2f
        L2e:
            r0 = r1
        L2f:
            com.tencent.mm.plugin.finder.storage.ld0 r1 = r4.f355659d
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r1 = r1.D0()
            wq4.f30 r1 = r1.getFriend_recommend_list()
            if (r1 == 0) goto L40
            java.util.LinkedList r1 = r1.getList(r3)
            goto L41
        L40:
            r1 = 0
        L41:
            r2 = 1
            if (r0 != r2) goto L58
            if (r7 != 0) goto L60
            if (r1 == 0) goto L51
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L4f
            goto L51
        L4f:
            r7 = r3
            goto L52
        L51:
            r7 = r2
        L52:
            if (r7 == 0) goto L60
            if (r6 != 0) goto L60
            if (r8 != 0) goto L60
        L58:
            r6 = 2
            if (r0 == r6) goto L60
            if (r5 == 0) goto L5e
            goto L60
        L5e:
            r5 = r3
            goto L61
        L60:
            r5 = r2
        L61:
            com.tencent.mm.plugin.finder.storage.ld0 r4 = r4.f355659d
            boolean r4 = r4.r1()
            if (r4 != 0) goto L6c
            if (r5 == 0) goto L6c
            r3 = r2
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.g0.g(sf2.y0, boolean, boolean, boolean, boolean):boolean");
    }
}
