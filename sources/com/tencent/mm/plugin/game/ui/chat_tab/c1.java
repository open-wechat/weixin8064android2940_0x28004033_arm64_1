package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.tb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c1 extends BaseAdapter {

    /* renamed from: d */
    public final Context f132810d;

    /* renamed from: e */
    public GameTabData2 f132811e;

    /* renamed from: f */
    public String f132812f;

    /* renamed from: g */
    public String f132813g;

    /* renamed from: h */
    public final Map f132814h = new HashMap();

    /* renamed from: i */
    public int f132815i = 0;

    /* renamed from: m */
    public boolean f132816m = false;

    /* renamed from: n */
    public final /* synthetic */ GameTabWidget2 f132817n;

    public c1(GameTabWidget2 gameTabWidget2, Context context) {
        this.f132817n = gameTabWidget2;
        this.f132810d = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(c1 c1Var, JSONObject jSONObject) {
        c1Var.getClass();
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("Key");
        GameTabData2.TabItem tabItem = (GameTabData2.TabItem) c1Var.f132811e.f132712d.get(strOptString);
        if (tabItem == null) {
            return;
        }
        tabItem.f132717d = jSONObject.optString("Key", tabItem.f132717d);
        tabItem.f132718e = jSONObject.optString("Title", tabItem.f132718e);
        tabItem.f132719f = jSONObject.optString("TitleColor");
        tabItem.f132720g = jSONObject.optString("SelectedTitleColor");
        tabItem.f132721h = jSONObject.optString("DarkModeTitleColor");
        tabItem.f132722i = jSONObject.optString("DarkModeSelectedTitleColor");
        tabItem.f132723m = jSONObject.optString("IconUrl", tabItem.f132723m);
        tabItem.f132724n = jSONObject.optString("SelectedIconUrl", tabItem.f132724n);
        tabItem.f132725o = jSONObject.optString("DarkModeIconUrl", tabItem.f132725o);
        tabItem.f132726p = jSONObject.optString("DarkModeSelectedIconUrl", tabItem.f132726p);
        tabItem.f132727q = jSONObject.optInt("Type", tabItem.f132727q);
        tabItem.f132728r = jSONObject.optString("JumpUrl", tabItem.f132728r);
        tabItem.f132729s = jSONObject.optJSONObject("JumpWeapp") != null ? new GameTabData2.TabItemWeapp(jSONObject.optJSONObject("JumpWeapp")) : tabItem.f132729s;
        tabItem.f132730t = jSONObject.optJSONObject("Report") != null ? new GameTabData2.TabItemReport(jSONObject.optJSONObject("Report")) : tabItem.f132730t;
        tabItem.f132735y = jSONObject.optJSONObject("JumpLiteapp") != null ? new GameTabData2.TabItemLiteApp(jSONObject.optJSONObject("JumpLiteapp")) : tabItem.f132735y;
        tabItem.G = jSONObject.optBoolean("downloadIconDisabled", tabItem.G);
        tabItem.a();
        b1 b1Var = (b1) ((HashMap) c1Var.f132814h).get(strOptString);
        if (b1Var != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new a1(c1Var, b1Var, tabItem, strOptString));
        }
        com.tencent.mm.plugin.game.model.d0.f131825a = c1Var.f132811e;
    }

    public final void c(String str, ImageView imageView) {
        if (x8.K0(str) || imageView == null || x8.K0(str)) {
            return;
        }
        String str2 = GameTabWidget2.f132746p + rj.k.g(str.getBytes());
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = str2;
        vu0.a.b().h(str, imageView, fVar.a());
    }

    public final void d(TextView textView, int i16) {
        GameTabWidget2 gameTabWidget2 = this.f132817n;
        if (i16 >= 100) {
            textView.setText("");
            textView.setBackgroundResource(R.raw.badge_count_more);
            textView.setTextSize(0, is4.a.f(gameTabWidget2.getContext(), R.dimen.ad3));
            textView.setVisibility(0);
            return;
        }
        textView.setText(String.valueOf(i16));
        textView.setBackgroundResource(tb.b(gameTabWidget2.getContext(), i16));
        textView.setTextSize(0, is4.a.f(gameTabWidget2.getContext(), R.dimen.ad3) * is4.a.m(gameTabWidget2.getContext()));
        textView.setVisibility(0);
    }

    public final int f(String str, boolean z16) {
        int iZ = aw2.f.z(str);
        if (iZ != 0) {
            return iZ;
        }
        GameTabWidget2 gameTabWidget2 = this.f132817n;
        return z16 ? gameTabWidget2.getResources().getColor(R.color.su) : gameTabWidget2.getResources().getColor(R.color.rq);
    }

    public void g(boolean z16) {
        GameTabData2 gameTabData2 = this.f132811e;
        if (gameTabData2 != null) {
            b1 b1Var = (b1) ((HashMap) this.f132814h).get(gameTabData2.b());
            if (b1Var != null) {
                ImageView imageView = b1Var.f132803c;
                TextView textView = b1Var.f132804d;
                if (z16) {
                    textView.setVisibility(4);
                    imageView.setVisibility(0);
                } else {
                    textView.setVisibility(4);
                    imageView.setVisibility(8);
                }
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        GameTabData2 gameTabData2 = this.f132811e;
        if (gameTabData2 == null) {
            return 0;
        }
        return ((ArrayList) gameTabData2.a()).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (GameTabData2.TabItem) ((ArrayList) this.f132811e.a()).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f132810d).inflate(R.layout.bf6, viewGroup, false);
        b1 b1Var = new b1(this, viewInflate);
        GameTabWidget2 gameTabWidget2 = this.f132817n;
        boolean zD = is4.a.D(gameTabWidget2.getContext());
        TextView textView = b1Var.f132801a;
        TextView textView2 = b1Var.f132804d;
        if (zD) {
            textView.setTextSize(0, is4.a.f(gameTabWidget2.getContext(), R.dimen.ft) * is4.a.m(gameTabWidget2.getContext()));
            textView2.setTextSize(0, is4.a.f(gameTabWidget2.getContext(), R.dimen.ft) * is4.a.m(gameTabWidget2.getContext()));
        }
        GameTabData2.TabItem tabItem = (GameTabData2.TabItem) ((ArrayList) this.f132811e.a()).get(i16);
        if (tabItem != null) {
            textView.setText(tabItem.f132718e);
            String str = this.f132812f;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            k(b1Var, tabItem, str.equalsIgnoreCase(tabItem.f132717d), this.f132813g);
            boolean z17 = tabItem.C;
            ImageView imageView = b1Var.f132803c;
            if (z17) {
                int i17 = tabItem.D;
                if (i17 > 0) {
                    d(textView2, i17);
                    imageView.setVisibility(4);
                } else {
                    textView2.setVisibility(4);
                    imageView.setVisibility(0);
                }
            } else {
                textView2.setVisibility(4);
                imageView.setVisibility(8);
            }
            ((HashMap) this.f132814h).put(tabItem.f132717d, b1Var);
        }
        viewInflate.setTag(tabItem);
        return viewInflate;
    }

    public void h(int i16, boolean z16) {
        this.f132815i = i16;
        this.f132816m = z16;
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            ((rd5.t0) rd5.t0.f344539d).B(new z0(this, z16));
            return;
        }
        GameTabData2 gameTabData2 = this.f132811e;
        if (gameTabData2 != null) {
            b1 b1Var = (b1) ((HashMap) this.f132814h).get(gameTabData2.b());
            if (b1Var != null) {
                if (i16 > 0 || z16) {
                    b1Var.f132804d.setVisibility(4);
                    b1Var.f132803c.setVisibility(0);
                } else {
                    b1Var.f132804d.setVisibility(4);
                    b1Var.f132803c.setVisibility(8);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(String str, int i16, boolean z16) {
        if (this.f132811e != null) {
            b1 b1Var = (b1) ((HashMap) this.f132814h).get(str);
            GameTabData2.TabItem tabItem = (GameTabData2.TabItem) this.f132811e.f132712d.get(str);
            if (tabItem != null) {
                tabItem.C = true;
                tabItem.D = i16;
                com.tencent.mm.plugin.game.model.d0.f131825a = this.f132811e;
            }
            if (b1Var != null) {
                ((rd5.t0) rd5.t0.f344539d).B(new y0(this, z16, i16, b1Var));
            }
        }
    }

    public final void k(b1 b1Var, GameTabData2.TabItem tabItem, boolean z16, String str) {
        b1Var.f132803c.setVisibility(8);
        String str2 = tabItem.f132717d;
        boolean z17 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.equalsIgnoreCase(str) || tabItem.C) {
            int i16 = tabItem.D;
            ImageView imageView = b1Var.f132803c;
            TextView textView = b1Var.f132804d;
            if (i16 > 0) {
                d(textView, i16);
                imageView.setVisibility(4);
            } else {
                textView.setVisibility(4);
                imageView.setVisibility(0);
            }
        }
        String str3 = tabItem.f132718e;
        TextView textView2 = b1Var.f132801a;
        textView2.setText(str3);
        boolean zC = oj.C();
        ImageView imageView2 = b1Var.f132802b;
        if (zC) {
            int iF = f(tabItem.f132721h, z16);
            int iF2 = f(tabItem.f132722i, z16);
            String str4 = tabItem.f132725o;
            String str5 = tabItem.f132726p;
            if (x8.K0(str5)) {
                str5 = str4;
            }
            if (x8.K0(str4)) {
                str4 = tabItem.f132723m;
                str5 = tabItem.f132724n;
            }
            if (z16) {
                c(str5, imageView2);
                textView2.setTextColor(iF2);
            } else {
                c(str4, imageView2);
                textView2.setTextColor(iF);
            }
        } else {
            int iF3 = f(tabItem.f132719f, z16);
            int iF4 = f(tabItem.f132720g, z16);
            String str6 = tabItem.f132723m;
            String str7 = tabItem.f132724n;
            if (x8.K0(str7)) {
                str7 = str6;
            }
            if (z16) {
                this.f132812f = tabItem.f132717d;
                c(str7, imageView2);
                textView2.setTextColor(iF4);
            } else {
                c(str6, imageView2);
                textView2.setTextColor(iF3);
            }
        }
        b1Var.f132805e.setTag(tabItem);
    }
}
