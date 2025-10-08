package cm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import gm1.m0;
import rg0.j1;
import tw4.e1;

/* loaded from: classes13.dex */
public class f implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f25119b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25120c;

    public f(CardBaseUI cardBaseUI, String str, boolean z16) {
        this.f25120c = cardBaseUI;
        this.f25118a = str;
        this.f25119b = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            int i17 = CardBaseUI.f89260w;
            CardBaseUI cardBaseUI = this.f25120c;
            cardBaseUI.a7(true);
            j1.n().f345592b.g(new m0(cardBaseUI.f89270q.field_card_id, this.f25118a, 17));
            e1.S(cardBaseUI, cardBaseUI.getResources().getString(R.string.asp));
            if (this.f25119b) {
                cardBaseUI.finish();
            }
        }
    }
}
