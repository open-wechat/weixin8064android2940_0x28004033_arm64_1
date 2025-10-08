package cm1;

import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.plugin.card.model.CardInfo;
import tw4.c1;
import um1.r;

/* loaded from: classes13.dex */
public class e implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f25115a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25116b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25117c;

    public e(CardBaseUI cardBaseUI, j jVar, String str) {
        this.f25117c = cardBaseUI;
        this.f25115a = jVar;
        this.f25116b = str;
    }

    @Override // tw4.c1
    public void l(int i16) {
        j jVar = this.f25115a;
        boolean zT = jVar.t();
        String str = this.f25116b;
        CardBaseUI cardBaseUI = this.f25117c;
        if (!zT) {
            if (i16 != 0) {
                return;
            }
            int i17 = CardBaseUI.f89260w;
            cardBaseUI.getClass();
            r.b(cardBaseUI, str, "", new d(cardBaseUI, str));
            return;
        }
        if (i16 == 0) {
            cardBaseUI.R6((CardInfo) jVar);
        } else {
            if (i16 != 1) {
                return;
            }
            int i18 = CardBaseUI.f89260w;
            cardBaseUI.getClass();
            r.b(cardBaseUI, str, "", new d(cardBaseUI, str));
        }
    }
}
