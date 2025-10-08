package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveAuthUI;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import wq4.m86;
import wq4.vr5;

/* loaded from: classes.dex */
public final class g extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f110650d;

    /* renamed from: e, reason: collision with root package name */
    public View f110651e;

    /* renamed from: f, reason: collision with root package name */
    public String f110652f;

    /* renamed from: g, reason: collision with root package name */
    public String f110653g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f110654h;

    /* renamed from: i, reason: collision with root package name */
    public vr5 f110655i;

    /* renamed from: m, reason: collision with root package name */
    public m86 f110656m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110650d = "Finder.FinderGameLiveAccountUIC";
        this.f110652f = "";
        this.f110653g = "";
    }

    public static final void B3(g gVar, boolean z16) {
        String string;
        StringBuilder sb6 = new StringBuilder("doAuth ");
        m86 m86Var = gVar.f110656m;
        sb6.append(m86Var != null ? Integer.valueOf(m86Var.getInteger(2)) : null);
        sb6.append(", ");
        m86 m86Var2 = gVar.f110656m;
        sb6.append(m86Var2 != null ? m86Var2.getString(3) : null);
        com.tencent.mm.sdk.platformtools.m2.j(gVar.f110650d, sb6.toString(), null);
        String str = gVar.f110652f;
        int i16 = gVar.f110654h ? 2 : 1;
        String str2 = gVar.f110653g;
        int i17 = !z16 ? 1 : 0;
        m86 m86Var3 = gVar.f110656m;
        int integer = m86Var3 != null ? m86Var3.getInteger(2) : 0;
        m86 m86Var4 = gVar.f110656m;
        if (m86Var4 == null || (string = m86Var4.getString(3)) == null) {
            string = "";
        }
        i62.o oVar = new i62.o(str, i16, str2, i17, integer, string);
        oVar.q(gVar.getActivity(), gVar.getResources().getString(R.string.f9y), 500L);
        ma5.g gVarJ = oVar.j();
        AppCompatActivity activity = gVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveAuthUI");
        gVarJ.m((FinderGameLiveAuthUI) activity);
        gVarJ.K(new d(z16, gVar));
    }

    public final void C3() {
        View view = this.f110651e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = findViewById(R.id.f41617gn2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110651e = viewFindViewById;
        vr5 vr5Var = new vr5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_POST_FROM_SHARE");
        if (byteArrayExtra == null) {
            vr5Var = null;
        } else {
            try {
                vr5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f110655i = vr5Var;
        m86 m86Var = new m86();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("KEY_FROM_THIRD_PARTY_SHARE");
        if (byteArrayExtra2 == null) {
            m86Var = null;
        } else {
            try {
                m86Var.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        this.f110656m = m86Var;
        String stringExtra = getIntent().getStringExtra("KEY_APPID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f110652f = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_TICKET");
        this.f110653g = stringExtra2 != null ? stringExtra2 : "";
        this.f110654h = getIntent().getBooleanExtra("KEY_FROM_SCAN", false);
        StringBuilder sb6 = new StringBuilder("onCreate, ");
        m86 m86Var2 = this.f110656m;
        sb6.append(m86Var2 != null ? m86Var2.getString(0) : null);
        sb6.append(", ");
        m86 m86Var3 = this.f110656m;
        sb6.append(m86Var3 != null ? Integer.valueOf(m86Var3.getInteger(2)) : null);
        sb6.append(", ");
        m86 m86Var4 = this.f110656m;
        sb6.append(m86Var4 != null ? m86Var4.getString(3) : null);
        sb6.append(", ");
        sb6.append(this.f110653g);
        com.tencent.mm.sdk.platformtools.m2.j(this.f110650d, sb6.toString(), null);
    }
}
