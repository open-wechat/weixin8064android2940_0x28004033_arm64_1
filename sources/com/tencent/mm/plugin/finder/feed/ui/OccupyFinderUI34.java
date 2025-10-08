package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXChannelBind;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OccupyFinderUI34 extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f103881q = 0;

    public final void T6(int i16, String str) {
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_AUTHOR_BIND_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
        if (mVarG == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderGameBind", "can not find app info", null);
            return;
        }
        Bundle bundle = new Bundle();
        com.tencent.mm.sdk.platformtools.m2.j("FinderGameBind", "WXChannelBind backToApp: %s", stringExtra);
        WXChannelBind.Resp resp = new WXChannelBind.Resp();
        resp.errCode = i16;
        resp.openId = mVarG.field_openId;
        if (str == null) {
            str = "";
        }
        resp.errStr = str;
        byte[] bytes = "".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        resp.authBuffer = bytes;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("WXOpenid", mVarG.field_openId);
            resp.extMsg = jSONObject.toString();
        } catch (JSONException unused) {
        }
        resp.openId = mVarG.field_openId;
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVarG.field_packageName;
        args.bundle = bundle;
        args.flags = 268435456;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        MMessageActV2.send(com.tencent.mm.sdk.platformtools.a3.f181960a, args);
    }

    public final void U6(String str, String str2, FinderAuthInfo finderAuthInfo) {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context));
        View viewFindViewById = findViewById(R.id.mbr);
        viewFindViewById.setOnClickListener(new an(this));
        ImageView imageView = (ImageView) findViewById(R.id.e_e);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarI = p1Var.i();
        oe2.w wVar = new oe2.w(str2, null, 2, null);
        kotlin.jvm.internal.o.d(imageView);
        dVarI.c(wVar, imageView, p1Var.h(oe2.o1.f319032n));
        TextView textView = (TextView) findViewById(R.id.fuv);
        textView.setText(str);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context2 = getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
        ImageView imageView2 = (ImageView) findViewById(R.id.q8d);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        kotlin.jvm.internal.o.d(imageView2);
        boolean z16 = true;
        g1Var.b(imageView2, finderAuthInfo, 1);
        TextView textView2 = (TextView) findViewById(R.id.a8r);
        textView2.setText(finderAuthInfo != null ? finderAuthInfo.getAuthProfession() : null);
        String authProfession = finderAuthInfo != null ? finderAuthInfo.getAuthProfession() : null;
        if (authProfession == null || authProfession.length() == 0) {
            textView2.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.ehv);
        View viewFindViewById3 = findViewById(R.id.dfl);
        if (zK0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setOnClickListener(new bn(this));
            viewFindViewById.setEnabled(false);
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34", "refreshInfoLayout", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setEnabled(true);
        }
        if (!k12.b.f285577e.u2() && !si2.a.f356514a.a()) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        viewFindViewById.setEnabled(false);
        tw4.u7.g(this, getResources().getString(R.string.ln9));
        viewFindViewById.postDelayed(new cn(this), 2000L);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dmf;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1000085) {
            if (i17 != 1) {
                if (i17 != 2) {
                    if (i17 == 4) {
                        tw4.u7.m(getContext(), "\u8d26\u53f7\u5df2\u5b58\u5728");
                        return;
                    } else if (i17 != 5) {
                        return;
                    }
                }
                tw4.u7.m(getContext(), "\u672a\u80fd\u6210\u529f\u521b\u5efa\u89c6\u9891\u53f7");
                return;
            }
            if (intent == null || (stringExtra = intent.getStringExtra("KEY_FINDER_AVATAR")) == null) {
                stringExtra = "";
            }
            if (intent == null || (stringExtra2 = intent.getStringExtra("KEY_FINDER_NICK_NAME")) == null) {
                stringExtra2 = "";
            }
            FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
            byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_FINDER_AUTHOR_INFO") : null;
            if (byteArrayExtra == null) {
                finderAuthInfo = null;
            } else {
                try {
                    finderAuthInfo.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            U6(stringExtra2, stringExtra, finderAuthInfo);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        T6(-2, "");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        getController().W0(this, getResources().getColor(R.color.aaw));
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        findViewById(R.id.f40426bz2).setOnClickListener(new ym(this));
        findViewById(R.id.qjv).setOnClickListener(new zm(this));
        b32.g gVar = b32.h.f11556a;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b32.s1 s1VarB = gVar.b(np2.c.e(context));
        String str = s1VarB != null ? s1VarB.field_avatarUrl : null;
        if (str == null) {
            str = "";
        }
        String strG0 = s1VarB != null ? s1VarB.G0() : "";
        FinderAuthInfo finderAuthInfo = s1VarB != null ? s1VarB.field_authInfo : null;
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_AUTHOR_BIND_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
        String str2 = mVarG != null ? mVarG.field_appIconUrl : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = mVarG != null ? mVarG.field_appName : null;
        String str4 = str3 != null ? str3 : "";
        StringBuilder sb6 = new StringBuilder("appid: ");
        sb6.append(stringExtra);
        sb6.append(", openid: ");
        sb6.append(mVarG != null ? mVarG.field_openId : null);
        sb6.append(", appUrl: ");
        sb6.append(str2);
        sb6.append(", appName: ");
        sb6.append(str4);
        com.tencent.mm.sdk.platformtools.m2.j("FinderGameBind", sb6.toString(), null);
        vu0.a.b().g(str2, (ImageView) findViewById(R.id.f_n));
        TextView textView = (TextView) findViewById(R.id.f_p);
        textView.setText(str4);
        com.tencent.mm.ui.sj.a(textView);
        TextView textView2 = (TextView) findViewById(R.id.f_o);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        U6(strG0, str, finderAuthInfo);
    }
}
