package ov2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI;
import com.tencent.mm.plugin.game.luggage.api.GameAtSomeoneConfig;
import com.tencent.mm.plugin.game.luggage.o0;
import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f322621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameAtSomeoneConfig f322622e;

    public e(LuggageGameWebViewUI luggageGameWebViewUI, GameAtSomeoneConfig gameAtSomeoneConfig) {
        this.f322621d = luggageGameWebViewUI;
        this.f322622e = gameAtSomeoneConfig;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f322621d);
        FrameLayout frameLayout = this.f322621d.f131084e.f443458c;
        kotlin.jvm.internal.o.e(frameLayout, "null cannot be cast to non-null type android.widget.FrameLayout");
        View viewInflate = layoutInflaterFrom.inflate(R.layout.bdx, (ViewGroup) frameLayout, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        View viewFindViewById = viewInflate.findViewById(R.id.f40008a61);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        h0Var.f292782d = viewFindViewById;
        Bundle bundle = new Bundle();
        GameAtSomeoneConfig gameAtSomeoneConfig = this.f322622e;
        bundle.putString("contentId", gameAtSomeoneConfig.f131105m);
        String str = gameAtSomeoneConfig.f131106n;
        if (str != null) {
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            bundle.putByteArray("context", bytes);
        }
        bundle.putInt("limit", gameAtSomeoneConfig.f131107o);
        lf0.e eVar = f.f322624a;
        String str2 = this.f322622e.f131103h;
        if (str2 == null) {
            str2 = "";
        }
        f.f322626c = str2;
        if (!(f.f322626c.length() == 0)) {
            try {
                f.f322626c = "{\"atList\":" + f.f322626c + '}';
                lf0.e jSONArray = new lf0.g(f.f322626c).getJSONArray("atList");
                kotlin.jvm.internal.o.f(jSONArray, "getJSONArray(...)");
                f.f322624a = jSONArray;
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    lf0.e eVar2 = f.f322624a;
                    if (eVar2 == null) {
                        kotlin.jvm.internal.o.o("atList");
                        throw null;
                    }
                    String string = eVar2.getString(i16);
                    List list = f.f322625b;
                    kotlin.jvm.internal.o.d(string);
                    ((ArrayList) list).add(string);
                }
            } catch (Exception e16) {
                m2.e("AtSomeoneUI", "parse data error, exception : %s", e16);
            }
        }
        LuggageGameWebViewUI luggageGameWebViewUI = this.f322621d;
        luggageGameWebViewUI.getClass();
        ConcurrentHashMap concurrentHashMap = luggageGameWebViewUI.f131088i;
        View view = !concurrentHashMap.containsKey("atSomeoneView") ? null : (View) concurrentHashMap.get("atSomeoneView");
        if (view != null) {
            AtSomeoneView atSomeoneView = (AtSomeoneView) view.findViewById(R.id.f40008a61);
            if (atSomeoneView != null) {
                h0Var.f292782d = atSomeoneView;
            }
            ((AtSomeoneView) h0Var.f292782d).setSelectedDatas(f.f322625b);
            ((AtSomeoneView) h0Var.f292782d).l1(this.f322622e.f131099d);
            viewInflate = view;
        } else {
            ((AtSomeoneView) h0Var.f292782d).setSelectedDatas(f.f322625b);
            AtSomeoneView atSomeoneView2 = (AtSomeoneView) h0Var.f292782d;
            c cVar = new c(this.f322622e, h0Var);
            atSomeoneView2.f131560h2 = bundle;
            atSomeoneView2.k1(cVar);
        }
        ((AtSomeoneView) h0Var.f292782d).setOnItemClickListener(new d(h0Var, this.f322622e));
        GameAtSomeoneConfig gameAtSomeoneConfig2 = this.f322622e;
        if (gameAtSomeoneConfig2.f131100e && gameAtSomeoneConfig2.f131101f) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view2 = viewInflate;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneUI$bindAtSomeoneView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneUI$bindAtSomeoneView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view3 = viewInflate;
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneUI$bindAtSomeoneView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneUI$bindAtSomeoneView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            JSONObject jSONObject = new JSONObject();
            GameAtSomeoneConfig gameAtSomeoneConfig3 = f.f322628e;
            if (gameAtSomeoneConfig3 == null) {
                kotlin.jvm.internal.o.o("atSomeoneConfig");
                throw null;
            }
            jSONObject.put("gamecenterIdentifier", gameAtSomeoneConfig3.f131104i);
            jSONObject.put("atUserNameList", new JSONArray((Collection) f.f322625b));
            if (f.f322627d) {
                String str3 = z9.f182651c;
                Bundle bundle2 = new Bundle();
                GameAtSomeoneConfig gameAtSomeoneConfig4 = f.f322628e;
                if (gameAtSomeoneConfig4 == null) {
                    kotlin.jvm.internal.o.o("atSomeoneConfig");
                    throw null;
                }
                bundle2.putString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, gameAtSomeoneConfig4.f131104i);
                bundle2.putString("jsonData", jSONObject.toString());
                com.tencent.mm.ipcinvoker.d0.d(str3, bundle2, a.class, null);
            } else {
                bv2.j jVar = bv2.i.f18240a;
                GameAtSomeoneConfig gameAtSomeoneConfig5 = f.f322628e;
                if (gameAtSomeoneConfig5 == null) {
                    kotlin.jvm.internal.o.o("atSomeoneConfig");
                    throw null;
                }
                jVar.a(gameAtSomeoneConfig5.f131104i, jSONObject);
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = this.f322622e.f131108p;
        layoutParams.gravity = 80;
        viewInflate.setLayoutParams(layoutParams);
        if (this.f322622e.f131101f) {
            LuggageGameWebViewUI luggageGameWebViewUI2 = this.f322621d;
            luggageGameWebViewUI2.getClass();
            if (luggageGameWebViewUI2.f131088i.containsKey("atSomeoneView")) {
                return;
            }
            FrameLayout frameLayout2 = luggageGameWebViewUI2.f131084e.f443458c;
            if (frameLayout2 instanceof FrameLayout) {
                ((t0) t0.f344539d).B(new com.tencent.mm.plugin.game.luggage.n0(luggageGameWebViewUI2, frameLayout2, viewInflate, "atSomeoneView"));
                return;
            }
            return;
        }
        LuggageGameWebViewUI luggageGameWebViewUI3 = this.f322621d;
        luggageGameWebViewUI3.getClass();
        if (luggageGameWebViewUI3.f131088i.containsKey("atSomeoneView")) {
            FrameLayout frameLayout3 = luggageGameWebViewUI3.f131084e.f443458c;
            if (frameLayout3 instanceof FrameLayout) {
                ((t0) t0.f344539d).B(new o0(luggageGameWebViewUI3, frameLayout3, "atSomeoneView"));
            }
        }
    }
}
