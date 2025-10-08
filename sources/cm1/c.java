package cm1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25112d;

    public c(CardBaseUI cardBaseUI) {
        this.f25112d = cardBaseUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 == 0) {
            m2.j("MicroMsg.CardBaseUI", "onItemLongClick pos is 0", null);
            return true;
        }
        if (i16 > 0) {
            i16--;
        }
        CardBaseUI cardBaseUI = this.f25112d;
        if (i16 >= cardBaseUI.f89262f.getCount()) {
            return true;
        }
        cardBaseUI.V6(cardBaseUI.f89269p.getItem(i16));
        return true;
    }
}
