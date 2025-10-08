package com.unionpay;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.unionpay.utils.UPUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class UPPayWapActivity extends HellActivity {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f204655o = 0;

    /* renamed from: d, reason: collision with root package name */
    public WebView f204656d;

    /* renamed from: e, reason: collision with root package name */
    public b f204657e;

    /* renamed from: f, reason: collision with root package name */
    public AlertDialog f204658f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f204659g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f204660h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f204661i;

    /* renamed from: m, reason: collision with root package name */
    public View f204662m;

    /* renamed from: n, reason: collision with root package name */
    public b0 f204663n;

    public static /* synthetic */ void C6(UPPayWapActivity uPPayWapActivity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(uPPayWapActivity);
        uPPayWapActivity.f204658f = builder.create();
        builder.setMessage(xg5.f.a().f423590a);
        builder.setTitle(xg5.f.a().f423593d);
        builder.setPositiveButton(xg5.f.a().f423591b, new o(uPPayWapActivity));
        builder.setNegativeButton(xg5.f.a().f423592c, new p(uPPayWapActivity));
        builder.create().show();
    }

    public static String E6(String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject("{\"code\":\"0\",\"msg\":\"success\"}");
            if (str != null) {
                jSONObject.put("code", str);
            }
            if (str2 != null) {
                jSONObject.put("msg", str2);
            }
            if (str3 != null) {
                jSONObject.put("value", str3);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String F6(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject("{\"code\":\"0\",\"msg\":\"success\"}");
            if (str != null) {
                jSONObject2.put("code", str);
            }
            if (str2 != null) {
                jSONObject2.put("msg", str2);
            }
            if (jSONObject != null) {
                jSONObject2.put("value", jSONObject);
            }
            return jSONObject2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public final View B6(RelativeLayout relativeLayout, View.OnClickListener onClickListener) throws IOException {
        Drawable bitmapDrawable;
        View imageView = new ImageView(this);
        if (TextUtils.isEmpty("iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAAAXNSR0IArs4c6QAAA8JJREFUeF7tnD9uE0EUh980lmxRUEAJCLhADkABbSrgEDaWXKSg4QRQUKSIBLuXCBUtKThALoCQTQkFBbIlS86glbySieJodufP7/fIc5ViVm/m++bNTHbs58Q+UAIOGt2CiwkATwITYALABMDhLQNMAJgAOLxlgAkAEwCHtwwwAWAC4PCWASYATAAc3jLABIAJgMNbBvwPAsbj8WMReS8iT0Rk6Zz7PBwO3xwfH/8Gjy9J+KOjo9vL5fKdc+7Qez8Uka8i8rqu62+xAaIzoIHvnDv33t+61Jn5YDB4dnJy8j22k8jnZ7PZw/V6/UVEHuz2wzn3x3t/ECshhYBTEXm+B9JiMBg81SphC/9MRO7vGd+nuq5fxEyQFAJ+isidazqhUkIA/GbIv+q6vosWML9mhrR9UyUhEH4ztkVd1/8sTV1lRGfAZDL54L1/FRBYhYQO8MU597GqqmnA2Pc2iRawPSGcX96kNO4JXeCLyHw0Gh3EnvSiBTSgO3acMhNQY0giQLsEFPyGWzIBWiUg4ScXoE0CGn4WAVokMMDPJoBdAgv8rAJYJTDBzy6ATQIb/CICWCQwwi8mAC2BFX5RASgJzPCLCygtgR0+REApCRrgwwTklqAFPlRALgma4MMFpJagDT6FgFQSNMKnERArQSt8KgF9JTTPrdfr67460jRpP3S3cUkvZHZH2vfvrrN5G2ff93ao4dNlQEuro4QQ13Qzv+00XQZkkEALnzYDEkqghk8voMfGTL/mX14vaZeg3Y722BPoZz79HmACQs4WBdr0mP20Z/6rcFEvQRHw1UigFZAAvgoJlAISwqeXQCegI/yFvYpIuBF3hd/8/myz2biLi4sz7/29gK7QHU9pMqAP/PbHf9Pp9JFWCRQCYuC3s16rBLiAFPA1S4AKSAlfqwSYgBzwNUqACMgJX5uE4gJKwN+VsNlsmjoPtFeWRQWUhK9FQjEBCPgaJBQRgITPLiG7AAb4Pe+Yi7y2yCqACT6rhGwCGOEzSsgigBk+m4TkAjTAZ5KQVIAm+CwSkgnQCJ9BQhIBmuGjJUQLsJJlccVpowVY0T5w0b7JZLIIuBAv8l9lwKV8UJPQJdU596OqqpA3rXvjRmfAeDy2wq1BWq9ulELAjS1d7Jw7rarqZQT/+KJ9Vrw7roJ6dAY09m9C+frVavXWe38oIiOq8vUx6WfPJq4bakC7E0iyBHUPa0+0BEwAeC6YABMAJgAObxlgAsAEwOEtA0wAmAA4vGWACQATAIe3DDABYALg8JYBJgBMABz+L3oFF51bXkJGAAAAAElFTkSuQmCC")) {
            bitmapDrawable = null;
        } else {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAAAXNSR0IArs4c6QAAA8JJREFUeF7tnD9uE0EUh980lmxRUEAJCLhADkABbSrgEDaWXKSg4QRQUKSIBLuXCBUtKThALoCQTQkFBbIlS86glbySieJodufP7/fIc5ViVm/m++bNTHbs58Q+UAIOGt2CiwkATwITYALABMDhLQNMAJgAOLxlgAkAEwCHtwwwAWAC4PCWASYATAAc3jLABIAJgMNbBvwPAsbj8WMReS8iT0Rk6Zz7PBwO3xwfH/8Gjy9J+KOjo9vL5fKdc+7Qez8Uka8i8rqu62+xAaIzoIHvnDv33t+61Jn5YDB4dnJy8j22k8jnZ7PZw/V6/UVEHuz2wzn3x3t/ECshhYBTEXm+B9JiMBg81SphC/9MRO7vGd+nuq5fxEyQFAJ+isidazqhUkIA/GbIv+q6vosWML9mhrR9UyUhEH4ztkVd1/8sTV1lRGfAZDL54L1/FRBYhYQO8MU597GqqmnA2Pc2iRawPSGcX96kNO4JXeCLyHw0Gh3EnvSiBTSgO3acMhNQY0giQLsEFPyGWzIBWiUg4ScXoE0CGn4WAVokMMDPJoBdAgv8rAJYJTDBzy6ATQIb/CICWCQwwi8mAC2BFX5RASgJzPCLCygtgR0+REApCRrgwwTklqAFPlRALgma4MMFpJagDT6FgFQSNMKnERArQSt8KgF9JTTPrdfr67460jRpP3S3cUkvZHZH2vfvrrN5G2ff93ao4dNlQEuro4QQ13Qzv+00XQZkkEALnzYDEkqghk8voMfGTL/mX14vaZeg3Y722BPoZz79HmACQs4WBdr0mP20Z/6rcFEvQRHw1UigFZAAvgoJlAISwqeXQCegI/yFvYpIuBF3hd/8/myz2biLi4sz7/29gK7QHU9pMqAP/PbHf9Pp9JFWCRQCYuC3s16rBLiAFPA1S4AKSAlfqwSYgBzwNUqACMgJX5uE4gJKwN+VsNlsmjoPtFeWRQWUhK9FQjEBCPgaJBQRgITPLiG7AAb4Pe+Yi7y2yCqACT6rhGwCGOEzSsgigBk+m4TkAjTAZ5KQVIAm+CwSkgnQCJ9BQhIBmuGjJUQLsJJlccVpowVY0T5w0b7JZLIIuBAv8l9lwKV8UJPQJdU596OqqpA3rXvjRmfAeDy2wq1BWq9ulELAjS1d7Jw7rarqZQT/+KJ9Vrw7roJ6dAY09m9C+frVavXWe38oIiOq8vUx6WfPJq4bakC7E0iyBHUPa0+0BEwAeC6YABMAJgAObxlgAsAEwOEtA0wAmAA4vGWACQATAIe3DDABYALg8JYBJgBMABz+L3oFF51bXkJGAAAAAElFTkSuQmCC", 2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(byteArrayInputStream);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/unionpay/utils/g", "a", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                ie0.a.e(obj, bitmapDecodeStream, "com/unionpay/utils/g", "a", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                bitmapDrawable = new BitmapDrawable(bitmapDecodeStream);
                byteArrayInputStream.close();
            } catch (Exception unused) {
            }
        }
        imageView.setBackgroundDrawable(bitmapDrawable);
        int i16 = (int) ((24.0f * getResources().getDisplayMetrics().density) + 0.5f);
        int i17 = (int) ((18.0f * getResources().getDisplayMetrics().density) + 0.5f);
        int i18 = (int) ((14.0f * getResources().getDisplayMetrics().density) + 0.5f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i16, i16);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(10, -1);
        layoutParams.setMargins(i17, i18, 0, 0);
        relativeLayout.addView(imageView, layoutParams);
        if (onClickListener == null) {
            imageView.setOnClickListener(new m(this));
        } else {
            imageView.setOnClickListener(onClickListener);
        }
        return imageView;
    }

    public final void D6(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("pay_result", str);
        intent.putExtra("result_data", str2);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String str = "";
                    String string = extras.containsKey("pay_result") ? extras.getString("pay_result") : extras.containsKey("code") ? extras.getString("code") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = "";
                    }
                    String string2 = extras.containsKey("data") ? extras.getString("data") : "";
                    if (!TextUtils.isEmpty(string2)) {
                        str = string2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", string);
                    jSONObject.put("data", str);
                    b0 b0Var = this.f204663n;
                    if (b0Var != null) {
                        ((y) b0Var).a(F6("0", null, jSONObject));
                    }
                } else {
                    b0 b0Var2 = this.f204663n;
                    if (b0Var2 != null) {
                        ((y) b0Var2).a(E6("1", "No pay result", null));
                    }
                }
            } catch (Exception unused) {
                b0 b0Var3 = this.f204663n;
                if (b0Var3 != null) {
                    ((y) b0Var3).a(E6("1", "No pay result", null));
                }
            }
            this.f204663n = null;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, NumberFormatException {
        String stringExtra;
        View.OnClickListener nVar;
        int i16;
        super.onCreate(bundle);
        getWindow().addFlags(8192);
        try {
            try {
                if (!"949A1CC".equalsIgnoreCase(getIntent().getStringExtra("magic_data"))) {
                    finish();
                }
                this.f204659g = "link".equals(getIntent().getStringExtra("actionType"));
                String stringExtra2 = getIntent().getStringExtra("ex_mode");
                this.f204660h = stringExtra2;
                if (TextUtils.isEmpty(stringExtra2)) {
                    this.f204660h = "00";
                }
                stringExtra = "";
                getWindow().requestFeature(1);
                RelativeLayout relativeLayout = new RelativeLayout(this);
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                relativeLayout.addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
                setContentView(relativeLayout);
                this.f204656d = new WebView(this);
                String stringExtra3 = getIntent().getStringExtra("actionType");
                this.f204661i = stringExtra3;
                if ("link".equals(stringExtra3)) {
                    stringExtra = getIntent().getStringExtra("wapurl");
                } else if ("wcd".equals(this.f204661i)) {
                    this.f204662m = B6(relativeLayout, null);
                    String stringExtra4 = getIntent().getStringExtra("wapurl");
                    String stringExtra5 = getIntent().getStringExtra("pay_tn");
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("os", Platform.ANDROID);
                        jSONObject.put("tn", stringExtra5);
                        String string = jSONObject.toString();
                        try {
                            i16 = Integer.parseInt(this.f204660h);
                        } catch (Exception unused) {
                            i16 = 0;
                        }
                        stringExtra = stringExtra4 + "?s=" + UPUtils.forWap(i16, xg5.b.g(string));
                    } catch (Exception unused2) {
                    }
                } else {
                    String stringExtra6 = getIntent().getStringExtra("waptype");
                    if (stringExtra6 == null || !stringExtra6.equals("new_page")) {
                        String stringExtra7 = getIntent().getStringExtra("wapurl");
                        String stringExtra8 = getIntent().getStringExtra("paydata");
                        if (stringExtra8 != null) {
                            stringExtra = stringExtra7 + "?s=" + stringExtra8;
                        }
                        xg5.f.a();
                        nVar = new n(this);
                    } else {
                        String stringExtra9 = getIntent().getStringExtra("wapurl");
                        getIntent().getStringExtra("waptitle");
                        stringExtra = stringExtra9 != null ? stringExtra9 : "";
                        nVar = new f(this);
                    }
                    this.f204662m = B6(relativeLayout, nVar);
                }
                this.f204656d.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                linearLayout.addView(this.f204656d);
                b bVar = new b(this, this.f204656d, null);
                this.f204657e = bVar;
                bVar.f204675h = this.f204659g;
                WebView webView = this.f204656d;
                if (webView != null) {
                    webView.loadUrl(stringExtra);
                }
                b bVar2 = this.f204657e;
                if (bVar2 != null) {
                    bVar2.a(c51.a.NAME, new q(this));
                    this.f204657e.a("saveData", new r(this));
                    this.f204657e.a("getData", new s(this));
                    this.f204657e.a("removeData", new t(this));
                    this.f204657e.a("setPageBackEnable", new u(this));
                    this.f204657e.a("payBySDK", new g(this));
                    this.f204657e.a("payResult", new h(this));
                    this.f204657e.a("closePage", new i(this));
                    this.f204657e.a("openNewPage", new j(this));
                    this.f204657e.a("checkBankSchemes", new k(this));
                    this.f204657e.a("openBankApp", new l(this));
                }
            } catch (Exception unused3) {
                finish();
            }
        } catch (Exception unused4) {
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (this.f204659g) {
            WebView webView = this.f204656d;
            if (webView != null && webView.canGoBack()) {
                this.f204656d.goBack();
                return true;
            }
            D6("cancel", null);
        } else {
            onPause();
        }
        return true;
    }
}
