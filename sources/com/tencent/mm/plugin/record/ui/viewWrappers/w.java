package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.view.MenuItem;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.plugin.record.ui.h2;
import com.tencent.mm.plugin.record.ui.k2;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h90.h1;
import i90.c1;
import i90.x0;
import oh3.f3;
import org.json.JSONException;
import pz4.g0;
import tw4.e1;
import tw4.t4;
import tw4.u7;
import wq4.pc6;
import wq4.zk0;

/* loaded from: classes7.dex */
public class w implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f146364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f146365e;

    public w(y yVar, TextView textView) {
        this.f146365e = yVar;
        this.f146364d = textView;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        TextView textView = this.f146364d;
        y yVar = this.f146365e;
        if (itemId == 0) {
            b0.e(textView.getText());
            Context context = yVar.f146373i.f146374a;
            e1.V(context, context.getString(R.string.f46332st));
            return;
        }
        if (itemId == 1) {
            if (i9.ContextTranslate.k(textView.getContext(), null)) {
                yVar.f146368d.d(yVar.f146372h, !yVar.f146369e);
                return;
            }
            return;
        }
        if (itemId == 2) {
            k2 k2Var = yVar.f146368d;
            f3 f3VarA = k2Var.a(yVar.f146372h);
            if (f3VarA.f319688e == 2) {
                f3VarA.f319688e = 0;
                k2Var.f146214b.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (itemId == 3) {
            k2 k2Var2 = yVar.f146368d;
            int i17 = yVar.f146372h;
            if (i17 >= k2Var2.f146215c.f146120a.size()) {
                return;
            }
            Context context2 = k2Var2.f146213a;
            u7.m(context2, context2.getResources().getString(R.string.b6d));
            f3 f3VarA2 = k2Var2.a(i17);
            String str = ((zk0) k2Var2.f146215c.f146120a.get(i17)).f416081f;
            String str2 = f3VarA2.f319689f;
            pc6 pc6Var = new pc6();
            pc6Var.f407287d = str;
            pc6Var.f407289f = str2;
            pc6Var.f407289f = com.tencent.mm.sdk.platformtools.k2.f(k2Var2.f146213a);
            pc6Var.b().j().s(new h2(k2Var2));
            return;
        }
        if (itemId != 4) {
            if (itemId != 101) {
                return;
            }
            z zVar = yVar.f146373i;
            g0.b(zVar.f146374a, yVar.f146371g.f345980a.f416081f, zVar.f146377d.V0(), x8.u1(yVar.f146373i.f146377d.Y1(), yVar.f146373i.f146377d.V0()), yVar.f146373i.f146377d.P0(), 2, true);
            return;
        }
        k2 k2Var3 = yVar.f146368d;
        int i18 = yVar.f146372h;
        k2Var3.getClass();
        SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = new SettingsTranslateLanguageRequest();
        settingsTranslateLanguageRequest.f63858d = c1.CHAT_RECORD_DEFAULT;
        settingsTranslateLanguageRequest.f63859e = "TranslateHelper.SettingsRequestSessionId_" + i18;
        settingsTranslateLanguageRequest.b("TranslateHelper.SettingsRequestExtKey.MsgPosition", String.valueOf(i18));
        m2.j("MicroMsg.TranslateHelper", "changeTranslateLanguage, msgPosition: " + i18, null);
        k2Var3.f146217e = settingsTranslateLanguageRequest.clone();
        ((h1) ((x0) n0.c(x0.class))).Ka(k2Var3.f146213a, settingsTranslateLanguageRequest);
    }
}
