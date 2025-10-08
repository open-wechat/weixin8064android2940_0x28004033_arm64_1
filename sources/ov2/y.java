package ov2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.game.api.GameInputConfig;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.mm.plugin.webview.model.h4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import gl.d4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONStringer;
import vt2.x0;
import vt2.y0;

/* loaded from: classes9.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322677d;

    public y(PostCommentDialogUI postCommentDialogUI) {
        this.f322677d = postCommentDialogUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        s sVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = PostCommentDialogUI.H;
        PostCommentDialogUI postCommentDialogUI = this.f322677d;
        postCommentDialogUI.getClass();
        JSONObject jSONObject = new JSONObject();
        GameInputConfig gameInputConfig = postCommentDialogUI.f131595t;
        jSONObject.put("gamecenter_identifier", gameInputConfig != null ? gameInputConfig.identifier : null);
        MMEditText mMEditText = postCommentDialogUI.f131584f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        jSONObject.put(MimeTypes.BASE_TYPE_TEXT, mMEditText.getText());
        s sVar2 = postCommentDialogUI.E;
        jSONObject.put("atUserNameList", new JSONArray((Collection) sVar2.f322669c));
        String str = postCommentDialogUI.f131597v;
        if (str == null || str.length() == 0) {
            sVar = sVar2;
            IEmojiInfo iEmojiInfo = postCommentDialogUI.f131596u;
            if (iEmojiInfo != null) {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("emoticonMd5", iEmojiInfo.getMd5());
                jSONObject3.put("productId", iEmojiInfo.getGroupId());
                jSONObject3.put("encryptUrl", iEmojiInfo.O1());
                jSONObject3.put("aesKey", iEmojiInfo.getAesKey());
                jSONObject3.put("designerId", iEmojiInfo.j1());
                jSONObject2.put("emojiInfo", jSONObject3);
                jSONArray.put(jSONObject2);
                jSONObject.put("imageArray", jSONArray);
            } else {
                jSONObject.put("imageArray", "[]");
            }
        } else {
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObject4 = new JSONObject();
            ArrayList arrayListD = ph5.c0.d(postCommentDialogUI.f131597v);
            String str2 = pv2.a.f331112a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayListD.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                boolean z16 = x8.f182599a;
                s sVar3 = sVar2;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                StringBuilder sb6 = new StringBuilder();
                String str4 = pv2.a.f331112a;
                sb6.append(str4);
                Iterator it5 = it;
                sb6.append("microMsg.image.");
                sb6.append(jElapsedRealtime);
                sb6.append(".");
                sb6.append(str3.hashCode() & 65535);
                String string = sb6.toString();
                String str5 = str4 + "microMsg.thumb." + jElapsedRealtime + "." + (str3.hashCode() & 65535);
                if ((((x8.K0(str3) || Exif.fromFile(str3).getOrientationInDegree() == 0) ? false : true) && com.tencent.mm.sdk.platformtools.x.i(new r6(z7.a(str3)), new r6(string), Bitmap.CompressFormat.PNG)) || w6.d(str3, string, false) > 0) {
                    str3 = string;
                }
                WebViewJSSDKFileItem webViewJSSDKFileItemE = h4.e(str3, str5);
                BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str3);
                webViewJSSDKFileItemE.f172712p = optionsJ0.outWidth;
                webViewJSSDKFileItemE.f172713q = optionsJ0.outHeight;
                ((WebViewJSSDKImageItem) webViewJSSDKFileItemE).f172719w = y1.c(str3);
                String str6 = webViewJSSDKFileItemE.f172704e;
                com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemE);
                m2.j("MicroMsg.GameCenterUtil", "now filepath is : %s, local id is : %s", str3, str6);
                arrayList2.add(str6);
                it = it5;
                sVar2 = sVar3;
            }
            sVar = sVar2;
            String string2 = "";
            if (!x8.L0(arrayList2)) {
                JSONStringer jSONStringer = new JSONStringer();
                try {
                    jSONStringer.array();
                    Iterator it6 = arrayList2.iterator();
                    while (it6.hasNext()) {
                        String str7 = (String) it6.next();
                        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str7);
                        if (webViewJSSDKFileItemB instanceof WebViewJSSDKImageItem) {
                            jSONStringer.object();
                            jSONStringer.key(d4.COL_LOCALID);
                            jSONStringer.value(str7);
                            jSONStringer.key("height");
                            jSONStringer.value(webViewJSSDKFileItemB.f172713q + "");
                            jSONStringer.key("width");
                            jSONStringer.value(webViewJSSDKFileItemB.f172712p + "");
                            jSONStringer.key("isGif");
                            jSONStringer.value(((WebViewJSSDKImageItem) webViewJSSDKFileItemB).f172719w);
                            jSONStringer.endObject();
                        }
                    }
                    jSONStringer.endArray();
                    string2 = jSONStringer.toString();
                } catch (Exception e16) {
                    m2.n("MicroMsg.GameCenterUtil", e16, "", new Object[0]);
                }
            }
            m2.j("MicroMsg.GameCenterUtil", "after parse to json data : %s", string2);
            jSONObject4.put("imageInfo", new JSONArray(string2));
            jSONArray2.put(jSONObject4);
            jSONObject.put("imageArray", jSONArray2);
        }
        m2.j("MicroMsg.PostCommentDialogUI", "setResultAndFinish jsonData = " + jSONObject, null);
        if (postCommentDialogUI.C) {
            String str8 = z9.f182651c;
            Bundle bundle = new Bundle();
            GameInputConfig gameInputConfig2 = postCommentDialogUI.f131595t;
            bundle.putString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, gameInputConfig2 != null ? gameInputConfig2.identifier : null);
            bundle.putString("jsonData", jSONObject.toString());
            com.tencent.mm.ipcinvoker.d0.d(str8, bundle, PostCommentDialogUI.b.class, null);
        } else {
            y0 y0Var = x0.f386125a;
            GameInputConfig gameInputConfig3 = postCommentDialogUI.f131595t;
            y0Var.a(gameInputConfig3 != null ? gameInputConfig3.identifier : null, jSONObject);
        }
        HashMap map = new HashMap();
        List list = sVar.f322669c;
        ArrayList arrayList3 = (ArrayList) list;
        map.put("comment_is_at", String.valueOf(arrayList3.size() != 0 ? 1 : 2));
        map.put("mention_num", String.valueOf(arrayList3.size()));
        map.put("comment_at_list", new JSONArray((Collection) list).toString());
        com.tencent.mm.game.report.l.c(postCommentDialogUI.getContext(), 101, 2, 1, 48, 0, com.tencent.mm.game.report.l.b(map));
        postCommentDialogUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
