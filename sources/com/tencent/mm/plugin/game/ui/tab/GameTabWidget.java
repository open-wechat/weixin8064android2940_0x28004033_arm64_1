package com.tencent.mm.plugin.game.ui.tab;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import aw2.f;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.game.report.l;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.game.m1;
import com.tencent.mm.plugin.game.model.GameTabData;
import com.tencent.mm.plugin.game.model.d0;
import com.tencent.mm.plugin.game.model.e1;
import com.tencent.mm.plugin.game.model.h0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import vt2.r1;
import yv2.c;
import yv2.m;
import z30.k;

/* loaded from: classes6.dex */
public class GameTabWidget extends LinearLayout {

    /* renamed from: f */
    public static int f133318f;

    /* renamed from: d */
    public Activity f133319d;

    /* renamed from: e */
    public c f133320e;

    public static class a implements j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r rVar) {
            Bundle bundle = (Bundle) obj;
            if (rVar != null) {
                rVar.a(bundle);
            }
        }
    }

    public GameTabWidget(Context context) {
        super(context);
        b(context);
    }

    public static void a(GameTabWidget gameTabWidget) {
        int count = gameTabWidget.f133320e.getCount();
        if (count == 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.B(gameTabWidget.f133319d) / count, -1);
        for (int i16 = 0; i16 < count; i16++) {
            View view = gameTabWidget.f133320e.getView(i16, null, gameTabWidget);
            view.setOnClickListener(new m(gameTabWidget));
            view.setLayoutParams(layoutParams);
            gameTabWidget.addView(view);
        }
    }

    public static void c(Activity activity, GameTabData.TabItem tabItem, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        String str;
        GameTabData.StatusBar statusBar;
        if (activity == null || tabItem == null || f.c(activity, tabItem.f131728f)) {
            return;
        }
        String stringExtra = activity.getIntent().getStringExtra("tab_key");
        String str2 = tabItem.f131726d;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.equals(stringExtra)) {
            return;
        }
        m2.j("MicroMsg.GameTabWidget", "current_page:%s, next_page:%s, hasAnimation:%b", activity.getClass().getSimpleName(), tabItem.f131735p, Boolean.valueOf(z16));
        Intent intent = new Intent();
        intent.setClassName(activity, tabItem.f131735p);
        Bundle extras = activity.getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        } else {
            extras = new Bundle();
        }
        Bundle bundle = new Bundle();
        bundle.putString("tab_key", tabItem.f131726d);
        GameTabData gameTabData = (GameTabData) extras.getParcelable("tab_data");
        if (gameTabData != null) {
            LinkedHashMap linkedHashMap = gameTabData.f131722d;
            if (stringExtra == null) {
                stringExtra = "";
            }
            GameTabData.TabItem tabItem2 = (GameTabData.TabItem) linkedHashMap.get(stringExtra);
            if (tabItem2 != null) {
                tabItem2.f131736q = true;
            }
            GameTabData.TabItem tabItem3 = (GameTabData.TabItem) gameTabData.f131722d.get(tabItem.f131726d);
            boolean z26 = tabItem3 != null ? tabItem3.f131736q : false;
            bundle.putParcelable("tab_data", gameTabData);
            z19 = z26;
        } else {
            z19 = false;
        }
        if (z18) {
            str = "game_report_from_scene";
        } else {
            str = "game_report_from_scene";
            l.f(activity, 18, tabItem.f131737r, tabItem.f131738s, 2, null, activity.getIntent().getIntExtra("game_report_from_scene", 0), wv2.a.e(tabItem.f131739t));
        }
        if (!tabItem.f131730h) {
            bundle.putString("rawUrl", tabItem.f131728f);
            bundle.putBoolean("KRightBtn", true);
            bundle.putBoolean("isWebwx", true);
            bundle.putBoolean("show_bottom", false);
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, activity.getString(R.string.fq7));
            bundle.putBoolean("forceHideShare", true);
            bundle.putBoolean("disable_swipe_back", true);
            bundle.putBoolean("show_native_web_view", true);
            bundle.putBoolean("disable_progress_bar", true);
            bundle.putBoolean("disable_bounce_scroll", true);
            bundle.putInt("screen_orientation", 1);
            bundle.putString("KPublisherId", "game_center_entrance");
            bundle.putInt("geta8key_scene", 32);
            if (gameTabData != null && (statusBar = gameTabData.f131723e) != null) {
                bundle.putString("status_bar_style", statusBar.f131724d);
                bundle.putInt("customize_status_bar_color", gameTabData.f131723e.f131725e);
            }
            bundle.putBoolean("game_check_float", z18);
            String string = bundle.getString("rawUrl");
            if (!x8.K0(string)) {
                if (z18) {
                    boolean booleanExtra = intent.getBooleanExtra("from_find_more_friend", false);
                    int intExtra = intent.getIntExtra(str, 0);
                    if (booleanExtra) {
                        e1 e1VarJ = ((m1) ((r1) n0.c(r1.class))).da().j();
                        bundle.putString("rawUrl", d0.a(string, e1VarJ, null, true));
                        if (e1VarJ != null) {
                            e1VarJ.y0();
                            h0 h0Var = e1VarJ.f131850i2;
                            if (h0Var.f131891d) {
                                bundle.putString("game_transparent_float_url", h0Var.f131888a);
                            }
                            bundle.putInt("game_sourceScene", intExtra);
                        }
                    }
                } else {
                    bundle.remove("game_transparent_float_url");
                    bundle.remove("game_sourceScene");
                }
            }
        }
        intent.putExtras(bundle);
        d(activity, intent, z16, z17, z19, tabItem.f131730h);
    }

    public static void d(Activity activity, Intent intent, boolean z16, boolean z17, boolean z18, boolean z19) {
        Object[] objArr = new Object[5];
        objArr[0] = intent.getComponent() == null ? "" : intent.getComponent().getClassName();
        objArr[1] = Boolean.valueOf(z18);
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = Boolean.valueOf(z17);
        objArr[4] = Boolean.valueOf(z19);
        m2.j("MicroMsg.GameTabWidget", "(%s isActivityExist):%b, hasAnimation:%b, forceFinish:%b, isNative:%b", objArr);
        m2.j("MicroMsg.GameTabWidget", (z18 || z19) ? "straight to jump" : "jump to bridge", null);
        if (!z18 && z19) {
            ((k) ((j0) n0.c(j0.class))).getClass();
            com.tencent.mm.ipcinvoker.d0.e(ToolsProcessIPCService.f64462e, null, a.class, null, null);
        }
        if (z18 || z19) {
            f133318f = 0;
            intent.addFlags(131072);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/tab/GameTabWidget", "turnPage", "(Landroid/app/Activity;Landroid/content/Intent;ZZZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/game/ui/tab/GameTabWidget", "turnPage", "(Landroid/app/Activity;Landroid/content/Intent;ZZZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent2 = new Intent(activity, (Class<?>) GameTabBridgeUI.class);
            intent2.putExtras(intent.getExtras());
            intent2.putExtra("next_tab_component", intent.getComponent());
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/tab/GameTabWidget", "turnPage", "(Landroid/app/Activity;Landroid/content/Intent;ZZZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/game/ui/tab/GameTabWidget", "turnPage", "(Landroid/app/Activity;Landroid/content/Intent;ZZZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        if (z17 && !activity.isDestroyed() && !activity.isFinishing()) {
            activity.finish();
        }
        if (z16) {
            activity.overridePendingTransition(nc.f196245a, nc.f196246b);
        } else {
            activity.overridePendingTransition(R.anim.c9, R.anim.c9);
        }
    }

    public final void b(Context context) {
        this.f133319d = (Activity) context;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setBackgroundResource(R.color.sc);
        setOrientation(0);
    }

    public void setAdapter(c cVar) {
        this.f133320e = cVar;
        cVar.registerDataSetObserver(new yv2.l(this));
        cVar.notifyDataSetChanged();
    }

    public GameTabWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public GameTabWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b(context);
    }
}
