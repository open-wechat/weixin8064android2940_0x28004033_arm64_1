package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ed implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f188514d;

    public ed(TextPreviewUI textPreviewUI) {
        this.f188514d = textPreviewUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        wn4.e eVarA;
        int itemId = menuItem.getItemId();
        TextPreviewUI textPreviewUI = this.f188514d;
        if (itemId == 0) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            CharSequence charSequence = textPreviewUI.f186697o;
            com.tencent.mm.sdk.platformtools.b0.d(context, charSequence, charSequence, null);
            TextPreviewUI.O6(textPreviewUI);
            com.tencent.mm.storage.i8 i8Var = textPreviewUI.f186704v;
            CharSequence charSequence2 = textPreviewUI.f186697o;
            TextPreviewUI.N6(i8Var, 8, charSequence2 == null ? 0 : charSequence2.length());
            co.a.makeText(textPreviewUI.getContext(), R.string.f46332st, 0).show();
            return;
        }
        if (itemId == 1) {
            r55.t tVar = textPreviewUI.f186695m;
            if (tVar != null) {
                tVar.f();
                textPreviewUI.f186695m.d();
                textPreviewUI.f186695m.i(0, textPreviewUI.f186690e.getText().length());
                r55.t tVar2 = textPreviewUI.f186695m;
                tVar2.H = false;
                tVar2.I = false;
                tVar2.k();
            }
            TextPreviewUI.N6(textPreviewUI.f186704v, 10, 0);
            com.tencent.mm.sdk.platformtools.x3.i(new dd(this), 100L);
            return;
        }
        if (itemId == 2) {
            TextPreviewUI.N6(textPreviewUI.f186704v, 9, 0);
            TextPreviewUI.L6(textPreviewUI, textPreviewUI.getContext(), textPreviewUI.f186697o);
            return;
        }
        if (itemId != 3) {
            if (itemId != 101) {
                return;
            }
            TextView textView = textPreviewUI.f186690e;
            boolean z16 = textView == null || textView.getText() == null || com.tencent.mm.sdk.platformtools.x8.J0(textPreviewUI.f186697o) || textPreviewUI.f186690e.getText().length() == textPreviewUI.f186697o.length();
            TextPreviewUI textPreviewUI2 = this.f188514d;
            pz4.g0.b(textPreviewUI2, textPreviewUI2.f186697o, textPreviewUI2.f186704v.V0(), com.tencent.mm.sdk.platformtools.x8.u1(textPreviewUI.f186704v.Y1(), textPreviewUI.f186704v.V0()), textPreviewUI.f186704v.P0(), 4, z16);
            return;
        }
        Intent intent = new Intent();
        if (!com.tencent.mm.sdk.platformtools.x8.J0(textPreviewUI.f186697o) && (eVarA = wn4.f.a(textPreviewUI.f186692g.toString(), textPreviewUI.f186697o, ((Integer) textPreviewUI.f186695m.c().first).intValue(), ((Integer) textPreviewUI.f186695m.c().second).intValue())) != null) {
            m45.d.b(intent, "kPartialQuoteContent", eVarA, new m45.h());
        }
        textPreviewUI.setResult(101, intent);
        textPreviewUI.finish();
    }
}
