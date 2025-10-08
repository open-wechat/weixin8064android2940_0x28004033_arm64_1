package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class o0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ a1 f146968d;

    public o0(a1 a1Var) {
        this.f146968d = a1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        a1 a1Var = this.f146968d;
        if (length <= 0) {
            ImageView imageView = a1Var.f146905q;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            a1Var.f146914z = editable != null ? editable.toString() : null;
            a1Var.q();
            if (a1Var.r()) {
                a1Var.t();
                return;
            }
            return;
        }
        ImageView imageView2 = a1Var.f146905q;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        a1Var.f146914z = editable != null ? editable.toString() : null;
        if (x8.K0(a1Var.f146914z)) {
            return;
        }
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_music_search_direct_search_enabel, v55.y.RepairerConfig_Maas_DirectSearchEnable_Int, 1) == 1;
        m2.j("MicroMsg.XConfigUtil", "enableDirectSearch: " + z16, null);
        if (z16) {
            a1Var.q();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
