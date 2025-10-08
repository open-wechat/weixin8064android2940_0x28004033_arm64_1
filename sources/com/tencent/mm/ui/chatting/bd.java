package com.tencent.mm.ui.chatting;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class bd implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f186864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f186865b;

    public bd(TextPreviewUI textPreviewUI, boolean z16) {
        this.f186865b = textPreviewUI;
        this.f186864a = z16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) throws JSONException {
        TextPreviewUI textPreviewUI = this.f186865b;
        TextPreviewUI.N6(textPreviewUI.f186704v, 7, 0);
        g4Var.clear();
        g4Var.g(0, textPreviewUI.getResources().getString(R.string.f46330sr), R.raw.icons_filled_copy);
        int i16 = nt0.s9.i(textPreviewUI.f186704v);
        if (i16 <= 0 || i16 >= r55.u.m(textPreviewUI.f186690e).length()) {
            g4Var.g(1, textPreviewUI.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.g(2, textPreviewUI.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        if (this.f186864a) {
            g4Var.g(3, textPreviewUI.getResources().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        pz4.g0.a(textPreviewUI.f186696n, g4Var, textPreviewUI.getResources(), textPreviewUI.f186697o, textPreviewUI.f186704v.V0(), com.tencent.mm.sdk.platformtools.x8.u1(textPreviewUI.f186704v.Y1(), textPreviewUI.f186704v.V0()), textPreviewUI.f186704v.P0(), 4);
        eb ebVar = textPreviewUI.B;
        if (ebVar != null) {
            ebVar.b();
        }
    }
}
