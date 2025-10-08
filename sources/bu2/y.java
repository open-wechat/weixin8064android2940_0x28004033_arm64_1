package bu2;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.WeappJumpInfo;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomAffinityUI;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import j11.w0;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import vt2.e1;
import vt2.f1;
import vt2.l1;

/* loaded from: classes9.dex */
public abstract class y {

    /* renamed from: a */
    public static final on0.l f18087a = new on0.l(8);

    public static Bitmap a(Bitmap bitmap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int[] iArr = {Color.argb(180, 0, 0, 0), Color.argb(125, 0, 0, 0)};
        oj.C();
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
        gradientDrawable.draw(new Canvas(bitmap));
        m2.j("GameChatRoom.GameChatUtils", "addGradientDrawableToBitmap end, cost:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmap;
    }

    public static String b(String str, String str2) {
        Uri uri = Uri.parse(str);
        String query = uri.getQuery();
        if (query != null) {
            str2 = query + "&" + str2;
        }
        try {
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), str2, uri.getFragment()).toString();
        } catch (URISyntaxException e16) {
            m2.n("GameChatRoom.GameChatUtils", e16, "", new Object[0]);
            return str;
        }
    }

    public static boolean c(boolean z16) {
        for (ActivityManager.AppTask appTask : ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getAppTasks()) {
            ComponentName component = appTask.getTaskInfo().baseIntent.getComponent();
            if (component != null && component.getClassName().equals(GameChatRoomAffinityUI.class.getName())) {
                if (z16) {
                    appTask.finishAndRemoveTask();
                }
                m2.j("GameChatRoom.GameChatUtils", "finish and remove multi task, clear:%b", Boolean.valueOf(z16));
                return true;
            }
        }
        return false;
    }

    public static String d(List list) {
        if (x8.L0(list)) {
            return "()";
        }
        StringBuilder sb6 = new StringBuilder("(");
        for (int i16 = 0; i16 < list.size() - 1; i16++) {
            sb6.append("'");
            sb6.append((String) list.get(i16));
            sb6.append("',");
        }
        sb6.append("'");
        sb6.append((String) list.get(list.size() - 1));
        sb6.append("')");
        return sb6.toString();
    }

    public static g e(String str) {
        Map map = n.f18075a;
        return !((HashMap) map).containsKey(str) ? new g() : (g) ((HashMap) map).get(str);
    }

    public static boolean f(MMActivity mMActivity) {
        boolean z16 = mMActivity instanceof GameChatRoomAffinityUI;
        String str = n.f18077c;
        return z16 && (str != null && str.contains(GameChatRoomAffinityUI.class.getName()));
    }

    public static boolean g() {
        return ((ud0.i) ((ud0.l) n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_chatroom_open_multitask, 0) == 1;
    }

    public static int h(Context context, JumpInfo jumpInfo) {
        return i(context, jumpInfo, 0, null);
    }

    public static int i(final Context context, final JumpInfo jumpInfo, final int i16, final String str) {
        if (jumpInfo == null) {
            return 0;
        }
        int i17 = jumpInfo.jump_type;
        if (i17 == 1) {
            if (x8.K0(jumpInfo.jump_url)) {
                return 0;
            }
            ((p0) ((l1) n0.c(l1.class))).ga(jumpInfo.jump_url, new f1() { // from class: bu2.y$$a
                @Override // vt2.f1
                public final void a(e1 e1Var) throws JSONException {
                    lf0.g gVar;
                    Context context2 = context;
                    int i18 = i16;
                    String str2 = str;
                    Bundle bundle = new Bundle();
                    Objects.toString(e1Var);
                    JumpInfo jumpInfo2 = jumpInfo;
                    if (e1Var == null || x8.K0(e1Var.f386063a) || x8.K0(e1Var.f386064b) || (com.tencent.mm.plugin.game.commlib.i.l() != null && com.tencent.mm.plugin.game.commlib.i.l().f386838d.contains(e1Var.f386063a))) {
                        y.j(context2, jumpInfo2, i18, str2);
                        return;
                    }
                    Uri uri = Uri.parse(jumpInfo2.jump_url);
                    bundle.putString("pkgId", uri.getQueryParameter("wechat_pkgid"));
                    String query = uri.getQuery();
                    if (!x8.K0(str2)) {
                        query = query + "&__game_center_present_custom_data__=" + str2;
                    }
                    bundle.putString("appId", e1Var.f386063a);
                    bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, e1Var.f386064b);
                    bundle.putString("query", query);
                    if (jumpInfo2.half_screen != null) {
                        bundle.putInt("KHalfScreenBackGroundColor", oj.C() ? context2.getColor(R.color.td) : context2.getColor(R.color.tc));
                        bundle.putBoolean("isHalfScreen", true);
                        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
                        bundle.putDouble("heightPercent", jumpInfo2.half_screen.screen_height_percent);
                    }
                    if (((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Zb(e1Var.f386063a) == null) {
                        y.j(context2, jumpInfo2, i18, str2);
                        return;
                    }
                    z zVar = new z();
                    boolean zYc = ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).yc(bundle.getString("appId"));
                    WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Zb(bundle.getString("appId"));
                    String queryParameter = Uri.parse(jumpInfo2.jump_url).getQueryParameter("force_open_liteapp");
                    boolean z16 = false;
                    boolean z17 = queryParameter == null || !queryParameter.equals("0");
                    if (wxaLiteAppInfoZb != null && !LiteAppCenter.checkPageExists(wxaLiteAppInfoZb.path, wxaLiteAppInfoZb.appId, wxaLiteAppInfoZb.signatureKey, bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH))) {
                        if (z17) {
                            z16 = true;
                        } else {
                            y.j(context2, jumpInfo2, i18, str2);
                            zVar.fail();
                        }
                    }
                    if (!zYc) {
                        m2.e("GameChatRoom.GameChatUtils", "gamelog.util, jumpToPage, openLiteApp  is forbidden", null);
                        zVar.fail();
                        y.j(context2, jumpInfo2, i18, str2);
                        return;
                    }
                    String string = bundle.getString("preInjectData");
                    lf0.g gVar2 = new lf0.g();
                    if (!x8.K0(string)) {
                        try {
                            gVar = new lf0.g();
                        } catch (JSONException e16) {
                            e = e16;
                        }
                        try {
                            gVar.h("preInjectData", new lf0.g(string));
                            gVar2 = gVar;
                        } catch (JSONException e17) {
                            e = e17;
                            gVar2 = gVar;
                            m2.e("GameChatRoom.GameChatUtils", "parse preInjectData fail. %s", e.toString());
                            ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Wd(context2, bundle, z16, gVar2, null, new a0(zVar, context2, jumpInfo2, i18, str2));
                        }
                    }
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Wd(context2, bundle, z16, gVar2, null, new a0(zVar, context2, jumpInfo2, i18, str2));
                }
            });
            return 2;
        }
        if (i17 != 2) {
            return 0;
        }
        WeappJumpInfo weappJumpInfo = jumpInfo.weapp_jump_info;
        if (weappJumpInfo == null) {
            return 3;
        }
        String str2 = weappJumpInfo.appid;
        String str3 = weappJumpInfo.path;
        w0 w0Var = new w0();
        w0Var.f275952b = str2;
        w0Var.f275960f = str3;
        w0Var.f275954c = 0;
        w0Var.f275967k = 1079;
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
        return 3;
    }

    public static int j(Context context, JumpInfo jumpInfo, int i16, String str) {
        HalfScreen halfScreen = jumpInfo.half_screen;
        if (halfScreen != null) {
            int i17 = halfScreen.type;
            if (i17 == 1) {
                com.tencent.mm.plugin.game.commlib.util.n.a(context, jumpInfo.jump_url, i16, true, halfScreen.screen_height_dp, -1.0f, str, null);
                return 2;
            }
            if (i17 == 2) {
                com.tencent.mm.plugin.game.commlib.util.n.a(context, jumpInfo.jump_url, i16, true, 0, halfScreen.screen_height_percent, str, null);
                return 2;
            }
        }
        com.tencent.mm.plugin.game.commlib.util.n.b(context, jumpInfo.jump_url, i16, true, str);
        return 2;
    }

    public static int k(String str, int i16) {
        if (x8.K0(str)) {
            return a3.f181964e.getColor(i16);
        }
        Integer numL = l(str);
        if (numL == null) {
            numL = Integer.valueOf(a3.f181964e.getColor(i16));
        }
        return numL.intValue();
    }

    public static Integer l(String str) {
        try {
            return Integer.valueOf(Color.parseColor(str));
        } catch (Exception e16) {
            m2.e("GameChatRoom.GameChatUtils", "parseColor: " + e16.getMessage(), null);
            return null;
        }
    }

    public static String m(String str, boolean z16) {
        if (!x8.K0(str) && str.startsWith("ChatRoomImgPath://")) {
            try {
                String strDecode = URLDecoder.decode(new URI(str).getPath());
                if (!x8.K0(strDecode)) {
                    strDecode = strDecode.substring(1);
                }
                String strDecode2 = URLDecoder.decode(strDecode);
                String str2 = n.f18078d + z2.a(strDecode2);
                m2.j("GameChatRoom.GameChatUtils", "pre send img, path:$filePath", null);
                return z16 ? str2 : strDecode2;
            } catch (Exception e16) {
                m2.n("GameChatRoom.GameChatUtils", e16, "", new Object[0]);
            }
        }
        return null;
    }
}
