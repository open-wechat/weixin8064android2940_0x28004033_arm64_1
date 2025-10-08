package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;

@rg0.a2
/* loaded from: classes.dex */
public class SettingsAboutMicroMsgFlavorBlue extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150866e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f150867f = {"7.0.21", "7.0.20", "7.0.19", "7.0.18"};

    /* renamed from: g, reason: collision with root package name */
    public final String[] f150868g = {"\u5c0f\u7a0b\u5e8f\n   1.connectWifi Android 10\u9002\u914d\n   2.\u89c6\u9891\u76f8\u5173bug\u4fee\u6539\n   3.\u97f3\u89c6\u9891\u7f16\u8f91\u7ec4\u4ef6\u7f51\u7edc\u6d41\u6dfb\u52a0\u65ad\u70b9\u7eed\u4f20\u529f\u80fd\uff0c\u80fd\u5bf9\u7f51\u7edc\u8d44\u6e90\u8fdb\u884c\u7f13\u5b58;\u7f51\u7edc\u6d41\u6dfb\u52a0seek\u652f\u6301;\u786c\u7f16\u7801\u6539\u6210\u517c\u5bb9\u6027\u66f4\u597d\u7684VBR\uff08\u52a8\u6001\u7801\u7387\uff09\u6a21\u5f0f\uff0c\u7f16\u89e3\u7801\u901f\u5ea6\u66f4\u5feb\n   4.websocket\u7ec6\u5206\u8fd4\u56de\u7684\u9519\u8bef\u4fe1\u606f\n\u5c0f\u6e38\u620f\n   1.connectWifi Android 10\u9002\u914d\n   2.\u89c6\u9891\u76f8\u5173bug\u4fee\u6539\n   3.\u97f3\u89c6\u9891\u7f16\u8f91\u7ec4\u4ef6\u7f51\u7edc\u6d41\u6dfb\u52a0\u65ad\u70b9\u7eed\u4f20\u529f\u80fd\uff0c\u80fd\u5bf9\u7f51\u7edc\u8d44\u6e90\u8fdb\u884c\u7f13\u5b58;\u7f51\u7edc\u6d41\u6dfb\u52a0seek\u652f\u6301;\u786c\u7f16\u7801\u6539\u6210\u517c\u5bb9\u6027\u66f4\u597d\u7684VBR\uff08\u52a8\u6001\u7801\u7387\uff09\u6a21\u5f0f\uff0c\u7f16\u89e3\u7801\u901f\u5ea6\u66f4\u5feb\n   4.websocket\u7ec6\u5206\u8fd4\u56de\u7684\u9519\u8bef\u4fe1\u606f\n   5.\u5c0f\u6e38\u620f\u6027\u80fd\u4f18\u5316\u65b9\u6848\u6e32\u67d3\u5c42\u66f4\u65b0\n", "\u5c0f\u7a0b\u5e8f\n   1.\u4f18\u5316\u5c0f\u7a0b\u5e8f\u8fdb\u7a0b\u5206\u914d\u7b56\u7565\n   2.\u4f18\u5316\u5c0f\u7a0b\u5e8fjs\u6ce8\u5165\u8017\u65f6\n   3.\u4fee\u590d\u5168\u5c4f\u76f8\u5173bug\n\u5c0f\u6e38\u620f\n   1.\u542f\u52a8\u9636\u6bb5\u529f\u80fd\u6a21\u5757\u61d2\u52a0\u8f7d\uff0c\u8fdb\u7a0b\u52a0\u8f7d\u4f18\u5316\uff0c\u4f18\u5316\u542f\u52a8\u901f\u5ea6\n   2.\u6027\u80fd\u9762\u677f\u589e\u52a0js\u6ce8\u5165\u8017\u65f6\u3001\u9996\u5c4f\u6e32\u67d3\u8017\u65f6\n   3.\u4f18\u5316\u4ece\u670b\u53cb\u5708\u5206\u4eab\u7684\u5361\u7247\u70b9\u5f00\u8df3\u8f6c\u901f\u5ea6\n", "\u5c0f\u7a0b\u5e8f\n   1.\u4f18\u5316\u8bc6\u522b\u4e8c\u7ef4\u7801\u6253\u5f00\u5c0f\u7a0b\u5e8f\u7684\u901f\u5ea6\n   2.worker \u652f\u6301 CPU Profile\n   3.\u4fee\u590d\u84dd\u7259\u7ebf\u7a0b\u5b89\u5168\u95ee\u9898\n   4.WebSocket\u5207\u540e\u53f0\u65f6\u652f\u6301\u4e3b\u52a8\u65ad\u5f00\u8fde\u63a5\n   5.\u97f3\u9891\u5ef6\u8fdf\u4ee5\u53caCPU\u5360\u7528\u4f18\u5316\n\u5c0f\u6e38\u620f\n   1.worker \u652f\u6301 CPU Profile\n   2.\u4fee\u590d\u84dd\u7259\u7ebf\u7a0b\u5b89\u5168\u95ee\u9898\n   3.WebSocket\u5207\u540e\u53f0\u65f6\u652f\u6301\u4e3b\u52a8\u65ad\u5f00\u8fde\u63a5\n   4.\u97f3\u9891\u5ef6\u8fdf\u4ee5\u53caCPU\u5360\u7528\u4f18\u5316\n", "\u5c0f\u7a0b\u5e8f\n   1.\u5c0f\u7a0b\u5e8f\u6b63\u5f0f\u7248,\u62e5\u6709\u4f53\u9a8c\u7248\u6743\u9650\u7684\u5f00\u53d1\u8005\u80fd\u6253\u5f00\u83dc\u5355\u4e2d\u7684\u5f00\u53d1\u8c03\u8bd5\n   2.\u5c0f\u7a0b\u5e8fwebiew\u4e0eservice\u901a\u4fe1\u4f18\u5316\n   3.\u5c0f\u7a0b\u5e8f\u754c\u9762\u5c42\u7ea7\u4f18\u5316\n   4.\u5c0f\u7a0b\u5e8f\u754c\u9762\u663e\u793a\u91cd\u6784\n\u5c0f\u6e38\u620f\n   1.\u5c0f\u6e38\u620f\u6b63\u5f0f\u7248,\u62e5\u6709\u4f53\u9a8c\u7248\u6743\u9650\u7684\u5f00\u53d1\u8005\u80fd\u6253\u5f00\u83dc\u5355\u4e2d\u7684\u5f00\u53d1\u8c03\u8bd5\n   2.\u4fee\u590d\u76f8\u540c\u56fe\u7247\u91cd\u590d\u89e3\u7801\u65f6\u5185\u5b58\u6cc4\u6f0f\u95ee\u9898\n"};

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f150869h = new HashMap();

    public final void M6() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f150866e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        int i16 = 0;
        while (true) {
            String[] strArr = this.f150867f;
            if (i16 >= strArr.length) {
                ((com.tencent.mm.ui.base.preference.h0) this.f150866e).notifyDataSetChanged();
                return;
            }
            IconPreference iconPreference = new IconPreference(this);
            ((com.tencent.mm.ui.base.preference.h0) this.f150866e).d(iconPreference, -1);
            iconPreference.J(strArr[i16]);
            iconPreference.S(strArr[i16]);
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50452c1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle(getResources().getString(R.string.fhe));
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(new t5(this));
        if (getListView() != null) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz);
            getListView().setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            getListView().setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        }
        M6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        hideActionbarLine();
        int i16 = 0;
        while (true) {
            String[] strArr = this.f150867f;
            if (i16 >= strArr.length) {
                initView();
                return;
            } else {
                this.f150869h.put(strArr[i16], this.f150868g[i16]);
                i16++;
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgFlavorBlue", str + " item has been clicked!", null);
        String str2 = (String) this.f150869h.get(str);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 2, 2);
        o3Var.w(getResources().getString(R.string.f46425vi));
        o3Var.v(0);
        o3Var.F = new u5(this, o3Var);
        o3Var.q(str);
        TextView textView = new TextView(this);
        textView.setText(str2);
        o3Var.j(textView);
        o3Var.A();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        M6();
    }
}
