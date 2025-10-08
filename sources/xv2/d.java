package xv2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import bu2.y;
import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.WeappJumpInfo;
import com.tencent.mm.plugin.game.model.LocalHalfScreen;
import com.tencent.mm.plugin.game.model.LocalJumpInfo;
import com.tencent.mm.plugin.game.model.LocalTabCornerSetting;
import com.tencent.mm.plugin.game.model.WeAppJumpInfo;
import com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f427886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LocalTabCornerSetting f427887e;

    public d(e eVar, LocalTabCornerSetting localTabCornerSetting) {
        this.f427886d = eVar;
        this.f427887e = localTabCornerSetting;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        HalfScreen halfScreen;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/liteapp/GameLiteSettingActionBar$initTopIcon$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LocalJumpInfo localJumpInfo = this.f427887e.f131750g;
        e eVar = this.f427886d;
        eVar.getClass();
        if (localJumpInfo != null) {
            WeappJumpInfo weappJumpInfo = null;
            String str = localJumpInfo.f131744e;
            int i16 = localJumpInfo.f131743d;
            if (i16 == 4) {
                Uri uri = Uri.parse(str);
                if (o.b(uri.getPath(), "chat")) {
                    long jE = eVar.e(uri, "sourceid");
                    long jE2 = eVar.e(uri, TPDownloadProxyEnum.USER_SSID);
                    long jE3 = eVar.e(uri, "chatVcSelectTab");
                    Intent intent = new Intent(eVar.getContext(), (Class<?>) ChatRoomTabUI.class);
                    if (jE3 != 0) {
                        intent.putExtra("game_msg_center_tab_type", (int) jE3);
                    }
                    intent.putExtra("game_report_sourceid", jE);
                    intent.putExtra("game_report_ssid", jE2);
                    intent.putExtra("game_need_bottom_tab", false);
                    Context context = eVar.getContext();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/liteapp/GameLiteSettingActionBar", "handleJumpInfo", "(Lcom/tencent/mm/plugin/game/model/LocalJumpInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/game/ui/liteapp/GameLiteSettingActionBar", "handleJumpInfo", "(Lcom/tencent/mm/plugin/game/model/LocalJumpInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    eVar.f(true, eVar.S);
                } else {
                    m2.e("GameLiteSettingActionBar", "gamelog handleJumpInfo HOST IS unSupport", null);
                }
            } else {
                Context context2 = eVar.getContext();
                JumpInfo jumpInfo = new JumpInfo();
                jumpInfo.jump_type = i16;
                jumpInfo.jump_url = str;
                LocalHalfScreen localHalfScreen = localJumpInfo.f131746g;
                if (localHalfScreen != null) {
                    halfScreen = new HalfScreen();
                    halfScreen.type = localHalfScreen.f131740d;
                    halfScreen.screen_height_dp = localHalfScreen.f131741e;
                    halfScreen.screen_height_percent = localHalfScreen.f131742f;
                } else {
                    halfScreen = null;
                }
                jumpInfo.half_screen = halfScreen;
                WeAppJumpInfo weAppJumpInfo = localJumpInfo.f131745f;
                if (weAppJumpInfo != null) {
                    weappJumpInfo = new WeappJumpInfo();
                    weappJumpInfo.appid = weAppJumpInfo.f131758d;
                    weappJumpInfo.path = weAppJumpInfo.f131759e;
                }
                jumpInfo.weapp_jump_info = weappJumpInfo;
                y.h(context2, jumpInfo);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/liteapp/GameLiteSettingActionBar$initTopIcon$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
