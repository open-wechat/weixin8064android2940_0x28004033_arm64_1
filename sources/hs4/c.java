package hs4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import bq.z;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import com.tencent.mm.storage.y2;
import cu1.h;
import gz.g;
import ht4.o0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qt1.s;
import rg0.j1;
import vj.d0;

/* loaded from: classes10.dex */
public class c implements uo4.b {

    /* renamed from: b */
    public static final b f264708b;

    /* renamed from: a */
    public String f264709a;

    static {
        new a();
        f264708b = new b();
    }

    public static Bundle B(Uri uri, String str, String str2, Bundle bundle) {
        Bundle bundleCall;
        try {
            bundleCall = a3.f181960a.getContentResolver().call(uri, str, str2, bundle);
        } catch (IllegalArgumentException | NullPointerException | SecurityException e16) {
            m2.n("MicroMsg.EmotionStorageResolver", e16, "", new Object[0]);
            bundleCall = null;
        }
        return bundleCall != null ? bundleCall : new Bundle();
    }

    public static Uri C() {
        return Uri.parse("content://" + d0.f382995a + "/");
    }

    @Override // uo4.b
    public String A() {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).A();
        }
        Bundle bundleB = B(C(), "getPanelConfigName", null, null);
        bundleB.setClassLoader(SmileyPanelConfigInfo.class.getClassLoader());
        return bundleB.getString("key_data");
    }

    @Override // uo4.b
    public void a() {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).a();
        }
    }

    @Override // uo4.b
    public void b(String str) {
        if (((vg0.c) j1.p().a()).a()) {
            if (j1.b().m()) {
                ((h) ((g) ((s) n0.c(s.class))).aa()).b(str);
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("key_md5", str);
            a3.f181960a.getContentResolver().call(C(), "addCaptureEmojiUploadTask", (String) null, bundle);
        }
    }

    @Override // uo4.b
    public EmojiInfo c(EmojiInfo emojiInfo) {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).c(emojiInfo);
        }
        Bundle bundle = new Bundle(EmojiInfo.class.getClassLoader());
        bundle.putParcelable("emoji", emojiInfo);
        Bundle bundleCall = a3.f181960a.getContentResolver().call(C(), "getRandomEmoji", (String) null, bundle);
        if (bundleCall == null) {
            m2.e("MicroMsg.EmotionStorageResolver", "[getRandomEmoji] bunndle is null! ", null);
            return null;
        }
        bundleCall.setClassLoader(EmojiInfo.class.getClassLoader());
        if (bundleCall.containsKey("data")) {
            return (EmojiInfo) bundleCall.getParcelable("data");
        }
        m2.e("MicroMsg.EmotionStorageResolver", "[getRandomEmoji] bundle is null?", false);
        return null;
    }

    @Override // uo4.b
    public void d(o0 o0Var) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).d(o0Var);
        }
    }

    @Override // uo4.b
    public boolean e() {
        if (!((vg0.c) j1.p().a()).a()) {
            return B(C(), "isEnableHEVCDecode", null, null).getBoolean("key_data");
        }
        ((h) ((g) ((s) n0.c(s.class))).aa()).getClass();
        return z.b();
    }

    @Override // uo4.b
    public void f(String str) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).f(str);
        }
    }

    @Override // uo4.b
    public void g(o0 o0Var) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).g(o0Var);
        }
    }

    @Override // uo4.b
    public boolean h() {
        if (!((vg0.c) j1.p().a()).a()) {
            return B(C(), "isEnableHevcUpload", null, null).getBoolean("key_data");
        }
        ((h) ((g) ((s) n0.c(s.class))).aa()).getClass();
        return z.c();
    }

    @Override // uo4.b
    public void i(EmojiInfo emojiInfo) {
        if (((vg0.c) j1.p().a()).a()) {
            if (j1.b().m()) {
                ((h) ((g) ((s) n0.c(s.class))).aa()).i(emojiInfo);
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putParcelable("emojiInfo", emojiInfo);
            a3.f181960a.getContentResolver().call(C(), "showCaptureEmojiInPanel", (String) null, bundle);
        }
    }

    @Override // uo4.b
    public List j() {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).j();
        }
        return null;
    }

    @Override // uo4.b
    public EmojiIPSetInfo k(String str) {
        if (a3.q()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).k(str);
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_ip_key", str);
        Bundle bundleB = B(C(), "getIpSetInfo", null, bundle);
        bundleB.setClassLoader(EmojiIPSetInfo.class.getClassLoader());
        return (EmojiIPSetInfo) bundleB.getParcelable("key_data");
    }

    @Override // uo4.b
    public Object l(y2 y2Var, Object obj) {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).l(y2Var, obj);
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_config_key", y2Var);
        Object obj2 = B(C(), "getConfig", null, bundle).get("key_config_value");
        return obj2 != null ? obj2 : obj;
    }

    @Override // uo4.b
    public void m(EmojiInfo emojiInfo) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).m(emojiInfo);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.setClassLoader(EmojiInfo.class.getClassLoader());
        bundle.putParcelable("key_emoji_info", emojiInfo);
        B(C(), "updateEmojiInfo", null, bundle);
    }

    @Override // uo4.b
    public boolean n(String str) {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).n(str);
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_path", str);
        return B(C(), "checkGifFile", null, bundle).getBoolean("key_data");
    }

    @Override // uo4.b
    public EmojiInfo o(String str, int i16, int i17, int i18) {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).D(str, "", i16, i17, i18, null, null, null, "");
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_md5", str);
        bundle.putInt("key_group", i16);
        bundle.putInt("key_type", i17);
        bundle.putInt("key_size", i18);
        Bundle bundleB = B(C(), "createEmojiInfo", null, bundle);
        bundleB.setClassLoader(EmojiInfo.class.getClassLoader());
        return (EmojiInfo) bundleB.getParcelable("key_emoji_info");
    }

    @Override // uo4.b
    public void onDestroy() {
    }

    @Override // uo4.b
    public boolean p() {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).p();
        }
        return false;
    }

    @Override // uo4.b
    public void q(o0 o0Var) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).q(o0Var);
        }
    }

    @Override // uo4.b
    public boolean r(Context context, EmojiInfo emojiInfo, int i16, int i17, boolean z16, boolean z17, String str, ArrayList arrayList, String str2) {
        if (context == null) {
            m2.e("MicroMsg.EmotionStorageResolver", "[cpan] save emoji failed. context is null", null);
            return false;
        }
        if (emojiInfo == null) {
            m2.e("MicroMsg.EmotionStorageResolver", "[cpan] save emoji failed. emoji is null", null);
            return false;
        }
        try {
            Intent intent = new Intent();
            int i18 = EmojiAddCustomDialogUI.G;
            intent.setClass(context, EmojiAddCustomDialogUI.class);
            intent.putExtra("extra_id", emojiInfo.getMd5());
            intent.putExtra("extra_scence", i16);
            intent.putExtra("extra_move_to_top", z16);
            intent.putExtra("extra_current", true);
            intent.putExtra("key_is_selfie", z17);
            intent.putExtra("key_attached_text", str);
            intent.putExtra("key_attached_emoji_md5", arrayList);
            intent.putExtra("key_imitate_md5", str2);
            intent.addFlags(65536);
            if (i17 <= 0 || !(context instanceof Activity)) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/resolver/EmotionStorageResolver", "saveCustomEmoji", "(Landroid/content/Context;Lcom/tencent/mm/storage/emotion/EmojiInfo;IIZZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/resolver/EmotionStorageResolver", "saveCustomEmoji", "(Landroid/content/Context;Lcom/tencent/mm/storage/emotion/EmojiInfo;IIZZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(Integer.valueOf(i17));
                arrayList3.add(intent);
                Collections.reverse(arrayList3);
                ie0.a.k((Activity) context, arrayList3.toArray(), "com/tencent/mm/resolver/EmotionStorageResolver", "saveCustomEmoji", "(Landroid/content/Context;Lcom/tencent/mm/storage/emotion/EmojiInfo;IIZZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
        } catch (ClassNotFoundException e16) {
            m2.n("MicroMsg.EmotionStorageResolver", e16, "start EmojiAddCustomDialogUI failed", new Object[0]);
        }
        return true;
    }

    @Override // uo4.b
    public boolean s(String str) {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).s(str);
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_path", str);
        return B(C(), "checkGifFile", null, bundle).getBoolean("key_data");
    }

    @Override // uo4.b
    public void t(y2 y2Var, Object obj) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).t(y2Var, obj);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_config_key", y2Var);
        bundle.putSerializable("key_config_value", (Serializable) obj);
        B(C(), "setConfig", null, bundle);
    }

    @Override // uo4.b
    public String u(String str) {
        return ((vg0.c) j1.p().a()).a() ? ((h) ((g) ((s) n0.c(s.class))).aa()).u(str) : B(C(), "getCurLangDesc", str, null).getString("data", "");
    }

    @Override // uo4.b
    public String v() {
        if (((vg0.c) j1.p().a()).a()) {
            this.f264709a = ((h) ((g) ((s) n0.c(s.class))).aa()).v();
        } else if (x8.K0(this.f264709a)) {
            this.f264709a = B(C(), "getAccPath", null, null).getString(ConstantsKinda.INTENT_LITEAPP_PATH);
        }
        return this.f264709a;
    }

    @Override // uo4.b
    public boolean w() {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).w();
        }
        return false;
    }

    @Override // uo4.b
    public void x(o0 o0Var) {
        if (((vg0.c) j1.p().a()).a()) {
            ((h) ((g) ((s) n0.c(s.class))).aa()).x(o0Var);
        }
    }

    @Override // uo4.b
    public EmojiInfo y(String str) {
        if (((vg0.c) j1.p().a()).a()) {
            return ((h) ((g) ((s) n0.c(s.class))).aa()).N(str);
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_md5", str);
        Bundle bundleB = B(C(), "getEmojiByMd5", null, bundle);
        bundleB.setClassLoader(EmojiInfo.class.getClassLoader());
        return (EmojiInfo) bundleB.getParcelable("key_emoji_info");
    }

    @Override // uo4.b
    public byte[] z(EmojiInfo emojiInfo) {
        return ((vg0.c) j1.p().a()).a() ? ((h) ((g) ((s) n0.c(s.class))).aa()).z(emojiInfo) : rp.a.f().c(emojiInfo);
    }
}
