package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import wq4.f96;

/* loaded from: classes7.dex */
public class n0 implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f92865d;

    /* renamed from: e, reason: collision with root package name */
    public final String f92866e;

    /* renamed from: f, reason: collision with root package name */
    public final View f92867f = new View(a3.f181960a);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2UI f92868g;

    public n0(EmojiStoreV2UI emojiStoreV2UI, int i16, String str) {
        this.f92868g = emojiStoreV2UI;
        this.f92865d = i16;
        this.f92866e = str;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.f92866e;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f92867f;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        this.f92868g.getController().U0(this.f92865d, z16);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((i60.q) ((j60.o) bv4.n0.c(j60.o.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        ((i60.q) ((j60.o) bv4.n0.c(j60.o.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
